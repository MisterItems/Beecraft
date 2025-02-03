package net.misteritems.beecraft.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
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
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.PollenType;
import net.misteritems.beecraft.block.SlimeType;
import net.misteritems.beecraft.block.TokenType;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.entity.custom.Sprout;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.BonusType;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.item.custom.TalismanItem;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SlimeLayerBlock extends Block {
    public static final IntegerProperty HEIGHT = IntegerProperty.create("height", 1, 8);
    public static final EnumProperty<SlimeType> TYPE = EnumProperty.create("type", SlimeType.class);
    public static final BooleanProperty SCULK = BooleanProperty.create("sculk");

    public SlimeLayerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(HEIGHT, 1).setValue(TYPE, SlimeType.SLIME).setValue(SCULK, false));
    }

    @NotNull
    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        int height = blockState.getValue(HEIGHT);
        return Shapes.box(0, 0, 0, 1, height * 0.125F, 1);
    }

    @NotNull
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
        if (level.getBlockState(blockPos.below()).is(ModBlocks.POLLEN)) {
            float number = (4 * blockState.getValue(HEIGHT)) * (level.getBlockState(blockPos.below()).getValue(PollenBlock.COUNT));

            ItemStack mainhand = player.getMainHandItem();
            ItemStack offhand = player.getOffhandItem();
            ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
            ItemStack gloves = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.GLOVES);

            /////////////////////////armor
            RandomSource random = level.getRandom();
            if (gloves.is(ModItems.GOLDEN_HONEY_GLOVES)) {
                if (random.nextFloat() <= 0.25F)
                    number++;
            } else if (gloves.is(ModItems.PLATINUM_HONEY_GLOVES)) {
                if (random.nextFloat() <= 0.65F)
                    number++;
            } else if (gloves.is(ModItems.PRISMATIC_WAX_GLOVES)) number += 2;

            for (ItemStack itemStack : player.getArmorAndBodyArmorSlots()) {
                if (itemStack.is(ModItems.POLLEN_BOOTS) && random.nextFloat() <= 0.10F)
                    number += 1;
                else if (itemStack.is(ModItems.GOLDEN_HONEY_BOOTS) && random.nextFloat() <= 0.25F)
                    number += 1;
                else if (itemStack.is(ModItems.PLATINUM_HONEY_BOOTS))
                    number += 2;
                else if (itemStack.is(ModItems.PLATINUM_HONEY_HELMET)) {
                    number++;
                    if (random.nextFloat() < 0.5F) number++;
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_CHESTPLATE)) {
                    number++;
                    if (random.nextFloat() < 0.5F) number++;
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_LEGGINGS)) {
                    number++;
                    if (random.nextFloat() < 0.5F) number++;
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_BOOTS)) {
                    number += 5;
                    if (random.nextFloat() < 0.5F) number++;
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_HELMET)) {
                    number += 3;
                    if (random.nextFloat() < 0.5F) number++;
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_CHESTPLATE)) {
                    number += 3;
                    if (random.nextFloat() < 0.5F) number++;
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_LEGGINGS)) {
                    number += 3;
                    if (random.nextFloat() < 0.5F) number++;
                }
            }
            ///////////////////////

            if (player instanceof ServerPlayer) {
                boolean talisman = false;
                for (ItemStack item : player.getInventory().items) {
                    if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK1) && random.nextFloat() <= 0.30F)
                        number++;
                    if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK2) && random.nextFloat() <= 0.60F)
                        number++;
                    if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK3))
                        number++;

                    if (item.is(ModItems.COLLECTION_TALISMAN_MK1) && random.nextFloat() <= 0.20F)
                        number++;
                    if (item.is(ModItems.COLLECTION_TALISMAN_MK2) && random.nextFloat() <= 0.40F)
                        number++;
                    if (item.is(ModItems.COLLECTION_TALISMAN_MK3) && random.nextFloat() <= 0.60F)
                        number++;

                    if (item.is(ModItems.ULTIMATE_TALISMAN_MKINF)) {
                        number++;
                        if (random.nextFloat() <= 0.60F)
                            number++;
                    }
                    if (item.is(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED)) {
                        number += 2;
                        if (random.nextFloat() <= 0.50F)
                            number++;
                    }

                    //TALISMANS
                    if (!talisman && item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> zooge = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;
                        for (BonusType type : zooge) {
                            float jerry = random.nextFloat();

                            float chance = type.chances[tier];
                            int floor = Mth.floor(chance);
                            switch (type) {
                                case SLIME -> {
                                    number += floor;
                                    if (jerry < chance - floor)
                                        number++;
                                }
                            }
                        }
                        talisman = true;
                    }
                }
            }

            if (offhand.is(ModItems.POLLEN_CHARM) && random.nextFloat() < 0.25F)
                number++;
            else if (offhand.is(ModItems.GOLDEN_HONEY_CHARM) && random.nextFloat() < 0.65F)
                number++;
            else if (offhand.is(ModItems.PLATINUM_HONEY_CHARM)) {
                number += 2;
                if (random.nextFloat() < 0.5F) number++;
            } else if (offhand.is(ModItems.PRISMATIC_WAX_CHARM)) {
                number += 5;
                if (random.nextFloat() < 0.5F) number++;
            }

            if (player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && random.nextFloat() <= 0.55F)
                number++;
            if (player.hasEffect(ModMobEffects.UNSTABLE_SLIME))
                number++;
            if (player.hasEffect(ModMobEffects.FIZZY_DRINK) && random.nextFloat() <= 0.30F)
                number++;

            if (!player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && player.hasEffect(ModMobEffects.EVIL_MIX) && random.nextFloat() <= 0.25F)
                number++;

            if (mainhand.is(ModItems.COAGO_BALLER))
                number += 3;

            if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER))
                number += 7;

            if (mainhand.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER) && level.random.nextFloat() <= 0.5F)
                number++;

            //mult
            if (player.hasEffect(ModMobEffects.OOZED))
                number *= (float) (1 + ((player.getEffect(ModMobEffects.OOZED).getAmplifier() + 1) * 0.35));

            if (player.hasEffect(ModMobEffects.UNSTABLE_SLIME))
                number *= 1.25F;

            if (level.getBlockState(blockPos.below()).getValue(PollenBlock.TYPE) == PollenType.PURPLE)
                number *= 2;

            SlimeType type = blockState.getValue(TYPE);
            if (type == SlimeType.COAGULATED)
                number *= 4.75F;

            if (blockState.getValue(SCULK))
                number *= 2.0F;

            if (mainhand.is(ModItems.PLATINUM_SCEPTRE))
                number *= 1.25F;

            if (player.hasEffect(ModMobEffects.HONEY_DAY))
                number *= 1.5F;

            if (player instanceof ServerPlayer serverPlayer) {
                boolean trySlime = false;
                if (mainhand.is(ModItems.COAGO_BALLER)) {
                    number *= 1.5F;
                    trySlime = true;
                    if (blockState.getValue(HEIGHT) >= 8 && level.random.nextFloat() <= 0.05F) {
                        number = (int) Math.round(number * 1.25);
                        TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_DIDGERIDOO, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.6F, 0.6F, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
                if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                    number *= 2F;
                    trySlime = true;
                    if (blockState.getValue(HEIGHT) >= 8 && level.random.nextFloat() <= 0.05F) {
                        number = (int) Math.round(number * 1.5);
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
            boolean autoCompact = mainhand.is(ModItems.COAGO_BALLER) || mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER) || mainhand.is(ModItems.EXPLOSCYTHE) || mainhand.is(ModItems.EXPLOSCYTHE_EX) || mainhand.is(ModItems.REDSTONE_DOOHICKEY) || mainhand.is(ModItems.REDSTONE_THINGAMAJIG);
            int intNumber = Mth.floor(number);
            float chance = number - intNumber;
            if (random.nextFloat() < chance) intNumber++;
            if (intNumber > 64) {
                int sixtyFour = Mth.floor(intNumber / 64.0F);
                for (int i = 0; i < sixtyFour; i++)
                    PollenBlock.popPlayerboundResource(level, blockPos, autoCompact ? new ItemStack(ModItems.HONEY_JAR, 1) : new ItemStack(ModItems.HONEY, 64), player);
                PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(ModItems.HONEY, intNumber % 64), player);
            } else
                PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(ModItems.HONEY, intNumber), player);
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
