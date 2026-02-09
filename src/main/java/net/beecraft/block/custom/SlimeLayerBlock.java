package net.beecraft.block.custom;

import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.BreakSource;
import net.beecraft.block.PollenType;
import net.beecraft.block.SlimeType;
import net.beecraft.block.TokenType;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.custom.Sprout;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.BonusType;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.custom.CollectorItem;
import net.beecraft.item.custom.TalismanItem;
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
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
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

import java.util.List;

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
        if (level instanceof ServerLevel serverLevel) drops(serverLevel, blockPos, blockState, player);
        return super.playerWillDestroy(level, blockPos, blockState, player);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HEIGHT);
        builder.add(TYPE);
        builder.add(SCULK);
    }

    public static void drops(ServerLevel level, BlockPos blockPos, BlockState blockState, Player player) {
        if (level.getBlockState(blockPos.below()).getBlock() instanceof PollenBlock pollenBlock) {
            float slimeNumber;
            RandomSource random = level.getRandom();

            AttributeMap attributes = player.getAttributes();
            double attributeHoneyFromSlime = attributes.getValue(ModAttributes.HONEY_FROM_SLIME);
            ItemStack mainhand = player.getMainHandItem();
            ItemStack offhand = player.getOffhandItem();
            ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
            ItemStack gloves = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.GLOVES);


            slimeNumber = (4 * blockState.getValue(HEIGHT)) * pollenBlock.flowerCount;
            slimeNumber += MathUtils.collapseChance((float) attributeHoneyFromSlime, random);


            if (player instanceof ServerPlayer) {
                boolean talisman = false;
                for (ItemStack item : player.getInventory().getNonEquipmentItems()) {
                    //TALISMANS
                    if (!talisman && item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> bonuses = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;
                        for (BonusType type : bonuses) {
                            float chance = type.chances[tier];
                            switch (type) {
                                case SLIME -> {
                                    slimeNumber += MathUtils.collapseChance(chance, random);
                                }
                            }
                        }
                        talisman = true;
                    }
                }
            }


            // ADDITIVE OTHER/S
            if (player.hasEffect(ModMobEffects.SUPER_EVIL_MIX)) slimeNumber += 0.55F;
            if (!player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && player.hasEffect(ModMobEffects.EVIL_MIX)) slimeNumber += 0.25F;
            if (player.hasEffect(ModMobEffects.UNSTABLE_SLIME)) slimeNumber++;
            if (player.hasEffect(ModMobEffects.FIZZY_DRINK)) slimeNumber += 0.3F;

            int stankLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.STANK), player);
            slimeNumber += 0.2F * stankLevel;


            // MULTIPLICATIVE OTHER/S
            float slimeMultiplier = 1F;
            if (player.hasEffect(ModMobEffects.UNSTABLE_SLIME)) slimeMultiplier += 0.25F;
            if (player.hasEffect(ModMobEffects.OOZED)) slimeMultiplier += ((player.getEffect(ModMobEffects.OOZED).getAmplifier() + 1) * 0.35F);
            if (player.hasEffect(ModMobEffects.HONEY_DAY)) slimeMultiplier += 0.5F;
            if (level.getBlockState(blockPos.below()).getValue(PollenBlock.TYPE) == PollenType.PURPLE) slimeMultiplier += 1F;

            SlimeType type = blockState.getValue(TYPE);
            if (type == SlimeType.COAGULATED) slimeMultiplier += 4F;
            if (blockState.getValue(SCULK)) slimeMultiplier += 1.0F;

            int mitosisLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.MITOSIS), player);
            slimeMultiplier += 0.02F * mitosisLevel;

            slimeNumber *= slimeMultiplier;

            //ABILITY
            if (player instanceof ServerPlayer serverPlayer) {
                boolean trySlime = false;
                if (mainhand.is(ModItems.COAGO_BALLER)) {
                    trySlime = true;
                    if (blockState.getValue(HEIGHT) >= HEIGHT.max && level.random.nextFloat() <= 0.05F) {
                        slimeNumber = (int) Math.round(slimeNumber * 1.25);
                        TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.6F, 0.6F, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
                if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                    trySlime = true;
                    if (blockState.getValue(HEIGHT) >= HEIGHT.max && level.random.nextFloat() <= 0.05F) {
                        slimeNumber = (int) Math.round(slimeNumber * 1.5);
                        TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.6F, 0.6F, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
                if (trySlime) {
                    if (random.nextFloat() <= 0.005F && type == SlimeType.COAGULATED) {
                        TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.6F, 1F, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }

            int blowthroughLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.BLOWTHROUGH), player);
            if (blowthroughLevel > 0) for (int i = 0; i < MathUtils.collapseChance(0.5F * blowthroughLevel, random); i++) CollectorItem.breakPollen(level, player, blockPos.below(), BreakSource.SLIME);

            // THE BING

            int intNumber = MathUtils.collapseChance(slimeNumber, random);
            ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + intNumber);

            for (Sprout sprout : level.getEntitiesOfClass(Sprout.class, new AABB(blockPos).inflate(8)))
                sprout.setHealth(sprout.getHealth() - intNumber);
        }
    }

    public static ItemStack itemStack(ItemStack itemStack, SlimeType type, boolean sculk) {
        if (type == SlimeType.SLIME && !sculk) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type).with(SCULK, sculk));
        return itemStack;
    }
}
