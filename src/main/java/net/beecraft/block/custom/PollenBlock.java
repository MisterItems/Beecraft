package net.beecraft.block.custom;

import net.beecraft.block.BreakSource;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.PollenType;
import net.beecraft.block.RedstoneType;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.BeeType;
import net.beecraft.entity.custom.Sprout;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.BonusType;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.custom.TalismanItem;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.particle.ModParticles;
import net.beecraft.tag.ModItemTags;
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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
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

import java.util.List;
import java.util.Set;

public class PollenBlock extends Block {
    public final int flowerCount;
    public final IntegerProperty heightProperty;
    public static final EnumProperty<PollenType> TYPE = EnumProperty.create("type", PollenType.class);
    public final VoxelShape[] shapeByHeight;

    public PollenBlock(Properties properties, int maxHeight, int flowerCount) {
        super(properties);
        heightProperty = IntegerProperty.create("height", 1, maxHeight);

        StateDefinition.Builder<Block, BlockState> builder = new StateDefinition.Builder<>(this);
        createBlockStateDefinition(builder);
        stateDefinition = builder.create(Block::defaultBlockState, BlockState::new);

        shapeByHeight = new VoxelShape[maxHeight];
        for (int i = 0; i < maxHeight; i++)
            shapeByHeight[i] = Block.box(0, 0, 0, 16, Mth.floor(Mth.lerp((float) i / (float) (maxHeight - 1), 1.0F, 16.0F)), 16);
        registerDefaultState(stateDefinition.any().setValue(heightProperty, maxHeight).setValue(TYPE, PollenType.WHITE));

        this.flowerCount = flowerCount;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        if (heightProperty != null) builder.add(heightProperty, TYPE);
    }

    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return shapeByHeight[blockState.getValue(heightProperty) - 1];
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        if (player.getAbilities().instabuild) {
            super.playerWillDestroy(level, blockPos, blockState, player);
            return Blocks.AIR.defaultBlockState();
        }
        super.playerWillDestroy(level, blockPos, blockState, player);
        return dropAndSetHeight(level, blockPos, blockState, player);
    }

    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        return dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
    }

    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player, BreakSource source) {
        PollenType pollenType = blockState.getValue(TYPE);
        PollenBlock pollenBlock = (PollenBlock) blockState.getBlock();
        IntegerProperty heightProperty = pollenBlock.heightProperty;
        int height = blockState.getValue(heightProperty);
        float fruitChance = 0.02F;
        boolean irishFamine = false;
        boolean rareIrishFamine = false;

        boolean instantConvert = false;
        RandomSource random = level.getRandom();
        boolean doubleAttribute = false;
        boolean doubleWestAttribute = false;
        boolean doubleMadScientist = false;
        boolean doubleUltimateAttribute = false;
        boolean talisman = false;
        float number = switch (pollenBlock.flowerCount) {
            case 2 -> 3;
            case 3 -> 4;
            case 4 -> 5;
            case 5 -> 7;
            default -> 2;
        };
        if (player instanceof ServerPlayer) {
            for (ItemStack item : player.getInventory().getNonEquipmentItems()) {
                if (item.is(ModItems.IRISH_FAMINE_TALISMAN) || item.is(ModItems.IRISH_FAMINE_TALISMAN_ALL))
                    irishFamine = true;
                if (item.is(ModItems.IRISH_FAMINE_TALISMAN_ALL))
                    rareIrishFamine = true;
                if (height > heightProperty.min) {
                    if ((item.is(ModItems.STRENGTH_TALISMAN) && random.nextFloat() <= 0.40F))
                        number++;
                    if ((item.is(ModItems.WELL_FED_TALISMAN_MK1) && random.nextFloat() <= 0.01F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK2) && random.nextFloat() <= 0.02F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK3) && random.nextFloat() <= 0.03F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK4) && random.nextFloat() <= 0.04F)
                            || (item.is(ModItems.WELL_FED_TALISMAN_MK5) && random.nextFloat() <= 0.05F))
                        number++;
                    else if (item.is(ModItems.COLLECTION_TALISMAN_MK1)) {
                        if (random.nextFloat() <= 0.25F)
                            number++;
                        if (random.nextFloat() <= 0.35F && pollenType == PollenType.BLUE)
                            number++;
                    } else if (item.is(ModItems.COLLECTION_TALISMAN_MK2)) {
                        if (random.nextFloat() <= 0.5F)
                            number++;
                        if (random.nextFloat() <= 0.55F && pollenType == PollenType.BLUE)
                            number++;
                    } else if (item.is(ModItems.COLLECTION_TALISMAN_MK3)) {
                        if (random.nextFloat() <= 0.75F)
                            number++;
                        if (random.nextFloat() <= 0.75F && pollenType == PollenType.BLUE)
                            number++;
                    } else if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK1)) {
                        if (random.nextFloat() <= 0.35F)
                            number++;
                        if (random.nextFloat() <= 0.05F)
                            doubleMadScientist = true;
                    } else if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK2)) {
                        if (random.nextFloat() <= 0.70F)
                            number++;
                        if (random.nextFloat() <= 0.10F)
                            doubleMadScientist = true;
                    } else if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK3)) {
                        number++;
                        if (random.nextFloat() <= 0.20F)
                            number++;
                        if (random.nextFloat() <= 0.15F)
                            doubleMadScientist = true;
                    } else if (item.is(ModItems.WEST_TALISMAN_MK1)) {
                        fruitChance += 0.0015F;
                        if (random.nextFloat() <= 0.60F)
                            number++;
                        if (random.nextFloat() <= 0.04F)
                            doubleWestAttribute = true;
                    } else if (item.is(ModItems.WEST_TALISMAN_MK2)) {
                        fruitChance += 0.0030F;
                        if (random.nextFloat() <= 0.30F)
                            number++;
                        if (random.nextFloat() <= 0.08F)
                            doubleWestAttribute = true;
                    } else if (item.is(ModItems.WEST_TALISMAN_MK3)) {
                        fruitChance += 0.0050F;
                        number++;
                        if (random.nextFloat() <= 0.15F)
                            doubleWestAttribute = true;
                    } else if (item.is(ModItems.ULTIMATE_TALISMAN_MKINF)) {
                        number += 3;
                        fruitChance += 0.0050F;
                        if (random.nextFloat() <= 0.35F)
                            number++;
                        if (random.nextFloat() <= 0.75F && pollenType == PollenType.BLUE)
                            number++;
                        if (random.nextFloat() <= 0.27F)
                            doubleUltimateAttribute = true;
                    } else if (item.is(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED)) {
                        number += 4;
                        fruitChance += 0.0085F;
                        if (pollenType == PollenType.BLUE)
                            number++;
                        if (random.nextFloat() <= 0.35F)
                            doubleUltimateAttribute = true;
                    }

                    //TALISMAN ATTRIBUTES
                    if (!talisman && item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> zooge = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;

                        for (BonusType type : zooge) {
                            float jerry = random.nextFloat();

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
        }
        if (height > heightProperty.min) {
            float convert = random.nextFloat();
            boolean autoCompact = false;
            ItemStack mainhand = player.getMainHandItem();
            ItemStack offhand = player.getOffhandItem();
            ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
            ItemStack gloves = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.GLOVES);
            float rand = random.nextFloat();

            //POLLEN BONUSES
            if (mainhand.is(ModItems.GOLDEN_SAW) && rand < 0.2F)
                number++;
            if (mainhand.is(ModItems.GOLDEN_SAW) && pollenType == PollenType.YELLOW)
                number++;

            if (mainhand.is(ModItems.FRYING_PAN) && rand < 0.4F)
                number++;
            if (mainhand.is(ModItems.FRYING_PAN) && pollenType == PollenType.GREEN)
                number += 2;

            if (mainhand.is(ModItems.PLATINUM_SCEPTRE))
                number++;
            if (mainhand.is(ModItems.PLATINUM_SCEPTRE) && pollenType == PollenType.PINK)
                number += 1.5F;

            if (mainhand.is(ModItems.REDSTONE_DOOHICKEY))
                number += 3.5F;
            if (mainhand.is(ModItems.REDSTONE_DOOHICKEY) && pollenType == PollenType.YELLOW)
                number += 1.5F;

            if (mainhand.is(ModItems.REDSTONE_DOOHICKEY)) {
                number += 7.5F;
                if (pollenType == PollenType.YELLOW)
                    number += 3.5F;
            }

            if (mainhand.is(ModItems.COAGO_BALLER))
                number += 2.5F;
            if (mainhand.is(ModItems.COAGO_BALLER) && pollenType == PollenType.PURPLE)
                number += 1.5F;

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
                    number += 1.5F;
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
                    if (random.nextFloat() <= 0.35F)
                        number++;
                }
            }
            if (mainhand.is(ModItems.COAGO_BALLER) && pollenType == PollenType.PURPLE)
                number += 1.5F;

            if (offhand.is(ModItems.POLLEN_CHARM) && random.nextFloat() < 0.3F)
                number++;
            else if (offhand.is(ModItems.GOLDEN_HONEY_CHARM) && random.nextFloat() < 0.85F)
                number++;
            else if (offhand.is(ModItems.PLATINUM_HONEY_CHARM)) {
                number += 2;
                if (random.nextFloat() < 0.5F)
                    number++;
            } else if (offhand.is(ModItems.PRISMATIC_WAX_CHARM)) {
                number += 6;
                if (random.nextFloat() < 0.5F)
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
                number += 1.5F;
            if (player.hasEffect(ModMobEffects.ZENITH_MIX))
                number += 5;

            BlockState layerState = level.getBlockState(blockPos.above(3));
            if (layerState.is(ModBlocks.REDSTONE_LAYER)) {
                RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
                float redstoneMult =
                        switch (type) {
                            case REDSTONE -> 1.5F;
                            case ELECTRIC -> 3.0F;
                            case CRYSTAL_REDSTONE -> 4.5F;
                            case CRYSTALLIZED_ELECTRIC -> 6.0F;
                        };
                if (mainhand.is(ModItems.REDSTONE_DOOHICKEY))
                    redstoneMult *= 2.0F;
                else if (mainhand.is(ModItems.REDSTONE_THINGAMAJIG))
                    redstoneMult *= 3.5F;
                if (player.hasEffect(ModMobEffects.OVERCLOCKED))
                    redstoneMult *= 3.0F;
                number += redstoneMult;
            }

            if (player.hasEffect(ModMobEffects.POLLEN_BOOST))
                if (random.nextFloat() <= (player.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier() + 1) * 0.15)
                    number++;
            if (player.hasEffect(ModMobEffects.POLLEN_BOOST_PLUS))
                if (random.nextFloat() <= (player.getEffect(ModMobEffects.POLLEN_BOOST_PLUS).getAmplifier() + 1) * 0.15)
                    number++;
            if (player.hasEffect(ModMobEffects.POLLEN_HOUR))
                number += 2;

            if (source == BreakSource.REPEATER && mainhand.is(ModItems.REDSTONE_DOOHICKEY))
                number += 4;
            if (source == BreakSource.REPEATER && mainhand.is(ModItems.REDSTONE_THINGAMAJIG))
                number += 9;

            /////////////////////////armor

            if (belt.is(ModItems.POLLEN_BELT)) {
                if (random.nextFloat() <= 0.15F)
                    number++;
            } else if (belt.is(ModItems.GOLDEN_HONEY_BELT)) {
                if (random.nextFloat() <= 0.55F)
                    number++;
            } else if (belt.is(ModItems.PLATINUM_HONEY_BELT)) {
                number += 2;
                if (random.nextFloat() <= 0.1F)
                    number++;
            } else if (belt.is(ModItems.PRISMATIC_WAX_BELT)) {
                number += 6;
                if (random.nextFloat() <= 0.25F)
                    number++;
            } else if (belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT)) {
                number += 14;
                if (random.nextFloat() <= 0.5F)
                    number++;
            } else if (belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT)) {
                number += 7;
                if (random.nextFloat() <= 0.65F)
                    number++;
            } else if (belt.is(ModItems.VOLTAIC_ELECTRIBELT)) {
                number += 13;
                if (random.nextFloat() <= 0.9F)
                    number++;
            }

            if (gloves.is(ModItems.POLLEN_GLOVES)) {
                if (random.nextFloat() <= 0.15F)
                    number++;
            } else if (gloves.is(ModItems.GOLDEN_HONEY_GLOVES)) {
                if (random.nextFloat() <= 0.5F)
                    number++;
            } else if (gloves.is(ModItems.PLATINUM_HONEY_GLOVES)) {
                number += 2;
                if (random.nextFloat() <= 0.25F)
                    number++;
            } else if (gloves.is(ModItems.PRISMATIC_WAX_GLOVES)) {
                number += 6;
                if (random.nextFloat() <= 0.45F)
                    number++;
            }

            for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
                if (!equipmentSlot.isArmor()) continue;
                ItemStack itemStack = player.getItemBySlot(equipmentSlot);
                if (itemStack.is(ModItems.POLLEN_HELMET)) {
                    if (random.nextFloat() <= 0.2F)
                        number++;
                    if (random.nextFloat() <= 0.1F && pollenType == PollenType.WHITE)
                        number++;
                } else if (itemStack.is(ModItems.POLLEN_CHESTPLATE) && random.nextFloat() <= 0.25F) {
                    number++;
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.POLLEN_LEGGINGS)) {
                    if (random.nextFloat() <= 0.20F)
                        number++;
                } else if (itemStack.is(ModItems.POLLEN_BOOTS)) {
                    if (random.nextFloat() <= 0.15F)
                        number++;
                    if (random.nextFloat() <= 0.03F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_HELMET)) {
                    if (random.nextFloat() <= 0.75F)
                        number++;
                    if (random.nextFloat() <= 0.4F && pollenType == PollenType.WHITE)
                        number++;
                    if (random.nextFloat() <= 0.30F && pollenType == PollenType.YELLOW)
                        number++;
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_CHESTPLATE)) {
                    if (random.nextFloat() <= 0.80F)
                        number++;
                    if (random.nextFloat() <= 0.35F && pollenType == PollenType.GREEN)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_LEGGINGS)) {
                    if (random.nextFloat() <= 0.55F)
                        number++;
                    if (random.nextFloat() <= 0.45F && pollenType == PollenType.PINK)
                        number++;
                    if (random.nextFloat() <= 0.06F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.GOLDEN_HONEY_BOOTS)) {
                    if (random.nextFloat() <= 0.60F)
                        number++;
                    if (random.nextFloat() <= 0.40F && pollenType == PollenType.PURPLE)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_HELMET)) {
                    number += 2;
                    if (random.nextFloat() <= 0.50F)
                        number++;
                    if (random.nextFloat() <= 0.70F && pollenType == PollenType.WHITE)
                        number++;
                    if (random.nextFloat() <= 0.85F && pollenType == PollenType.YELLOW)
                        number++;
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_CHESTPLATE)) {
                    number += 2;
                    if (random.nextFloat() <= 0.65F)
                        number++;
                    if (random.nextFloat() <= 0.85F && pollenType == PollenType.GREEN)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 72000, 0, false, false, true));
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_LEGGINGS)) {
                    number += 2;
                    if (random.nextFloat() <= 0.10F)
                        number++;
                    if (random.nextFloat() <= 0.90F && pollenType == PollenType.PINK)
                        number++;
                    if (random.nextFloat() <= 0.1F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.PLATINUM_HONEY_BOOTS)) {
                    number += 2;
                    if (random.nextFloat() <= 0.65F)
                        number++;
                    if (random.nextFloat() <= 0.90F && pollenType == PollenType.PURPLE)
                        number++;
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 1, false, false, true));
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_HELMET)) {
                    number += 6;
                    if (random.nextFloat() <= 0.50F)
                        number++;
                    if (pollenType == PollenType.WHITE)
                        number += 2;
                    if (pollenType == PollenType.YELLOW)
                        number += 2;
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_CHESTPLATE)) {
                    number += 6;
                    if (random.nextFloat() <= 0.25F)
                        number++;
                    if (pollenType == PollenType.GREEN)
                        number += 2;
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 72000, 1, false, false, true));
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_LEGGINGS)) {
                    number += 5;
                    if (random.nextFloat() <= 0.35F)
                        number++;
                    if (pollenType == PollenType.PINK)
                        number += 2;
                    if (random.nextFloat() <= 0.15F)
                        instantConvert = true;
                } else if (itemStack.is(ModItems.PRISMATIC_WAX_BOOTS)) {
                    number += 5;
                    if (random.nextFloat() <= 0.65F)
                        number++;
                    if (pollenType == PollenType.PURPLE)
                        number += 2;
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 2, false, false, true));
                }
            }

            int wellRoundedLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.WELL_ROUNDED), player);
            if (random.nextFloat() <= 0.10F * wellRoundedLevel)
                number++;
            ///////////////////////

            if (source == BreakSource.BOMB && mainhand.is(ModItems.EXPLOSCYTHE))
                number *= 1.5F;
            else if (source == BreakSource.BOMB && mainhand.is(ModItems.EXPLOSCYTHE_EX))
                number *= 2.5F;

            if (player.hasEffect(ModMobEffects.ZENITH_MIX))
                number *= 1.5F;

            if (gloves.is(ModItems.POLLEN_GLOVES)) {
                if (random.nextFloat() <= 0.04F)
                    number *= 2;
            } else if (gloves.is(ModItems.GOLDEN_HONEY_GLOVES)) {
                if (random.nextFloat() <= 0.08F)
                    number *= 2;
            } else if (gloves.is(ModItems.PLATINUM_HONEY_GLOVES)) {
                if (random.nextFloat() <= 0.15F)
                    number *= 2;
            } else if (gloves.is(ModItems.PRISMATIC_WAX_GLOVES)) {
                if (random.nextFloat() <= 0.35F)
                    number *= 2;
            }

            if (doubleAttribute)
                number *= 2;
            if (doubleWestAttribute)
                number *= 2;
            if (doubleMadScientist)
                number *= 2;
            if (doubleUltimateAttribute)
                number *= 2;

            if (player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && random.nextFloat() <= 0.15F)
                number *= 2;
            if (player.hasEffect(ModMobEffects.OPTIMISATION))
                number *= 1.5F;
            if (!player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && player.hasEffect(ModMobEffects.EVIL_MIX) && random.nextFloat() <= 0.07F)
                number *= 2;
            if (player.hasEffect(ModMobEffects.CRIT_CHANCE)) {
                if (random.nextFloat() <= (player.getEffect(ModMobEffects.CRIT_CHANCE).getAmplifier() + 1) * 0.05) {
                    if (level instanceof ServerLevel serverLevel)
                        serverLevel.sendParticles(ModParticles.EXCLAMATION, true, true, blockPos.getX() + 0.5F, blockPos.getY() + 1.5F, blockPos.getZ() + 0.5F, 1, 0.0, 0.0, 0.0, 0.0);
                    number *= 2F;
                    instantConvert = true;
                }
            }

            if (pollenType == PollenType.YELLOW)
                number *= 2.0F;
            if (pollenType == PollenType.BLUE)
                number *= 1.5F;
            if (pollenType == PollenType.RED)
                number *= 2.0F;

            BlockState atomicState = level.getBlockState(blockPos.above(2));
            if (atomicState.is(ModBlocks.ATOMIC_LAYER)) {
                if (pollenType == PollenType.WHITE)
                    number *= 2;
                else number *= 3;
            }

            if (player.hasEffect(ModMobEffects.HONEY_DAY))
                number *= 1.5F;

            if ((mainhand.is(ModItems.REDSTONE_DOOHICKEY) || mainhand.is(ModItems.REDSTONE_THINGAMAJIG)) && layerState.is(ModBlocks.REDSTONE_LAYER)) {
                RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
                number *= (switch (type) {
                    case REDSTONE -> 1.3F;
                    case ELECTRIC -> 1.6F;
                    case CRYSTAL_REDSTONE -> 1.9F;
                    case CRYSTALLIZED_ELECTRIC -> 2.2F;
                } + (mainhand.is(ModItems.REDSTONE_THINGAMAJIG) ? 1 : 0));
            }

            if (player.hasEffect(ModMobEffects.BOMB_STACK))
                number *= 1.0F + 0.03F * player.getEffect(ModMobEffects.BOMB_STACK).getAmplifier();


            //INSTA CONVERT CHANCES
            if (belt.is(ModItems.POLLEN_BELT))
                convert -= 0.05F;
            else if (belt.is(ModItems.GOLDEN_HONEY_BELT))
                convert -= 0.1F;
            else if (belt.is(ModItems.PLATINUM_HONEY_BELT))
                convert -= 0.15F;
            else if (belt.is(ModItems.PRISMATIC_WAX_BELT))
                convert -= 0.2F;
            else if (belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT))
                convert -= 0.3F;
            else if (belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT))
                convert -= 0.05F;
            else if (belt.is(ModItems.VOLTAIC_ELECTRIBELT))
                convert -= 0.25F;
            if (pollenType == PollenType.PINK)
                convert -= 0.5F;
            if (mainhand.is(ModItems.HONEY_SCEPTRE))
                convert -= 0.1F;
            else if (mainhand.is(ModItems.PLATINUM_SCEPTRE))
                convert -= 0.2F;
            else if (mainhand.is(ModItems.REDSTONE_DOOHICKEY)) {
                convert -= 0.15F;
            } else if (mainhand.is(ModItems.REDSTONE_THINGAMAJIG)) {
                convert -= 0.25F;
            } else if (mainhand.is(ModItems.EXPLOSCYTHE)) {
                convert -= 0.15F;
            } else if (mainhand.is(ModItems.EXPLOSCYTHE_EX)) {
                convert -= 0.25F;
            }
            if (mainhand.is(ModItemTags.AUTO_COMPACTING)) autoCompact = true;
            if (player.hasEffect(ModMobEffects.LESSER_INSTANT_CONVERSION))
                convert -= 0.1F * (player.getEffect(ModMobEffects.LESSER_INSTANT_CONVERSION).getAmplifier() + 1);
            if (player.hasEffect(ModMobEffects.FIZZY_DRINK))
                convert -= 0.25F;

            int photosynthesisLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.PHOTOSYNTHESIS), player);
            convert -= 0.02F * photosynthesisLevel;

            if (convert <= 0.0F || player.hasEffect(ModMobEffects.INSTANT_CONVERSION))
                instantConvert = true;

            if (player.hasEffect(ModMobEffects.OPTIMISATION) || pollenType == PollenType.RED)
                instantConvert = false;


            //THE BING
            int intNumber = Mth.floor(number);
            float chance = number - intNumber;
            if (random.nextFloat() < chance) intNumber++;
            if (instantConvert) {
                ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + intNumber);
            } else {
                Item item = ModItems.POLLEN;
                if (autoCompact) {
                    Item compressedItem = ModItems.COMPRESSED_POLLEN;
                    int hintNumber = Mth.floorDiv(intNumber, 16);
                    if (hintNumber > 0) {
                        spliterate(level, blockPos, player, compressedItem, hintNumber);
                        popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber % 16), player);
                    } else popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber), player);
                } else {
                    int sixtyFours = Mth.floorDiv(intNumber, 64);
                    for (int i = 0; i < sixtyFours; i++)
                        popPlayerboundResource(level, blockPos, new ItemStack(item, 64), player);
                    popPlayerboundResource(level, blockPos, new ItemStack(item, intNumber % 64), player);
                }
            }
            for (Sprout sprout : level.getEntitiesOfClass(Sprout.class, new AABB(blockPos).inflate(8)))
                sprout.setHealth(sprout.getHealth() - intNumber);

            level.scheduleTick(blockPos, blockState.getBlock(), getDelay(blockState, blockPos, level));

            blockState = blockState.setValue(heightProperty, Math.max(height - 1, heightProperty.min));
            if (pollenType == PollenType.BLUE)
                blockState = dropAndSetHeight(level, blockPos, blockState, player);
        }

        //THE FRUITS
        for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
            if (!equipmentSlot.isArmor()) continue;
            ItemStack itemStack = player.getItemBySlot(equipmentSlot);
            if (itemStack.is(ModItems.POLLEN_HELMET))
                fruitChance += 0.02F;
            else if (itemStack.is(ModItems.GOLDEN_HONEY_HELMET))
                fruitChance += 0.03F;
            else if (itemStack.is(ModItems.PLATINUM_HONEY_HELMET))
                fruitChance += 0.04F;
            else if (itemStack.is(ModItems.PRISMATIC_WAX_HELMET))
                fruitChance += 0.07F;
        }

        int gathererLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.GATHERER), player);
        if (gathererLevel > 0)
            fruitChance += 0.002f * gathererLevel;

        if (player.hasEffect(ModMobEffects.DASTARDLY_DAIQUIRI))
            fruitChance *= 1.5F;

        Set<String> tags = player.getTags();
        String selectedTag = null;


        for (int i = 1; i <= 18; i++) {
            String tag = String.valueOf(i);
            if (tags.contains(tag)) {
                selectedTag = tag;
                break;
            }
        }

        if (!irishFamine) {
            //normal fruits
            if (random.nextFloat() < fruitChance) {
                ItemStack fruit = ItemStack.EMPTY;

                if (selectedTag != null) {
                    switch (selectedTag) {
                        case "1" -> fruit = new ItemStack(ModItems.OAK_APPLE, 1);
                        case "2" -> fruit = new ItemStack(ModItems.APRICOT, 1);
                        case "3" -> fruit = new ItemStack(ModItems.ELDERBERRIES, 1);
                        case "4" -> fruit = new ItemStack(ModItems.GRAPES, 1);
                        case "5" -> fruit = new ItemStack(ModItems.OLIVE, 1);
                        case "6" -> fruit = new ItemStack(ModItems.FIG, 1);
                        case "7" -> fruit = new ItemStack(ModItems.BANANA, 1);
                        case "8" -> fruit = new ItemStack(ModItems.CHERRIES, 1);
                        case "9" -> fruit = new ItemStack(ModItems.AVOCADO, 1);
                        case "10" -> fruit = new ItemStack(ModItems.RAISINS, 1);
                        case "11" -> fruit = new ItemStack(ModItems.SQUASH, 1);
                        case "12" -> fruit = new ItemStack(ModItems.GUAVA, 1);
                        case "13" -> fruit = new ItemStack(ModItems.MULTI_HYPHAE, 1);
                        case "14" -> fruit = new ItemStack(ModItems.PEAR, 1);
                        case "15" -> fruit = new ItemStack(ModItems.PLUM, 1);
                        case "16" -> fruit = new ItemStack(ModItems.BEANS, 1);
                        case "17" -> fruit = new ItemStack(ModItems.PICKLE, 1);
                        case "18" -> fruit = new ItemStack(ModItems.AUBERGINE, 1);
                    }
                    popPlayerboundResource(level, blockPos, fruit, player);
                }
            }
        }

        if (!rareIrishFamine) {
            //rare fruits
            int playerBeeCount = 0;
            for (ItemStack item : ((ModPlayer) player).beecraft$getBees().items) {
                BeeType type = BeeType.BY_ICON.get(item.getItem());
                if (type != null && !type.ignoreCount) playerBeeCount++;
            }

            if (playerBeeCount >= 9 && random.nextFloat() < fruitChance / 100) {
                ItemStack rareFruit = ItemStack.EMPTY;

                if (selectedTag != null) {
                    switch (selectedTag) {
                        case "1", "2", "3" -> rareFruit = new ItemStack(ModItems.POMEGRANATE, 1);
                        case "4", "5", "6" -> rareFruit = new ItemStack(ModItems.PAPAYA, 1);
                        case "7", "8", "9" -> rareFruit = new ItemStack(ModItems.DRAGONFRUIT, 1);
                        case "10", "11", "12" -> rareFruit = new ItemStack(ModItems.STARFRUIT, 1);
                        case "13", "14", "15" -> rareFruit = new ItemStack(ModItems.RAMBUTAN, 1);
                        case "17", "18" -> rareFruit = new ItemStack(ModItems.DURIAN, 1);
                    }
                    popPlayerboundResource(level, blockPos, rareFruit, player);
                }
            }
        }

        if (random.nextFloat() < (fruitChance / 2))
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
        int height = Math.min(blockState.getValue(heightProperty) + 1, heightProperty.max);
        serverLevel.setBlock(blockPos, blockState.setValue(heightProperty, height), Block.UPDATE_ALL);
        if (height < heightProperty.max)
            serverLevel.scheduleTick(blockPos, this, getDelay(blockState, blockPos, serverLevel));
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
        int ticks = switch (blockState.getValue(TYPE)) {
            case GREEN -> 40;
            case RED -> 160;
            default -> 80;
        };
        BlockState redstoneState = level.getBlockState(blockPos.above(3));
        if (level.isRaining())
            ticks /= 2;
        if (redstoneState.is(ModBlocks.REDSTONE_LAYER)) {
            ticks /= 2;
            BlockPos above = blockPos.above();
            RedstoneType type = redstoneState.getValue(RedstoneLayerBlock.TYPE);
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

    public static ItemStack itemStack(ItemStack itemStack, PollenType type) {
        if (type == PollenType.WHITE) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type));
        return itemStack;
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
