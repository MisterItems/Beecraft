package net.beecraft.block.custom;

import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.*;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.BeeType;
import net.beecraft.entity.custom.Sprout;
import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.particle.ModParticles;
import net.beecraft.tag.ModItemTags;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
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
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;

public class PollenBlock extends Block {
    public final int flowerCount;
    public final IntegerProperty heightProperty;
    public static final EnumProperty<PollenType> TYPE = EnumProperty.create("type", PollenType.class);
    public static final EnumProperty<PollenModifier> MODIFIER = EnumProperty.create("modifier", PollenModifier.class);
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
        registerDefaultState(stateDefinition.any().setValue(heightProperty, maxHeight).setValue(TYPE, PollenType.WHITE).setValue(MODIFIER, PollenModifier.NONE));

        this.flowerCount = flowerCount;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        if (heightProperty != null) builder.add(heightProperty, TYPE);
        builder.add(MODIFIER);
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
        if (level.isClientSide()) return super.playerWillDestroy(level, blockPos, blockState, player);

        super.playerWillDestroy(level, blockPos, blockState, player);
        return dropAndSetHeight(level, blockPos, blockState, player, BreakSource.TOOL);
    }

    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        return dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
    }

    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player, BreakSource source) {
        RandomSource random = level.getRandom();
        PollenModifier modifier = blockState.getValue(MODIFIER);
        if (modifier == PollenModifier.ENCASED && random.nextFloat() < 0.5F) return blockState;

        PollenType pollenType = blockState.getValue(TYPE);
        PollenBlock pollenBlock = (PollenBlock) blockState.getBlock();
        IntegerProperty heightProperty = pollenBlock.heightProperty;
        AttributeMap attributes = player.getAttributes();
        int height = blockState.getValue(heightProperty);

        float addFruitChance = (float) attributes.getValue(ModAttributes.FRUIT_CHANCE);
        float addRareFruitChance = (float) attributes.getValue(ModAttributes.RARE_FRUIT_CHANCE);

        float instConvertChance = 0.0F;
        boolean autoCompact = false;
        ItemStack mainHand = player.getMainHandItem();

        boolean instantConvert = false;

        // (this is done first now cus of an enchant)
        // INSTA CONVERT CHANCES
        if (mainHand.is(ModItemTags.AUTO_COMPACTING)) autoCompact = true;

        instConvertChance += (float) attributes.getValue(ModAttributes.INSTANT_CONVERT_CHANCE);

        if (pollenType == PollenType.PINK) instConvertChance += 0.5F;

        int photosynthesisLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.PHOTOSYNTHESIS), player);
        instConvertChance += 0.05F * photosynthesisLevel;
        int toolightLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TOOLIGHT), player);
        if (source == BreakSource.TOOL) instConvertChance += 0.20F * toolightLevel;

        if (MathUtils.collapseChance(instConvertChance, random) > 0 || player.hasEffect(ModMobEffects.INSTANT_CONVERSION)) instantConvert = true;
        if (player.hasEffect(ModMobEffects.OPTIMISATION) || pollenType == PollenType.RED) instantConvert = false;

        // POLLEN
        float pollenNumber = switch (pollenBlock.flowerCount) {
            case 2 -> 3;
            case 3 -> 4;
            case 4 -> 5;
            case 5 -> 7;
            default -> 2;
        };

        pollenNumber += (float) attributes.getValue(ModAttributes.POLLEN);
        switch (pollenType) {
            case WHITE -> pollenNumber += (float) attributes.getValue(ModAttributes.WHITE_POLLEN);
            case YELLOW -> pollenNumber += (float) attributes.getValue(ModAttributes.YELLOW_POLLEN);
            case GREEN -> pollenNumber += (float) attributes.getValue(ModAttributes.GREEN_POLLEN);
            case PINK -> pollenNumber += (float) attributes.getValue(ModAttributes.PINK_POLLEN);
            case PURPLE -> pollenNumber += (float) attributes.getValue(ModAttributes.PURPLE_POLLEN);
            case BLUE -> pollenNumber += (float) attributes.getValue(ModAttributes.BLUE_POLLEN);
            case RED -> pollenNumber += (float) attributes.getValue(ModAttributes.RED_POLLEN);
            case ORANGE -> pollenNumber += (float) attributes.getValue(ModAttributes.ORANGE_POLLEN);
        }

        BlockState layerState = level.getBlockState(blockPos.above(3));

        if (height > heightProperty.min) {

            // ADDITIVE OTHER/S

            if (source == BreakSource.REPEATER || source == BreakSource.ION_SPARK)
                pollenNumber += (float) attributes.getValue(ModAttributes.REPEATER_ABILITY_BONUS);

            int wellRoundedLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.WELL_ROUNDED), player);
            pollenNumber += 0.10F * wellRoundedLevel;

            int toolonLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TOOLON), player);
            int quantLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.QUANTAMETHES), player);
            int prayLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.FALSE), player);
            if (source == BreakSource.TOOL) {
                pollenNumber += 1.25F * toolonLevel;

                if (player instanceof ServerPlayer serverPlayer) {
                    if (MathUtils.collapseChance(0.0005F * quantLevel, random) > 0) {
                        player.addEffect(new MobEffectInstance(ModMobEffects.QUANTAMETHASIZING, 100, 0, false, false, true));
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.COPPER_GOLEM_DEATH), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }

                    if (prayLevel > 0.0001) {
                        if (MathUtils.collapseChance(0.5F, random) > 0) {
                            doAPrayer(level, player, serverPlayer, prayLevel);
                        }
                    }
                }
            }

            int wellTakenLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.WELL_TAKEN), player);
            if (source == BreakSource.TOKEN) pollenNumber += 0.15F * wellTakenLevel;
            int clemtaneLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.CLEMTANE), player);
            if (pollenType != PollenType.WHITE) pollenNumber += 1.15F * clemtaneLevel;

            if (layerState.is(ModBlocks.REDSTONE_LAYER)) {
                RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
                boolean crystallized = layerState.getValue(RedstoneLayerBlock.CRYSTALLIZED);
                float redstoneMult = switch (type) {
                    case REDSTONE -> 1.5F;
                    case ELECTRIC -> 3.0F;
                };
                if (crystallized) redstoneMult += 3.0F;
                if (player.hasEffect(ModMobEffects.OVERCLOCKED)) redstoneMult += 3.0F;
                redstoneMult *= (float) attributes.getValue(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS);
                if (source == BreakSource.ION_SPARK) redstoneMult = 10.0F;
                pollenNumber += redstoneMult;
            }

            // MULTIPLICATIVE OTHER/S

            if (source == BreakSource.BOMB) pollenNumber *= 1 + (float) attributes.getValue(ModAttributes.BOMB_ABILITY_BONUS);
            if (pollenType == PollenType.YELLOW) pollenNumber *= 2.0F;
            else if (pollenType == PollenType.RED) pollenNumber *= 1.5F;
            else if (pollenType == PollenType.BLUE) pollenNumber *= 1.5F;

            int heavenlyLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.HEAVENLY), player);
            if (instantConvert) pollenNumber *= 1.0F + (0.05F * heavenlyLevel);
            int limitLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.LIMITATIONS), player);
            if (limitLevel > 0) pollenNumber *= 1.0F + (0.04F * limitLevel);

            if (player.hasEffect(ModMobEffects.CRIT_CHANCE)) {
                if (random.nextFloat() <= (player.getEffect(ModMobEffects.CRIT_CHANCE).getAmplifier() + 1) * 0.05) {
                    if (level instanceof ServerLevel serverLevel)
                        serverLevel.sendParticles(ModParticles.EXCLAMATION, true, true, blockPos.getX() + 0.5F, blockPos.getY() + 1.5F, blockPos.getZ() + 0.5F, 1, 0.0, 0.0, 0.0, 0.0);
                    pollenNumber *= 2;
                    instantConvert = true;
                }
            }

            BlockState atomicState = level.getBlockState(blockPos.above(2));
            if (atomicState.is(ModBlocks.ATOMIC_LAYER)) {
                if (pollenType == PollenType.WHITE) pollenNumber *= 2F;
                else pollenNumber *= 3F;
            }

            if ((mainHand.is(ModItems.REDSTONE_DOOHICKEY) || mainHand.is(ModItems.REDSTONE_THINGAMAJIG)) && layerState.is(ModBlocks.REDSTONE_LAYER)) {
                RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
                boolean crystallized = layerState.getValue(RedstoneLayerBlock.CRYSTALLIZED);
                float redstoneToolMult = (switch (type) {
                    case REDSTONE -> 1.3F;
                    case ELECTRIC -> 1.6F;
                });
                if (crystallized) redstoneToolMult += 0.6F;
                pollenNumber *= redstoneToolMult;
                if (mainHand.is(ModItems.REDSTONE_THINGAMAJIG))
                    pollenNumber++;
            }

            if (getAndCollapseAttribute(attributes, random, ModAttributes.DOUBLE_POLLEN_CHANCE) > 0)
                pollenNumber *= 2;

            switch (modifier) {
                case ENCASED -> {
                    if (source == BreakSource.BOMB) pollenNumber *= 3.0F;
                }
                case CONCENTRATED -> {
                    if (source == BreakSource.REPEATER || source == BreakSource.ION_SPARK) pollenNumber *= 20.0F;
                }
            }

            // ABILITY
            if (mainHand.is(ModItems.OOZED_OUT_COAGO_BALLER)) player.addEffect(new MobEffectInstance(ModMobEffects.OOZED, 300, 1, false, false, true));
            if (mainHand.is(ModItems.EXPLOSCYTHE)) player.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 1, false, false, true));
            if (mainHand.is(ModItems.EXPLOSCYTHE_EX)) player.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 1, false, false, true));


            for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
                if (!equipmentSlot.isArmor()) continue;
                ItemStack itemStack = player.getItemBySlot(equipmentSlot);

                if (itemStack.is(ModItems.POLLEN_CHESTPLATE) || itemStack.is(ModItems.GOLDEN_HONEY_CHESTPLATE) || itemStack.is(ModItems.PLATINUM_HONEY_CHESTPLATE) || itemStack.is(ModItems.PRISMATIC_WAX_CHESTPLATE) || itemStack.is(ModItems.CELESTIAL_NECTARITE_CHESTPLATE))
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 72000, 0, false, false, true));

                if (itemStack.is(ModItems.GOLDEN_HONEY_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 0, false, false, true));
                else if (itemStack.is(ModItems.PLATINUM_HONEY_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 1, false, false, true));
                else if (itemStack.is(ModItems.PRISMATIC_WAX_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 2, false, false, true));
                else if (itemStack.is(ModItems.CELESTIAL_NECTARITE_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 3, false, false, true));
            }


            //THE BING
            int intNumber = MathUtils.collapseChance(pollenNumber, random);
            intNumber += ((ModPlayer) player).beecraft$getPollenRemainder();
            ((ModPlayer) player).beecraft$setPollenRemainder(0);
            if (instantConvert) {
                ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + intNumber);
            } else {
                Item pollenItem = ModItems.POLLEN;
                if (autoCompact) {
                    Item compressedItem = ModItems.COMPRESSED_POLLEN;
                    int compressedCount = Mth.floorDiv(intNumber, 16);
                    if (compressedCount > 0) {
                        if (compressedCount >= 16 && (mainHand.is(ModItems.EXPLOSCYTHE_EX) || mainHand.is(ModItems.REDSTONE_THINGAMAJIG) || mainHand.is(ModItems.OOZED_OUT_COAGO_BALLER) || mainHand.is(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER))) {
                            Item superCompressedItem = ModItems.SUPER_COMPRESSED_POLLEN;
                            int superCompressedCount = Mth.floorDiv(compressedCount, 16);
                            popPlayerboundResource(level, blockPos, new ItemStack(superCompressedItem, superCompressedCount), player);
                            int remainder = intNumber % 256;
                            ((ModPlayer) player).beecraft$setPollenRemainder(remainder);
                        } else {
                            popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, compressedCount), player);
                            int remainder = intNumber % 16;
                            ((ModPlayer) player).beecraft$setPollenRemainder(remainder);
                        }
                    } else popPlayerboundResource(level, blockPos, new ItemStack(pollenItem, intNumber), player);
                } else popPlayerboundResource(level, blockPos, new ItemStack(pollenItem, intNumber), player);
            }
            for (Sprout sprout : level.getEntitiesOfClass(Sprout.class, new AABB(blockPos).inflate(8))) {
                sprout.setHealth(sprout.getHealth() - intNumber);
                sprout.contributors.add(EntityReference.of(player));
            }

            level.scheduleTick(blockPos, blockState.getBlock(), getDelay(blockState, blockPos, level));

            if (modifier != PollenModifier.CONCENTRATED) {
                blockState = blockState.setValue(heightProperty, Math.max(height - 1, heightProperty.min));
                if (pollenType == PollenType.BLUE)
                    blockState = dropAndSetHeight(level, blockPos, blockState, player);
            }
        }

        int gathererLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.GATHERER), player);
        addFruitChance += 0.1F * gathererLevel;
        int fruitosLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.FRUITOS), player);
        if (source == BreakSource.TOKEN) addFruitChance += 0.25F * fruitosLevel;
        int lowHangingLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.LOW_HANGING), player);
        addFruitChance += (0.25F - (0.05F * (pollenBlock.flowerCount - 1))) * lowHangingLevel;
        int rarexLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.RAREX), player);
        addRareFruitChance += (0.05F * rarexLevel);

        if (layerState.is(ModBlocks.REDSTONE_LAYER)) {
            RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
            boolean crystallized = layerState.getValue(RedstoneLayerBlock.CRYSTALLIZED);
            float fruitMul = (switch (type) {
                case REDSTONE -> 1.15F;
                case ELECTRIC -> 1.3F;
            });
            if (crystallized) fruitMul += 0.3F;

            addFruitChance *= fruitMul;
            addRareFruitChance *= fruitMul;
        }

        float fruitChance = 0.02F;
        float rareFruitChance = 0.0005F;
        fruitChance += 0.02F * addFruitChance;
        rareFruitChance += 0.0005F * addRareFruitChance;

        if (modifier == PollenModifier.BLOSSOMING) {
            if (source == BreakSource.TOOL || source == BreakSource.TOOL_CAN_BREAK_YELLOW) {
                rareFruitChance = 5.0F;
                blockState = blockState.setValue(MODIFIER, PollenModifier.NONE);
            }
        }

        // tags
        Set<String> tags = player.getTags();
        String selectedTag = null;
        for (int i = 1; i <= 21; i++) {
            String tag = String.valueOf(i);
            if (tags.contains(tag)) {
                selectedTag = tag;
                break;
            }
        }

        // normal fruits
        int finalFruitCount = MathUtils.collapseChance(fruitChance, random);
        if (finalFruitCount > 0) {
            if (selectedTag != null) {
                Item item = fruitFromTag(selectedTag);
                if (item != null) {
                    ItemStack fruit = new ItemStack(item, finalFruitCount);
                    popPlayerboundResource(level, blockPos, fruit, player);

                    int fruitsplosionLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.FRUITSPLOSION), player);
                    if (source == BreakSource.TOOL && fruitsplosionLevel > 0) {
                        switch (fruitsplosionLevel) {
                            case 1 -> blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                            case 2 -> {
                                for (int i = 0; i < 2; i++) blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                            }
                            case 3 -> {
                                for (int i = 0; i < 3; i++) blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                            }
                            case 4 -> {
                                for (int i = 0; i < 4; i++) blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                            }
                            case 5 -> {
                                for (int i = 0; i < 5; i++) blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                            }
                        }
                    }
                }
            }
        }

        // rare fruits
        int playerBeeCount = 0;
        for (ItemStack item : ((ModPlayer) player).beecraft$getBees().items) {
            BeeType type = BeeType.BY_ICON.get(item.getItem());
            if (type != null && !type.ignoreCount) playerBeeCount++;
        }

        int finalRareFruitCount = MathUtils.collapseChance(rareFruitChance, random);
        if (playerBeeCount >= 9 && finalRareFruitCount > 0) {
            if (selectedTag != null) {
                Item item = rareFruitFromTag(selectedTag);
                if (item != null) {
                    ItemStack rareFruit = new ItemStack(item, finalRareFruitCount);
                    popPlayerboundResource(level, blockPos, rareFruit, player);
                }
            }
        }

        return blockState;
    }

    private static void doAPrayer(Level level, Player player, ServerPlayer serverPlayer, int prayerLevel) {
        record PowderEntry(Holder<MobEffect> effect, String name, String colorCode, int time, int weight, ClientboundSoundPacket sound) {
        }

        List<PowderEntry> possiblePrayers = List.of(
                new PowderEntry(ModMobEffects.WHITE_POWDER, "White Powder", "§f", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.YELLOW_POWDER, "Yellow Powder", "§e", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.GREEN_POWDER, "Green Powder", "§a", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.PINK_POWDER, "Pink Powder", "§d", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.PURPLE_POWDER, "Purple Powder", "§5", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.BLUE_POWDER, "Blue Powder", "§9", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.RED_POWDER, "Red Powder", "§c", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.ORANGE_POWDER, "Orange Powder", "§6", 600 * prayerLevel, 2, new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITH_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.RAINBOW_SMOOTHIE, "Rainbow Smoothie", "§b", 600 * prayerLevel, (prayerLevel < 2 ? 0 : (5 * (prayerLevel - 1))), new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.UNSTABLE_SLIME, "Unstable Slime", "§l§a", 600 * prayerLevel, (prayerLevel < 3 ? 0 : (4 * (prayerLevel - 2))), new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.ZENITH_MIX, "Zenith Mix", "§l§b", 600 * prayerLevel, (prayerLevel < 4 ? 0 : (2 * (prayerLevel - 3))), new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong())),
                new PowderEntry(ModMobEffects.HONEY_DAY, "HONEY DAY!!", "§l§6", 600 * prayerLevel, (prayerLevel < 5 ? 0 : 1), new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ALLAY_DEATH), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 0.5F, level.random.nextLong()))
        );
        int totalWeight = possiblePrayers.stream().mapToInt(PowderEntry::weight).sum();
        int roll = level.random.nextInt(totalWeight);

        PowderEntry chosen = null;
        int current = 0;

        for (PowderEntry entry : possiblePrayers) {
            current += entry.weight();
            if (roll < current) {
                chosen = entry;
                break;
            }
        }

        Holder<MobEffect> prayEffect = chosen.effect();

        player.addEffect(new MobEffectInstance(prayEffect, chosen.time, 0, false, false, true));

        player.displayClientMessage(
                Component.literal("§7Your prayer was answered by... " + chosen.colorCode() + chosen.name() + "!"),
                true
        );

        serverPlayer.connection.send(chosen.sound);
    }

    @Nullable
    public static Item rareFruitFromTag(String selectedTag) {
        return switch (selectedTag) {
            case "1", "2", "3" -> ModItems.POMEGRANATE;
            case "4", "5", "6" -> ModItems.PAPAYA;
            case "7", "8", "9" -> ModItems.DRAGONFRUIT;
            case "10", "11", "12", "13" -> ModItems.STARFRUIT;
            case "15", "16", "17", "18" -> ModItems.RAMBUTAN;
            case "14", "19", "20" -> ModItems.DURIAN;
            case "21" -> ModItems.PASSIONFRUIT;
            default -> null;
        };
    }

    @Nullable
    public static Item fruitFromTag(String selectedTag) {
        return switch (selectedTag) {
            case "1" -> ModItems.OAK_APPLE;
            case "2" -> ModItems.APRICOT;
            case "3" -> ModItems.ELDERBERRIES;
            case "4" -> ModItems.GRAPES;
            case "5" -> ModItems.OLIVE;
            case "6" -> ModItems.FIG;
            case "7" -> ModItems.BANANA;
            case "8" -> ModItems.CHERRIES;
            case "9" -> ModItems.AVOCADO;
            case "10" -> ModItems.RAISINS;
            case "11" -> ModItems.SQUASH;
            case "12" -> ModItems.GUAVA;
            case "13" -> ModItems.MULTI_HYPHAE;
            case "14" -> ModItems.PEAR;
            case "15" -> ModItems.PLUM;
            case "16" -> ModItems.BEANS;
            case "17" -> ModItems.PICKLE;
            case "18" -> ModItems.AUBERGINE;
            case "19" -> ModItems.CAYENNE_PEPPER;
            case "20" -> ModItems.HABANERO_PEPPER;
            case "21" -> ModItems.TANGERINE;
            default -> null;
        };
    }

    private static void spliterize(Level level, BlockPos blockPos, Player player, Item compressedItem, int hintNumber) {
        if (hintNumber >= 64) {
//            int hsixtyFours = Mth.floorDiv(hintNumber, 64);
//            for (int i = 0; i < hsixtyFours; i++)
//                popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, 64), player);
//            popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, hintNumber % 64), player);
            popPlayerboundResource(level, blockPos, new ItemStack(compressedItem, hintNumber), player);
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
    }

    public static int getDelay(BlockState blockState, BlockPos blockPos, Level level) {
        int ticks = switch (blockState.getValue(TYPE)) {
            case GREEN -> 40;
            case RED -> 160;
            default -> 80;
        };
        if (level.isRaining())
            ticks /= 2;
        BlockState redstoneState = level.getBlockState(blockPos.above(3));
        if (redstoneState.is(ModBlocks.REDSTONE_LAYER))
            ticks /= 2;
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

        if (state.getValue(MODIFIER) == PollenModifier.CONCENTRATED) {
            float x = pos.getX() + 0.5F;
            float z = pos.getZ() + 0.5F;
            float y = pos.getY() + 0.5F;

            level.addParticle(ModParticles.RING, x, y, z, 0.0, 0.0, 0.0);
        }
    }

    public static int getAndCollapseAttribute(AttributeMap attributes, RandomSource random, Holder<Attribute> modAttribute) {
        double attribute = attributes.getValue(modAttribute);
        return MathUtils.collapseChanceUncapped((float) attribute, random);
    }
}
