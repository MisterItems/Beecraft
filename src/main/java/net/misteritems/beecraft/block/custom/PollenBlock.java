package net.misteritems.beecraft.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.misteritems.beecraft.block.BreakSource;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.PollenType;
import net.misteritems.beecraft.block.RedstoneType;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.entity.custom.Sprout;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.BonusType;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.item.custom.TalismanItem;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import net.misteritems.beecraft.particle.ModParticles;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public class PollenBlock extends Block {
    public static final IntegerProperty HEIGHT = IntegerProperty.create("height", 1, 10);
    public static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 4);
    public static final EnumProperty<PollenType> TYPE = EnumProperty.create("type", PollenType.class);
    public static final VoxelShape[] SHAPE_BY_HEIGHT = new VoxelShape[]{
            Block.box(0, 0, 0, 16, 16, 16),
            Block.box(0, 0, 0, 16, 15, 16),
            Block.box(0, 0, 0, 16, 13, 16),
            Block.box(0, 0, 0, 16, 12, 16),
            Block.box(0, 0, 0, 16, 10, 16),
            Block.box(0, 0, 0, 16, 9, 16),
            Block.box(0, 0, 0, 16, 7, 16),
            Block.box(0, 0, 0, 16, 6, 16),
            Block.box(0, 0, 0, 16, 4, 16),
            Block.box(0, 0, 0, 16, 2, 16)
    };


    public PollenBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(HEIGHT, 1).setValue(COUNT, 1).setValue(TYPE, PollenType.WHITE));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HEIGHT, COUNT, TYPE);
    }

    @NotNull
    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPE_BY_HEIGHT[blockState.getValue(HEIGHT) - 1];
    }

    @NotNull
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        if (player.getAbilities().instabuild) {
            super.playerWillDestroy(level, blockPos, blockState, player);
            return Blocks.AIR.defaultBlockState();
        }
        super.playerWillDestroy(level, blockPos, blockState, player);
        return dropAndSetHeight(level, blockPos, blockState, player);
    }

    @NotNull
    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        return dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
    }

    @NotNull
    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player, BreakSource source) {
        PollenType pollenType = blockState.getValue(TYPE);
        int height = blockState.getValue(HEIGHT);
        float fruitChance = 0.02F;
        boolean irishFamine = false;

        if (height < HEIGHT.max) {
            float number = switch (blockState.getValue(COUNT)) {
                case 2 -> 3;
                case 3 -> 4;
                case 4 -> 5;
                default -> 2;
            };
            float convert = level.getRandom().nextFloat();
            boolean instantConvert = false;
            boolean autoCompact = false;
            ItemStack mainhand = player.getMainHandItem();
            ItemStack offhand = player.getOffhandItem();
            ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
            ItemStack gloves = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.GLOVES);
            float rand = level.getRandom().nextFloat();


            //POLLEN BONUSES
            if (mainhand.is(ModItems.GOLDEN_SAW) && rand < 0.2F)
                number++;
            if (mainhand.is(ModItems.GOLDEN_SAW) && pollenType == PollenType.YELLOW)
                number++;

            if (mainhand.is(ModItems.FRYING_PAN) && rand < 0.4F)
                number++;
            if (mainhand.is(ModItems.FRYING_PAN) && pollenType == PollenType.GREEN)
                number = number + 2;

            if (mainhand.is(ModItems.PLATINUM_SCEPTRE))
                number++;
            if (mainhand.is(ModItems.PLATINUM_SCEPTRE) && pollenType == PollenType.PINK)
                number = number + level.getRandom().nextIntBetweenInclusive(1, 2);

            if (mainhand.is(ModItems.REDSTONE_DOOHICKEY))
                number += level.getRandom().nextIntBetweenInclusive(3, 4);
            if (mainhand.is(ModItems.REDSTONE_DOOHICKEY) && pollenType == PollenType.YELLOW)
                number += level.getRandom().nextIntBetweenInclusive(1, 2);

            if (mainhand.is(ModItems.REDSTONE_DOOHICKEY)) {
                number += level.getRandom().nextIntBetweenInclusive(7, 8);
                if (pollenType == PollenType.YELLOW)
                    number += level.getRandom().nextIntBetweenInclusive(3, 4);
            }

            if (mainhand.is(ModItems.COAGO_BALLER))
                number += level.getRandom().nextIntBetweenInclusive(2, 3);
            if (mainhand.is(ModItems.COAGO_BALLER) && pollenType == PollenType.PURPLE)
                number += level.getRandom().nextIntBetweenInclusive(1, 2);

            if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                player.addEffect(new MobEffectInstance(ModMobEffects.OOZED, 300, 1, false, false, true));
                number += 5;
                if (pollenType == PollenType.PURPLE)
                    number += 3;
            }

            if (mainhand.is(ModItems.EXPLOSCYTHE)) {
                player.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 1, false, false, true));
                number += 4;
                if (pollenType == PollenType.GREEN)
                    number += level.getRandom().nextIntBetweenInclusive(1, 2);
            }
            if (mainhand.is(ModItems.EXPLOSCYTHE_EX)) {
                player.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 1, false, false, true));
                number += 7;
                if (pollenType == PollenType.GREEN)
                    number += 4;
            }

            if (mainhand.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)) {
                autoCompact = true;
                number += 2;
                convert -= 0.25F;
                if (rand < 0.25F)
                    number++;
                if (pollenType == PollenType.WHITE) {
                    number++;
                    if (level.getRandom().nextFloat() <= 0.35F)
                        number++;
                }
            }
            if (mainhand.is(ModItems.COAGO_BALLER) && pollenType == PollenType.PURPLE)
                number += level.getRandom().nextIntBetweenInclusive(1, 2);

            if (offhand.is(ModItems.POLLEN_CHARM) && level.getRandom().nextFloat() < 0.3F)
                number++;
            if (offhand.is(ModItems.GOLDEN_HONEY_CHARM) && level.getRandom().nextFloat() < 0.85F)
                number++;
            if (offhand.is(ModItems.PLATINUM_HONEY_CHARM)) {
                number += 2;
                if (level.getRandom().nextFloat() < 0.50F)
                    number++;
            }

            if (player.hasEffect(ModMobEffects.WHITE_POWDER) && pollenType == PollenType.WHITE)
                number++;
            if (player.hasEffect(ModMobEffects.YELLOW_POWDER) && pollenType == PollenType.YELLOW)
                number++;
            if (player.hasEffect(ModMobEffects.GREEN_POWDER) && pollenType == PollenType.GREEN)
                number++;
            if (player.hasEffect(ModMobEffects.PINK_POWDER) && pollenType == PollenType.PINK)
                number++;
            if (player.hasEffect(ModMobEffects.PURPLE_POWDER) && pollenType == PollenType.PURPLE)
                number++;
            if (player.hasEffect(ModMobEffects.BLUE_POWDER) && pollenType == PollenType.BLUE)
                number++;
            if (player.hasEffect(ModMobEffects.RAINBOW_SMOOTHIE))
                number += level.getRandom().nextIntBetweenInclusive(1, 2);
            if (player.hasEffect(ModMobEffects.ZENITH_MIX))
                number += 5;

            BlockState layerState = level.getBlockState(blockPos.above(3));
            if (player.hasEffect(ModMobEffects.OPTIMISATION))
                if (layerState.is(ModBlocks.REDSTONE_LAYER)) {
                    RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
                    if (type == RedstoneType.REDSTONE)
                        number += level.getRandom().nextIntBetweenInclusive(1, 2);
                    if (type == RedstoneType.ELECTRIC)
                        number += 3;
                    if (type == RedstoneType.CRYSTAL_REDSTONE)
                        number += level.getRandom().nextIntBetweenInclusive(4, 5);
                    if (type == RedstoneType.CRYSTALLIZED_ELECTRIC)
                        number += 6;
                }

            if (player.hasEffect(ModMobEffects.POLLEN_BOOST))
                if (level.getRandom().nextFloat() <= (player.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier() + 1) * 0.15)
                    number++;
            if (player.hasEffect(ModMobEffects.POLLEN_BOOST_PLUS))
                if (level.getRandom().nextFloat() <= (player.getEffect(ModMobEffects.POLLEN_BOOST_PLUS).getAmplifier() + 1) * 0.15)
                    number++;
            if (player.hasEffect(ModMobEffects.POLLEN_HOUR))
                number += 2;

            if (source == BreakSource.REPEATER && mainhand.is(ModItems.REDSTONE_DOOHICKEY))
                number += 4;
            if (source == BreakSource.REPEATER && mainhand.is(ModItems.REDSTONE_THINGAMAJIG))
                number += 9;


            boolean doubleAttribute = false;
            boolean doubleWestAttribute = false;
            boolean doubleMadScientist = false;
            boolean doubleUltimateAttribute = false;
            boolean talisman = false;
            if (player instanceof ServerPlayer) {
                for (ItemStack item : player.getInventory().items) {
                    if ((item.is(ModItems.STRENGTH_TALISMAN) && level.getRandom().nextFloat() <= 0.40F))
                        number++;
                    if ((item.is(ModItems.WELL_FED_TALISMAN_MK1) && level.getRandom().nextFloat() <= 0.01F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK2) && level.getRandom().nextFloat() <= 0.02F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK3) && level.getRandom().nextFloat() <= 0.03F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK4) && level.getRandom().nextFloat() <= 0.04F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK5) && level.getRandom().nextFloat() <= 0.05F))
                        number++;
                    else if (item.is(ModItems.COLLECTION_TALISMAN_MK1)) {
                        if (level.getRandom().nextFloat() <= 0.25F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.35F && pollenType == PollenType.BLUE)
                            number++;
                    } else if (item.is(ModItems.COLLECTION_TALISMAN_MK2)) {
                        if (level.getRandom().nextFloat() <= 0.5F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.55F && pollenType == PollenType.BLUE)
                            number++;
                    } else if (item.is(ModItems.COLLECTION_TALISMAN_MK3)) {
                        if (level.getRandom().nextFloat() <= 0.75F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.75F && pollenType == PollenType.BLUE)
                            number++;
                    } else if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK1)) {
                        if (level.getRandom().nextFloat() <= 0.35F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.05F)
                            doubleMadScientist = true;
                    } else if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK2)) {
                        if (level.getRandom().nextFloat() <= 0.70F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.10F)
                            doubleMadScientist = true;
                    } else if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK3)) {
                        number++;
                        if (level.getRandom().nextFloat() <= 0.20F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.15F)
                            doubleMadScientist = true;
                    } else if (item.is(ModItems.WEST_TALISMAN_MK1)) {
                        fruitChance += 0.0015F;
                        if (level.getRandom().nextFloat() <= 0.60F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.04F)
                            doubleWestAttribute = true;
                    } else if (item.is(ModItems.WEST_TALISMAN_MK2)) {
                        fruitChance += 0.0030F;
                        if (level.getRandom().nextFloat() <= 0.30F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.08F)
                            doubleWestAttribute = true;
                    } else if (item.is(ModItems.WEST_TALISMAN_MK3)) {
                        fruitChance += 0.0050F;
                        number++;
                        if (level.getRandom().nextFloat() <= 0.15F)
                            doubleWestAttribute = true;
                    } else if (item.is(ModItems.ULTIMATE_TALISMAN_MKINF)) {
                        number += 3;
                        fruitChance += 0.0050F;
                        if (level.getRandom().nextFloat() <= 0.35F)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.75F && pollenType == PollenType.BLUE)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.27F)
                            doubleUltimateAttribute = true;
                    } else if (item.is(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED)) {
                        number += 4;
                        fruitChance += 0.0085F;
                        if (pollenType == PollenType.BLUE)
                            number++;
                        if (level.getRandom().nextFloat() <= 0.35F)
                            doubleUltimateAttribute = true;
                    } else if (item.is(ModItems.IRISH_FAMINE_TALISMAN)) {
                        irishFamine = true;
                    }

                    //TALISMAN ATTRIBUTES
                    if (!talisman && item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> zooge = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;

                        for (BonusType type : zooge) {
                            float jerry = level.getRandom().nextFloat();

                            float chance = type.chances[tier];
                            int floor = Mth.floor(chance);
                            switch (type) {
                                case OVERALL -> {
                                    number += floor;
                                    if (jerry < chance - floor)
                                        number++;
                                }
                                case WHITE -> {
                                    if (pollenType == PollenType.WHITE) {
                                        number += floor;
                                        if (jerry < chance - floor)
                                            number++;
                                    }
                                }
                                case YELLOW -> {
                                    if (pollenType == PollenType.YELLOW) {
                                        number += floor;
                                        if (jerry < chance - floor)
                                            number++;
                                    }
                                }
                                case GREEN -> {
                                    if (pollenType == PollenType.GREEN) {
                                        number += floor;
                                        if (jerry < chance - floor)
                                            number++;
                                    }
                                }
                                case PINK -> {
                                    if (pollenType == PollenType.PINK) {
                                        number += floor;
                                        if (jerry < chance - floor)
                                            number++;
                                    }
                                }
                                case PURPLE -> {
                                    if (pollenType == PollenType.PURPLE) {
                                        number += floor;
                                        if (jerry < chance - floor)
                                            number++;
                                    }
                                }
                                case INSTANT_CONVERT -> {
                                    if (jerry < chance)
                                        instantConvert = true;
                                }
                                case DOUBLE_POLLEN -> {
                                    number += floor;
                                    if (jerry < chance - floor)
                                        doubleAttribute = true;
                                }
                            }
                        }
                        talisman = true;
                    }
                }
            }

            /////////////////////////armor

            if (belt.is(ModItems.POLLEN_BELT) && level.getRandom().nextFloat() <= 0.15F)
                number++;
            if (belt.is(ModItems.GOLDEN_HONEY_BELT) && level.getRandom().nextFloat() <= 0.55F)
                number++;
            if (belt.is(ModItems.PLATINUM_HONEY_BELT)) {
                number += 2;
                if (level.getRandom().nextFloat() <= 0.10F)
                    number++;
            }

            if (gloves.is(ModItems.POLLEN_GLOVES) && level.getRandom().nextFloat() <= 0.15F)
                number++;
            if (gloves.is(ModItems.GOLDEN_HONEY_GLOVES) && level.getRandom().nextFloat() <= 0.50F)
                number++;
            if (gloves.is(ModItems.PLATINUM_HONEY_GLOVES)) {
                number += 2;
                if (level.getRandom().nextFloat() <= 0.25F)
                    number++;
            }


            for (ItemStack itemStack : player.getArmorAndBodyArmorSlots()) {
                if (itemStack.is(ModItems.POLLEN_HELMET)) {
                    if (level.getRandom().nextFloat() <= 0.2F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.1F && pollenType == PollenType.WHITE)
                        number++;
                } else if (itemStack.is(ModItems.POLLEN_CHESTPLATE) && level.getRandom().nextFloat() <= 0.25F) {
                    number++;
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.POLLEN_LEGGINGS)) {
                    if (level.getRandom().nextFloat() <= 0.20F)
                        number++;
                } else if (itemStack.is(ModItems.POLLEN_BOOTS)) {
                    if (level.getRandom().nextFloat() <= 0.15F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.03F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_HELMET)) {
                    if (level.getRandom().nextFloat() <= 0.75F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.4F && pollenType == PollenType.WHITE)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.30F && pollenType == PollenType.YELLOW)
                        number++;
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_CHESTPLATE)) {
                    if (level.getRandom().nextFloat() <= 0.80F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.35F && pollenType == PollenType.GREEN)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_LEGGINGS)) {
                    if (level.getRandom().nextFloat() <= 0.55F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.45F && pollenType == PollenType.PINK)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.06F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_BOOTS)) {
                    if (level.getRandom().nextFloat() <= 0.60F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.40F && pollenType == PollenType.PURPLE)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_HELMET)) {
                    number += 2;
                    if (level.getRandom().nextFloat() <= 0.50F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.70F && pollenType == PollenType.WHITE)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.85F && pollenType == PollenType.YELLOW)
                        number++;
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_CHESTPLATE)) {
                    number += 2;
                    if (level.getRandom().nextFloat() <= 0.65F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.85F && pollenType == PollenType.GREEN)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_LEGGINGS)) {
                    number += 2;
                    if (level.getRandom().nextFloat() <= 0.10F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.90F && pollenType == PollenType.PINK)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.1F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_BOOTS)) {
                    number += 2;
                    if (level.getRandom().nextFloat() <= 0.65F)
                        number++;
                    if (level.getRandom().nextFloat() <= 0.90F && pollenType == PollenType.PURPLE)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 72000, 1, false, false, true));
                }
            }
            ///////////////////////

            if (source == BreakSource.BOMB && mainhand.is(ModItems.EXPLOSCYTHE))
                number *= 1.75F;
            if (source == BreakSource.BOMB && mainhand.is(ModItems.EXPLOSCYTHE_EX))
                number *= 3F;


            if (player.hasEffect(ModMobEffects.ZENITH_MIX))
                number *= 1.5F;

            if (gloves.is(ModItems.POLLEN_GLOVES) && level.getRandom().nextFloat() <= 0.04F)
                number *= 2;
            if (gloves.is(ModItems.GOLDEN_HONEY_GLOVES) && level.getRandom().nextFloat() <= 0.08F)
                number *= 2;
            if (gloves.is(ModItems.PLATINUM_HONEY_GLOVES) && level.getRandom().nextFloat() <= 0.15F)
                number *= 2;

            if (doubleAttribute)
                number *= 2;
            if (doubleWestAttribute)
                number *= 2;
            if (doubleMadScientist)
                number *= 2;
            if (doubleUltimateAttribute)
                number *= 2;

            if (player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && level.getRandom().nextFloat() <= 0.15F)
                number *= 2;
            if (player.hasEffect(ModMobEffects.OPTIMISATION))
                number *= 1.5F;
            if (!player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && player.hasEffect(ModMobEffects.EVIL_MIX) && level.getRandom().nextFloat() <= 0.07F)
                number *= 2;
            if (player.hasEffect(ModMobEffects.CRIT_CHANCE)) {
                if (level.getRandom().nextFloat() <= (player.getEffect(ModMobEffects.CRIT_CHANCE).getAmplifier() + 1) * 0.05) {
                    if (level instanceof ServerLevel serverLevel)
                        serverLevel.sendParticles(ModParticles.EXCLAMATION, true, true, blockPos.getX() + 0.5F, blockPos.getY() + 1.5F, blockPos.getZ() + 0.5F, 1, 0.0, 0.0, 0.0, 0.0);
                    number *= 2F;
                    instantConvert = true;
                }
            }

            if (pollenType == PollenType.YELLOW)
                number *= 2;
            if (pollenType == PollenType.BLUE)
                number *= 1.5F;

            BlockState atomicState = level.getBlockState(blockPos.above(2));
            if (atomicState.is(ModBlocks.ATOMIC_LAYER)) {
                if (pollenType == PollenType.WHITE)
                    number *= 2;
                else number *= 4;
            }

            //INSTA CONVERT CHANCES

            if (belt.is(ModItems.POLLEN_BELT))
                convert -= 0.05F;
            else if (belt.is(ModItems.GOLDEN_HONEY_BELT))
                convert -= 0.10F;
            else if (belt.is(ModItems.PLATINUM_HONEY_GLOVES))
                convert -= 0.15F;
            if (pollenType == PollenType.PINK)
                convert -= 0.5F;
            if (mainhand.is(ModItems.HONEY_SCEPTRE))
                convert -= 0.1F;
            else if (mainhand.is(ModItems.PLATINUM_SCEPTRE))
                convert -= 0.2F;
            else if (mainhand.is(ModItems.REDSTONE_DOOHICKEY)) {
                convert -= 0.15F;
                autoCompact = true;
            } else if (mainhand.is(ModItems.REDSTONE_THINGAMAJIG)) {
                convert -= 0.25F;
                autoCompact = true;
            } else if (mainhand.is(ModItems.EXPLOSCYTHE)) {
                convert -= 0.15F;
                autoCompact = true;
            } else if (mainhand.is(ModItems.EXPLOSCYTHE_EX)) {
                convert -= 0.25F;
                autoCompact = true;
            } else if (mainhand.is(ModItems.COAGO_BALLER))
                autoCompact = true;
            else if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER))
                autoCompact = true;
            if (player.hasEffect(ModMobEffects.LESSER_INSTANT_CONVERSION))
                convert -= 0.1F * (player.getEffect(ModMobEffects.LESSER_INSTANT_CONVERSION).getAmplifier() + 1);
            if (player.hasEffect(ModMobEffects.FIZZY_DRINK))
                convert -= 0.25F;

            if (player.hasEffect(ModMobEffects.OPTIMISATION)) {
                instantConvert = false;
                convert += 100F;
            }

            if (convert <= 0.0F || player.hasEffect(ModMobEffects.INSTANT_CONVERSION))
                instantConvert = true;

            //THE BING
            Item item = instantConvert ? ModItems.HONEY : ModItems.POLLEN;
            int intNumber = Math.round(number);
            int sixtyFours = Mth.floorDiv(intNumber, 64);
            if (autoCompact) {
                Item compressedItem = instantConvert ? ModItems.HONEY_JAR : ModItems.COMPRESSED_POLLEN;
                if (instantConvert) {
                    int hintNumber = Mth.floorDiv(intNumber, 64);
                    if (hintNumber > 0) {
                        spliterate(level, blockPos, player, compressedItem, hintNumber);
                        popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber % 64), player);
                    } else popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber), player);
                } else {
                    int hintNumber = Mth.floorDiv(intNumber, 16);
                    if (hintNumber > 0) {
                        spliterate(level, blockPos, player, compressedItem, hintNumber);
                        popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber % 16), player);
                    } else popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber), player);
                }
            } else {
                for (int i = 0; i < sixtyFours; i++)
                    popPlayerboundResource(level, blockPos, new ItemStack(item, 64), player);
                popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber % 64), player);
            }
            for (Sprout sprout : level.getEntitiesOfClass(Sprout.class, new AABB(blockPos).inflate(14)))
                sprout.setHealth(sprout.getHealth() - intNumber);

            level.scheduleTick(blockPos, blockState.getBlock(), getDelay(blockState, blockPos, level));

            blockState = blockState.setValue(HEIGHT, Math.min(height + getProportionateNumber(blockState.getValue(COUNT), level.getRandom().nextIntBetweenInclusive(1, 2)), HEIGHT.max));
            if (pollenType == PollenType.BLUE)
                blockState = dropAndSetHeight(level, blockPos, blockState, player);
        }

        //THE FRUITS
        for (ItemStack itemStack : player.getArmorAndBodyArmorSlots()) {
            if (itemStack.is(ModItems.POLLEN_HELMET))
                fruitChance += 0.02F;
            if (itemStack.is(ModItems.GOLDEN_HONEY_HELMET))
                fruitChance += 0.025F;
            if (itemStack.is(ModItems.PLATINUM_HONEY_HELMET))
                fruitChance += 0.03F;
        }

        if (player.hasEffect(ModMobEffects.DASTARDLY_DAIQUIRI))
            fruitChance *= 1.5F;

        if (irishFamine)
            fruitChance = 0;

        if (level.getRandom().nextFloat() < fruitChance) {
            Set<String> tags = player.getTags();
            ItemStack fruit = ItemStack.EMPTY;
            if (tags.contains("1"))
                fruit = new ItemStack(ModItems.OAK_APPLE, 1);
            if (tags.contains("2"))
                fruit = new ItemStack(ModItems.APRICOT, 1);
            if (tags.contains("3"))
                fruit = new ItemStack(ModItems.ELDERBERRIES, 1);
            if (tags.contains("4"))
                fruit = new ItemStack(ModItems.GRAPES, 1);
            if (tags.contains("5"))
                fruit = new ItemStack(ModItems.OLIVE, 1);
            if (tags.contains("6"))
                fruit = new ItemStack(ModItems.FIG, 1);
            if (tags.contains("7"))
                fruit = new ItemStack(ModItems.BANANA, 1);
            if (tags.contains("8"))
                fruit = new ItemStack(ModItems.CHERRIES, 1);
            if (tags.contains("9"))
                fruit = new ItemStack(ModItems.AVOCADO, 1);
            if (tags.contains("10"))
                fruit = new ItemStack(ModItems.RAISINS, 1);
            if (tags.contains("11"))
                fruit = new ItemStack(ModItems.SQUASH, 1);
            if (tags.contains("12"))
                fruit = new ItemStack(ModItems.GUAVA, 1);
            if (tags.contains("13"))
                fruit = new ItemStack(ModItems.MULTI_HYPHAE, 1);
            if (tags.contains("14"))
                fruit = new ItemStack(ModItems.PEAR, 1);
            if (tags.contains("15"))
                fruit = new ItemStack(ModItems.PLUM, 1);
            if (tags.contains("16"))
                fruit = new ItemStack(ModItems.BEANS, 1);
            popPlayerboundResource(level, blockPos, fruit, player);
        }

        if (level.getRandom().nextFloat() < (fruitChance / 2))
            popPlayerboundResource(level, blockPos, new ItemStack(ModItems.SLIME_WAD, 1), player);

        return blockState;
    }

    private static void spliterate(Level level, BlockPos blockPos, Player player, Item compressedItem, int hintNumber) {
        if (hintNumber >= 64) {
            int hsixtyFours = Mth.floorDiv(hintNumber, 64);
            for (int i = 0; i < hsixtyFours; i++)
                popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, 64), player);
            popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, hintNumber % 64), player);
        } else popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, hintNumber), player);
    }

    public static void popPlayerboundResource(Level level, BlockPos pos, ItemStack stack, Player player) {
        double d = (double) EntityType.ITEM.getHeight() / 2.0;
        double e = (double) pos.getX() + 0.5 + Mth.nextDouble(level.random, -0.25, 0.25);
        double f = (double) pos.getY() + 0.5 + Mth.nextDouble(level.random, -0.25, 0.25) - d;
        double g = (double) pos.getZ() + 0.5 + Mth.nextDouble(level.random, -0.25, 0.25);
        popResource(level, () -> {
            ItemEntity itemEntity = new ItemEntity(level, e, f, g, stack);
            itemEntity.setTarget(player.getUUID());
            return itemEntity;
        }, stack);
    }

    @Override
    public void destroy(LevelAccessor levelAccessor, BlockPos blockPos, BlockState blockState) {
        levelAccessor.setBlock(blockPos, blockState, 3);
    }

    @Override
    protected void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        int height = Math.max(blockState.getValue(HEIGHT) - getProportionateNumber(blockState.getValue(COUNT), serverLevel.getRandom().nextIntBetweenInclusive(1, 2)), HEIGHT.min);
        serverLevel.setBlock(blockPos, blockState.setValue(HEIGHT, height), Block.UPDATE_ALL);
        if (height > HEIGHT.min) serverLevel.scheduleTick(blockPos, this, getDelay(blockState, blockPos, serverLevel));
        BlockState above = serverLevel.getBlockState(blockPos.above(3));
        if (above.is(ModBlocks.REDSTONE_LAYER)) {
            RedstoneType type = above.getValue(RedstoneLayerBlock.TYPE);
            if (type == RedstoneType.REDSTONE || type == RedstoneType.CRYSTAL_REDSTONE)
                serverLevel.sendParticles(ModParticles.REDSTONE,
                        blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5,
                        10, 0.25, 0, 0.25, 1);
            if (type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC)
                serverLevel.sendParticles(ModParticles.ELECTRIC,
                        blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5,
                        10, 0.25, 0, 0.25, 1);
        }
    }

    public static int getDelay(BlockState blockState, BlockPos blockPos, Level level) {
        int ticks = blockState.getValue(TYPE) == PollenType.GREEN ? 40 : 80;
        BlockState blocky = level.getBlockState(blockPos.above(3));
        if (level.isRaining())
            ticks /= 2;
        if (blocky.is(ModBlocks.REDSTONE_LAYER)) {
            ticks /= 2;
            BlockPos above = blockPos.above();
            RedstoneType type = blocky.getValue(RedstoneLayerBlock.TYPE);
            if (type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC) {
                ticks /= 2;
                if (level instanceof ServerLevel serverLevel)
                    serverLevel.sendParticles(ModParticles.ELECTRIC,
                            above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                            10, 0.25, 0, 0.25, 1);
            }
            if (type == RedstoneType.REDSTONE || type == RedstoneType.CRYSTAL_REDSTONE) {
                if (level instanceof ServerLevel serverLevel)
                    serverLevel.sendParticles(ModParticles.REDSTONE,
                            above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                            10, 0.25, 0, 0.25, 1);
            }
        }
        return ticks;
    }

    public static ItemStack itemStack(ItemStack itemStack, PollenType type, int count) {
        if (type == PollenType.WHITE && count == 1) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type).with(COUNT, count));
        return itemStack;
    }

    public static int getProportionateNumber(int count, int random) {
        return switch (count) {
            case 1 -> 2;
            case 2 -> random;
            default -> 1;
        };
    }


    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (level.isRaining() && random.nextFloat() <= 0.05F) {
            float x = pos.getX() + 0.5F;
            float z = pos.getZ() + 0.5F;
            float y = pos.getY() + 1.2F;

            double randX = x + (random.nextFloat() - 0.5);
            double randZ = z + (random.nextFloat() - 0.5);
            level.addParticle(ParticleTypes.CLOUD, randX, y, randZ, 0.0, 0.0, 0.0);
        }
    }
}
