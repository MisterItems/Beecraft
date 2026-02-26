package net.beecraft.block.custom;

import net.beecraft.attribute.ModAttributes;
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
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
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
        if (level.isClientSide()) return super.playerWillDestroy(level, blockPos, blockState, player);

        super.playerWillDestroy(level, blockPos, blockState, player);
        return dropAndSetHeight(level, blockPos, blockState, player, BreakSource.TOOL);
    }

    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        return dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
    }

    public static BlockState dropAndSetHeight(Level level, BlockPos blockPos, BlockState blockState, Player player, BreakSource source) {
        PollenType pollenType = blockState.getValue(TYPE);
        PollenBlock pollenBlock = (PollenBlock) blockState.getBlock();
        IntegerProperty heightProperty = pollenBlock.heightProperty;
        AttributeMap attributes = player.getAttributes();
        RandomSource random = level.getRandom();
        int height = blockState.getValue(heightProperty);

        float instConvertChance = 0F;
        boolean autoCompact = false;
        ItemStack mainhand = player.getMainHandItem();
        ItemStack offhand = player.getOffhandItem();
        ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
        ItemStack gloves = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.GLOVES);

        boolean instantConvert = false;
        boolean doubleAttribute = false;
        boolean talisman = false;

        // (this is done first now cus of an enchant)
        // INSTA CONVERT CHANCES
        if (mainhand.is(ModItemTags.AUTO_COMPACTING)) autoCompact = true;

        instConvertChance = (float) getAndRoundAttribute(attributes, random, ModAttributes.INSTANT_CONVERT_CHANCE);

        if (pollenType == PollenType.PINK) instConvertChance += 0.5F;

        if (player.hasEffect(ModMobEffects.LESSER_INSTANT_CONVERSION)) instConvertChance += 0.1F * (player.getEffect(ModMobEffects.LESSER_INSTANT_CONVERSION).getAmplifier() + 1);
        if (player.hasEffect(ModMobEffects.FIZZY_DRINK)) instConvertChance += 0.25F;

        int photosynthesisLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.PHOTOSYNTHESIS), player);
        instConvertChance += 0.02F * photosynthesisLevel;
        int toolightLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TOOLIGHT), player);
        if (source == BreakSource.TOOL) instConvertChance += 0.10F * toolightLevel;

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

        pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.POLLEN);
        switch (pollenType) {
            case WHITE -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.WHITE_POLLEN);
            case YELLOW -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.YELLOW_POLLEN);
            case GREEN -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.GREEN_POLLEN);
            case PINK -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.PINK_POLLEN);
            case PURPLE -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.PURPLE_POLLEN);
            case BLUE -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.BLUE_POLLEN);
            case RED -> pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.RED_POLLEN);
        }


        if (player instanceof ServerPlayer) {
            for (ItemStack item : player.getInventory().getNonEquipmentItems()) {
                if (height > heightProperty.min) { //THEN WHY WOULD THIS ENTIRE FOR LOOP RUN? JUST PUT THIS AT THE BEGINNING OR MOVE IT OR SOMETHING
                    //TALISMAN ATTRIBUTES
                    if (!talisman && item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> starBonuses = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;

                        for (BonusType type : starBonuses) {
                            float chance = type.chances[tier];
                            int amount = MathUtils.collapseChance(chance, random);

                            switch (type) {
                                case OVERALL -> {
                                    pollenNumber += amount;
                                }
                                case WHITE -> {
                                    if (pollenType == PollenType.WHITE) pollenNumber += amount;
                                }
                                case YELLOW -> {
                                    if (pollenType == PollenType.YELLOW) pollenNumber += amount;
                                }
                                case GREEN -> {
                                    if (pollenType == PollenType.GREEN) pollenNumber += amount;
                                }
                                case PINK -> {
                                    if (pollenType == PollenType.PINK) pollenNumber += amount;
                                }
                                case PURPLE -> {
                                    if (pollenType == PollenType.PURPLE) pollenNumber += amount;
                                }
                                case INSTANT_CONVERT -> {
                                    if (amount > 0) instantConvert = true;
                                }
                                case DOUBLE_POLLEN -> {
                                    if (amount > 0) doubleAttribute = true;
                                }
                            }
                        }
                        talisman = true;
                    }
                }
            }
        }


        if (height > heightProperty.min) {

            // ADDITIVE OTHER/S
            if (player.hasEffect(ModMobEffects.WHITE_POWDER) && pollenType == PollenType.WHITE) pollenNumber++;
            if (player.hasEffect(ModMobEffects.YELLOW_POWDER) && pollenType == PollenType.YELLOW) pollenNumber++;
            if (player.hasEffect(ModMobEffects.GREEN_POWDER) && pollenType == PollenType.GREEN) pollenNumber++;
            if (player.hasEffect(ModMobEffects.PINK_POWDER) && pollenType == PollenType.PINK) pollenNumber++;
            if (player.hasEffect(ModMobEffects.PURPLE_POWDER) && pollenType == PollenType.PURPLE) pollenNumber++;
            if (player.hasEffect(ModMobEffects.BLUE_POWDER) && pollenType == PollenType.BLUE) pollenNumber++;
            if (player.hasEffect(ModMobEffects.RAINBOW_SMOOTHIE)) pollenNumber += 1.5F;
            if (player.hasEffect(ModMobEffects.ZENITH_MIX)) pollenNumber += 5;

            if (player.hasEffect(ModMobEffects.POLLEN_BOOST)) pollenNumber += (float) ((player.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier() + 1) * 0.15);
            if (player.hasEffect(ModMobEffects.POLLEN_BOOST_PLUS)) pollenNumber += (float) ((player.getEffect(ModMobEffects.POLLEN_BOOST_PLUS).getAmplifier() + 1) * 0.15);
            if (player.hasEffect(ModMobEffects.POLLEN_HOUR)) pollenNumber += 2;

            if (source == BreakSource.REPEATER) pollenNumber += (float) getAndRoundAttribute(attributes, random, ModAttributes.REPEATER_ABILITY_BONUS);

            int wellRoundedLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.WELL_ROUNDED), player);
            pollenNumber += 0.10F * wellRoundedLevel;
            int toolonLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TOOLON), player);
            if (source == BreakSource.TOOL) pollenNumber += 0.25F * toolonLevel;
            int wellTakenLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.WELL_TAKEN), player);
            if (source == BreakSource.TOKEN) pollenNumber += 0.15F * wellTakenLevel;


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
                if (player.hasEffect(ModMobEffects.OVERCLOCKED)) redstoneMult += 3.0F;
                redstoneMult *= (float) getAndRoundAttribute(attributes, random, ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS);

                pollenNumber += redstoneMult;
            }


            // MULTIPLICATIVE OTHER/S

            float pollenMult = 1 + (float) getAndRoundAttribute(attributes, random, ModAttributes.DOUBLE_POLLEN_CHANCE);

            if (source == BreakSource.BOMB) pollenNumber *= (float) getAndRoundAttribute(attributes, random, ModAttributes.BOMB_ABILITY_BONUS);

            if (player.hasEffect(ModMobEffects.ZENITH_MIX)) pollenNumber *= 1.5F;
            if (player.hasEffect(ModMobEffects.HONEY_DAY)) pollenMult += 0.5F;
            if (player.hasEffect(ModMobEffects.SUPER_EVIL_MIX)) pollenMult += 0.15F;
            if (!player.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && player.hasEffect(ModMobEffects.EVIL_MIX)) pollenMult += 0.07F;
            if (player.hasEffect(ModMobEffects.OPTIMISATION)) pollenMult += 0.5F;
            if (player.hasEffect(ModMobEffects.BOMB_STACK)) pollenMult += 0.03F * player.getEffect(ModMobEffects.BOMB_STACK).getAmplifier();

            if (pollenType == PollenType.YELLOW) pollenMult++;
            if (pollenType == PollenType.BLUE) pollenMult += 0.5F;
            if (pollenType == PollenType.RED) pollenMult++;

            int heavenlyLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.HEAVENLY), player);
            if (instantConvert) pollenMult += 0.05F * heavenlyLevel;

            if (doubleAttribute) pollenMult++; // delete after star talisman attribution

            if (player.hasEffect(ModMobEffects.CRIT_CHANCE)) {
                if (random.nextFloat() <= (player.getEffect(ModMobEffects.CRIT_CHANCE).getAmplifier() + 1) * 0.05) {
                    if (level instanceof ServerLevel serverLevel)
                        serverLevel.sendParticles(ModParticles.EXCLAMATION, true, true, blockPos.getX() + 0.5F, blockPos.getY() + 1.5F, blockPos.getZ() + 0.5F, 1, 0.0, 0.0, 0.0, 0.0);
                    pollenMult++;
                    instantConvert = true;
                }
            }

            BlockState atomicState = level.getBlockState(blockPos.above(2));
            if (atomicState.is(ModBlocks.ATOMIC_LAYER)) {
                if (pollenType == PollenType.WHITE) pollenMult++;
                else pollenMult += 2F;
            }

            //TODO: BUFF THIS LATER
            if ((mainhand.is(ModItems.REDSTONE_DOOHICKEY) || mainhand.is(ModItems.REDSTONE_THINGAMAJIG)) && layerState.is(ModBlocks.REDSTONE_LAYER)) {
                RedstoneType type = layerState.getValue(RedstoneLayerBlock.TYPE);
                pollenMult += (switch (type) {
                    case REDSTONE -> 0.3F;
                    case ELECTRIC -> 0.6F;
                    case CRYSTAL_REDSTONE -> 0.9F;
                    case CRYSTALLIZED_ELECTRIC -> 1.2F;
                } + (mainhand.is(ModItems.REDSTONE_THINGAMAJIG) ? 1 : 0));
            }

            pollenNumber *= pollenMult;


            // ABILITY
            if (mainhand.is(ModItems.OOZED_OUT_COAGO_BALLER)) player.addEffect(new MobEffectInstance(ModMobEffects.OOZED, 300, 1, false, false, true));
            if (mainhand.is(ModItems.EXPLOSCYTHE)) player.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 1, false, false, true));
            if (mainhand.is(ModItems.EXPLOSCYTHE_EX)) player.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 1, false, false, true));


            for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
                if (!equipmentSlot.isArmor()) continue;
                ItemStack itemStack = player.getItemBySlot(equipmentSlot);

                if (itemStack.is(ModItems.POLLEN_CHESTPLATE) || itemStack.is(ModItems.GOLDEN_HONEY_CHESTPLATE) || itemStack.is(ModItems.PLATINUM_HONEY_CHESTPLATE) || itemStack.is(ModItems.PRISMATIC_WAX_CHESTPLATE))
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 72000, 0, false, false, true));

                if (itemStack.is(ModItems.GOLDEN_HONEY_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 0, false, false, true));
                else if (itemStack.is(ModItems.PLATINUM_HONEY_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 1, false, false, true));
                else if (itemStack.is(ModItems.PRISMATIC_WAX_BOOTS))
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 72000, 2, false, false, true));
            }


            //THE BING
            int intNumber = Mth.floor(pollenNumber);
            float chance = pollenNumber - intNumber;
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
        float fruitChance = 0.02F;
        float rareFruitChance = 0.0002F;
        float addFruitChance = (float) getAndRoundAttribute(attributes, random, ModAttributes.FRUIT_CHANCE);
        float addRareFruitChance = (float) getAndRoundAttribute(attributes, random, ModAttributes.RARE_FRUIT_CHANCE);


        int gathererLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.GATHERER), player);
        addFruitChance += 0.1F * gathererLevel;
        int fruitosLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.FRUITOS), player);
        if (source == BreakSource.TOKEN) addFruitChance += 0.25F * fruitosLevel;
        int lowHangingLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.LOW_HANGING), player);
        addFruitChance += (0.25F - (0.05F * (pollenBlock.flowerCount - 1))) * lowHangingLevel;
        int coagexchangeLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.COAGEXCHANGE), player);
        addFruitChance -= 0.1F * coagexchangeLevel;

        fruitChance += 0.02F * addFruitChance;
        rareFruitChance += 0.0002F * addRareFruitChance;

        if (player.hasEffect(ModMobEffects.DASTARDLY_DAIQUIRI)) fruitChance *= 1.5F;


        // tags
        Set<String> tags = player.getTags();
        String selectedTag = null;
        for (int i = 1; i <= 20; i++) {
            String tag = String.valueOf(i);
            if (tags.contains(tag)) {
                selectedTag = tag;
                break;
            }
        }

        // normal fruits
        if (MathUtils.collapseChance(fruitChance, random) > 0) {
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
                    case "19" -> fruit = new ItemStack(ModItems.CAYENNE_PEPPER, 1);
                    case "20" -> fruit = new ItemStack(ModItems.HABANERO_PEPPER, 1);
                }
                popPlayerboundResource(level, blockPos, fruit, player);

                int fruitsplosionLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.FRUITSPLOSION), player);
                if (source == BreakSource.TOOL && fruitsplosionLevel > 0) {
                    switch (fruitsplosionLevel) {
                        case 1 -> blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                        case 2 -> blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                        case 3 -> blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                        case 4 -> blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
                        case 5 -> blockState = PollenBlock.dropAndSetHeight(level, blockPos, blockState, player, BreakSource.DEFAULT);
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

        if (playerBeeCount >= 9 && MathUtils.collapseChance(rareFruitChance, random) > 0) {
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

        float slimeWadChance = fruitChance / 2.0F * (1.1F * coagexchangeLevel);
        if (MathUtils.collapseChance(slimeWadChance, random) > 0)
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

    public static double getAndRoundAttribute(AttributeMap attributes, RandomSource random, Holder<Attribute> modAttribute) {
        double attribute = attributes.getValue(modAttribute);
        return MathUtils.collapseChanceUncapped((float) attribute, random);
    }
}
