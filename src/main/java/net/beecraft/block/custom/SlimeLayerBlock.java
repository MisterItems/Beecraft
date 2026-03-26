package net.beecraft.block.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.BreakSource;
import net.beecraft.block.PollenType;
import net.beecraft.block.SlimeType;
import net.beecraft.block.TokenType;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.custom.Sprout;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.ModItems;
import net.beecraft.item.custom.CollectorItem;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Objects;
import java.util.Set;

public class SlimeLayerBlock extends Block {
    public static final IntegerProperty HEIGHT = IntegerProperty.create("height", 1, 8);
    public static final EnumProperty<SlimeType> TYPE = EnumProperty.create("type", SlimeType.class);
    public static final BooleanProperty SCULK = BooleanProperty.create("sculk");

    public SlimeLayerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(HEIGHT, 1).setValue(TYPE, SlimeType.SLIME).setValue(SCULK, false));
    }

    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        int height = blockState.getValue(HEIGHT);
        return Shapes.box(0, 0, 0, 1, height * 0.125F, 1);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        if (level instanceof ServerLevel serverLevel) {
            int height = blockState.getValue(HEIGHT);
            SlimeType type = blockState.getValue(TYPE);
            if (type == SlimeType.COAGULATED) ((ModPlayer) player).beecraft$addToCoagulatedCounter(height);
            HoneyAndWads drops = getDrops(serverLevel, blockPos, blockState, player, true);
            ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + MathUtils.collapseChance(drops.honey, level.random));

            int wads = MathUtils.collapseChance(drops.wads, level.random);
            if (wads > 0) PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(ModItems.SLIME_WAD, wads), player);

            int fruitCount = MathUtils.collapseChance(drops.fruit, level.random);
            int rareFruitCount = MathUtils.collapseChance(drops.rareFruit, level.random);
            boolean anyFruits = fruitCount > 0;
            boolean anyRareFruits = rareFruitCount > 0;
            if (anyFruits || anyRareFruits) {
                Set<String> tags = player.getTags();
                String selectedTag = null;
                for (int i = 1; i <= 20; i++) {
                    String tag = String.valueOf(i);
                    if (tags.contains(tag)) {
                        selectedTag = tag;
                        break;
                    }
                }
                if (selectedTag != null && anyFruits) {
                    Item item = PollenBlock.fruitFromTag(selectedTag);
                    if (item != null) PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(item, fruitCount), player);
                }
                if (selectedTag != null && anyRareFruits) {
                    Item item = PollenBlock.rareFruitFromTag(selectedTag);
                    if (item != null) PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(item, rareFruitCount), player);
                }
            }
        }
        return super.playerWillDestroy(level, blockPos, blockState, player);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HEIGHT);
        builder.add(TYPE);
        builder.add(SCULK);
    }

    public static HoneyAndWads getDrops(ServerLevel level, BlockPos blockPos, BlockState blockState, Player player, boolean activateSideEffects) {
        if (level.getBlockState(blockPos.below()).getBlock() instanceof PollenBlock pollenBlock) {
            float slimeNumber;
            RandomSource random = level.getRandom();
            AttributeMap attributes = player.getAttributes();
            ItemStack mainhand = player.getMainHandItem();
            ItemStack offhand = player.getOffhandItem();
            ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);


            int height = blockState.getValue(HEIGHT);
            slimeNumber = (4 * height) * pollenBlock.flowerCount;
            slimeNumber += (float) attributes.getValue(ModAttributes.HONEY_FROM_SLIME);


            // ADDITIVE OTHER/S
            int stankLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.STANK), player);
            slimeNumber += 0.65F * stankLevel;


            // MULTIPLICATIVE OTHER/S
            if (level.getBlockState(blockPos.below()).getValue(PollenBlock.TYPE) == PollenType.PURPLE) {
                if (offhand.is(ModItems.BIOFILM_NUCLEOTIDE)) slimeNumber *= 3F;
                else slimeNumber *= 2F;
            }

            SlimeType type = blockState.getValue(TYPE);
            if (type == SlimeType.COAGULATED) {
                slimeNumber *= 5.0F;

                if (belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT))
                    slimeNumber *= 1.5F;
            }
            if (blockState.getValue(SCULK)) slimeNumber *= 5.0F;

            int mitosisLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.MITOSIS), player);
            slimeNumber *= 1.0F + 0.02F * mitosisLevel;

            //ABILITY
            if (player instanceof ServerPlayer serverPlayer) {
                boolean trySlime = false;
                if (mainhand.is(ModItems.COAGO_BALLER)) {
                    trySlime = true;
                    if (height >= HEIGHT.max) {
                        slimeNumber *= 1.5F;

                        if (activateSideEffects) if (level.random.nextFloat() <= 0.10F) {
                            TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.8F, 0.6F, level.random.nextLong());
                            serverPlayer.connection.send(soundPacket);
                        }
                    }
                }
                if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                    trySlime = true;
                    if (height >= HEIGHT.max) {
                        slimeNumber *= 1.85F;

                        if (activateSideEffects) if (level.random.nextFloat() <= 0.10F) {
                            TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.8F, 0.6F, level.random.nextLong());
                            serverPlayer.connection.send(soundPacket);
                        }
                    }
                }
                if (activateSideEffects) if (trySlime) {
                    if (random.nextFloat() <= 0.01F && type == SlimeType.COAGULATED) {
                        TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.8F, 1F, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }

            if (activateSideEffects) {
                int blowthroughLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.BLOWTHROUGH), player);
                if (blowthroughLevel > 0)
                    for (int i = 0; i < blowthroughLevel; i++) CollectorItem.breakPollen(level, player, blockPos.below(), BreakSource.SLIME);
            }
            // THE BING


            float fruitChance = 0.02F;
            float rareFruitChance = 0.0005F;
            float addFruitChance = (float) attributes.getValue(ModAttributes.FRUIT_CHANCE);
            float addRareFruitChance = (float) attributes.getValue(ModAttributes.RARE_FRUIT_CHANCE);

            int gathererLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.GATHERER), player);
            addFruitChance += 0.1F * gathererLevel;
            int lowHangingLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.LOW_HANGING), player);
            addFruitChance += (0.25F - (0.05F * (pollenBlock.flowerCount - 1))) * lowHangingLevel;

            fruitChance += 0.02F * addFruitChance;
            rareFruitChance += 0.0005F * addRareFruitChance;

            int coagexchangeLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.COAGEXCHANGE), player);
            float slimeWadChance = fruitChance * (1.0F + 0.1F * coagexchangeLevel);

            int intNumber = MathUtils.collapseChance(slimeNumber, random);
            int slimeWads = MathUtils.collapseChance(slimeWadChance, random);

            if (activateSideEffects) for (Sprout sprout : level.getEntitiesOfClass(Sprout.class, new AABB(blockPos).inflate(8))) {
                sprout.setHealth(sprout.getHealth() - intNumber);
                sprout.contributors.add(EntityReference.of(player));
            }

            return new HoneyAndWads(intNumber, slimeWads * height, fruitChance * 2 * height, rareFruitChance * 2 * height);
        }
        return new HoneyAndWads(0, 0, 0, 0);
    }

    public static final class HoneyAndWads {
        public static final Codec<HoneyAndWads> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.FLOAT.fieldOf("honey").forGetter(ability -> ability.honey),
                Codec.FLOAT.fieldOf("wads").forGetter(ability -> ability.wads),
                Codec.FLOAT.fieldOf("fruit").forGetter(ability -> ability.fruit),
                Codec.FLOAT.fieldOf("rareFruit").forGetter(ability -> ability.rareFruit)
        ).apply(instance, HoneyAndWads::new));
        public float honey;
        public float wads;
        public float fruit;
        public float rareFruit;

        public HoneyAndWads(float honey, float wads, float fruit, float rareFruit) {
            this.honey = honey;
            this.wads = wads;
            this.fruit = fruit;
            this.rareFruit = rareFruit;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (HoneyAndWads) obj;
            return this.honey == that.honey &&
                    this.wads == that.wads;
        }

        @Override
        public int hashCode() {
            return Objects.hash(honey, wads);
        }
    }

    public static ItemStack itemStack(ItemStack itemStack, SlimeType type, boolean sculk) {
        if (type == SlimeType.SLIME && !sculk) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type).with(SCULK, sculk));
        return itemStack;
    }
}
