package net.beecraft.item.custom;

import com.google.common.collect.ImmutableList;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.*;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.block.custom.RedstoneLayerBlock;
import net.beecraft.block.custom.SeedlingBlock;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.sound.ModSounds;
import net.beecraft.util.InitializedItem;
import net.beecraft.util.MathUtils;
import net.beecraft.util.PatternUtils;
import net.beecraft.util.PollenModification;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AdventureModePredicate;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.Set;

public class CollectorItem extends DescriptionItem implements InitializedItem {
    public CollectorItem(Properties properties, float damage, float attackSpeed, float miningSpeed, List<String> description) {
        super(applyProperties(properties, damage, attackSpeed, miningSpeed), description);
    }

    private static Properties applyProperties(Properties properties, float damage, float attackSpeed, float miningSpeed) {
        HolderGetter<Block> holderGetter = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);

        DataComponentMap.Builder components = properties.components;
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        if (components.contains(DataComponents.ATTRIBUTE_MODIFIERS)) {
            ItemAttributeModifiers attributes = components.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
            for (ItemAttributeModifiers.Entry modifier : attributes.modifiers())
                builder.add(modifier.attribute(), modifier.modifier(), modifier.slot(), modifier.display());
        }

        AdventureModePredicate predicate = components.getOrDefault(DataComponents.CAN_BREAK, new AdventureModePredicate(List.of()));
        List<BlockPredicate> predicates = predicate.predicates;
        predicate = new AdventureModePredicate(ImmutableList.<BlockPredicate>builder().addAll(predicates).add(BlockPredicate.Builder.block().of(holderGetter,
                ModBlocks.POLLEN_SINGLE,
                ModBlocks.POLLEN_DOUBLE,
                ModBlocks.POLLEN_TRIPLE,
                ModBlocks.POLLEN_QUADRUPLE,
                ModBlocks.POLLEN_QUINTUPLE,
                ModBlocks.SLIME_LAYER,
                ModBlocks.SEEDLING,
                ModBlocks.MOLEHILL,
                ModBlocks.DENSE_SLIME
        ).build()).build());

        return properties
                .component(DataComponents.CAN_BREAK, predicate)
                .component(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT
                        .withHidden(DataComponents.CAN_BREAK, true)
                )
                .component(
                        DataComponents.TOOL,
                        new Tool(
                                List.of(Tool.Rule.deniesDrops(holderGetter.getOrThrow(ToolMaterial.WOOD.incorrectBlocksForDrops())), Tool.Rule.minesAndDrops(holderGetter.getOrThrow(BlockTags.MINEABLE_WITH_HOE), miningSpeed)),
                                1.0F,
                                1,
                                true
                        )
                ).attributes(builder
                        .add(
                                Attributes.ATTACK_DAMAGE,
                                new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damage, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND
                        )
                        .add(
                                Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND
                        )
                        .build()).stacksTo(1);
    }

    @Override
    public InteractionResult use(Level l, Player p, InteractionHand interactionHand) {
        if (l instanceof ServerLevel level) {
            ServerPlayer player = (ServerPlayer) p;
            ItemStack itemStack = player.getItemInHand(interactionHand);
            if (itemStack.is(ModItems.PLATINUM_SCEPTRE)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 500);
                    player.addEffect(new MobEffectInstance(ModMobEffects.INSTANT_CONVERSION, 100, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 700);
                    player.addEffect(new MobEffectInstance(ModMobEffects.OPTIMISATION, 200, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 700);
                    player.addEffect(new MobEffectInstance(ModMobEffects.OPTIMISATION, 200, 1, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.REDSTONE_DOOHICKEY)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1200);
                    player.addEffect(new MobEffectInstance(ModMobEffects.OVERCLOCKED, 300, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.REDSTONE_DOOHICKEY_USE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(customSound);
                    }
                }
            }
            if (itemStack.is(ModItems.REDSTONE_THINGAMAJIG)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 600);
                    player.addEffect(new MobEffectInstance(ModMobEffects.OVERCLOCKED, 300, 0, false, false, true));

                    BlockPos pos = p.blockPosition().above(3);

                    for (BlockPos cursor : BlockPos.betweenClosed(pos.offset(-3, 0, -3), pos.offset(3, 0, 3))) {
                        BlockState state = level.getBlockState(cursor);
                        if (state.is(ModBlocks.REDSTONE_LAYER)) level.setBlock(cursor, state.setValue(RedstoneLayerBlock.CRYSTALLIZED, true), 2);
                    }

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.REDSTONE_DOOHICKEY_USE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(customSound);
                    }
                }
            }
            if (itemStack.is(ModItems.EXPLOSCYTHE)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1600);
                    player.addEffect(new MobEffectInstance(ModMobEffects.EXPLOSIVE, 80, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.EXPLOSCYTHE_USE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(customSound);
                    }
                }
            }
            if (itemStack.is(ModItems.EXPLOSCYTHE_EX)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 800);
                    player.addEffect(new MobEffectInstance(ModMobEffects.EXPLOSIVE, 160, 0, false, false, true));
                    player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST_PLUS, 200, 9, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.EXPLOSCYTHE_EX_USE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(customSound);
                    }
                }
            }
            if (itemStack.is(ModItems.COAGO_BALLER)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1200);

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.COAGO_BALLER_USE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(customSound);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.25F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                        for (int i = 0; i < 15; i++)
                            TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);
                    }
                }
            }
            if (itemStack.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1200);

                    player.addEffect(new MobEffectInstance(ModMobEffects.OOZED, 400, 9, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.OOZED_OUT_COAGO_BALLER_USE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(customSound);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.25F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                        for (int i = 0; i < 25; i++)
                            TokenType.slimeLayersSpawn(level, serverPlayer.blockPosition(), 25, false, false, false);
                    }
                }
            }
        }
        return super.use(l, p, interactionHand);
    }

    public static final PollenModification[] TRAJECTORIAL_NEWTONS_SCOOPER = PatternUtils.readModificationPattern(new BlockPos(2, 0, 4),
            " | |1| | ",
            " |1|1|1| ",
            " |1|1|1| ",
            "1|1|1|1|1",
            " |1| |1| "
    );

    public static final PollenModification[] HYPER_PARABOLIC_SINGULARITY_SCOOPER = PatternUtils.readModificationPattern(new BlockPos(2, 0, 4),
            " | |1| | ",
            " |1|1|1| ",
            " |1|1|1| ",
            "1|1|1|1|1",
            " |1| |1| "
    );

    public static final PollenModification[] OOZED_OUT_COAGO_BALLER = PatternUtils.readModificationPattern(new BlockPos(4, 0, 2),
            " | | | |2| | | | ",
            " |2| |2|2|2| |2| ",
            "2|2|2| |2| |2|2|2",
            " |2| | | | | |2| "
    );

    public static final PollenModification[] EXPLOSCYTHE_EX = PatternUtils.readModificationPattern(new BlockPos(4, 0, 1),
            " | | | |1|2| | ",
            " |1|1|2|1|2|2|2",
            "1|1|1| | |2|2| "
    );

    public static final PollenModification[] REDSTONE_THINGAMAJIG = PatternUtils.readModificationPattern(new BlockPos(1, 0, 1),
            "3|3|3",
            "3|2|3",
            "3|3|3"
    );

    private static void whatSeedlingTag(Level level, BlockPos blockPos, Set<String> tags, String tag) {
        if (tags.contains(tag))
            level.setBlock(blockPos.above(), ModBlocks.SEEDLING.defaultBlockState().setValue(SeedlingBlock.CHANCE, 15).setValue(SeedlingBlock.TYPE, Integer.parseInt(tag)), Block.UPDATE_ALL);
    }

    public static final BlockPos[] PLUS = PatternUtils.readPositionPattern(new BlockPos(1, 0, 1),
            " # ",
            "###",
            " # "
    );
    public static final BlockPos[] _3X3 = PatternUtils.readPositionPattern(new BlockPos(1, 0, 1),
            "###",
            "###",
            "###"
    );

    @Override
    public boolean mineBlock(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, LivingEntity livingEntity) {
        int hydroLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.HYDRO), livingEntity);


        AttributeMap attributes = livingEntity.getAttributes();
        float multiToolChance = (float) attributes.getValue(ModAttributes.MULTI_TOOL_ACTIVATE);
        int times = 1 + MathUtils.collapseChance(multiToolChance, level.getRandom());
        if (livingEntity instanceof ServerPlayer serverPlayer) {
            for (int i = 0; i < times; i++) {
                if (i >= 1) {
                    breakPollenTool(level, serverPlayer, blockPos);

                    ClientboundSoundPacket sound = new ClientboundSoundPacket(SoundEvents.WIND_CHARGE_BURST, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.5F, 1, level.random.nextLong());
                    serverPlayer.connection.send(sound);
                }
                if (MathUtils.collapseChance(0.2F * hydroLevel, level.getRandom()) < 1)
                    doMine(itemStack, level, blockState, blockPos, livingEntity);
                else {
                    ClientboundSoundPacket sound = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BUCKET_FILL), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.5F, 1, level.random.nextLong());
                    serverPlayer.connection.send(sound);
                    doHydrate(itemStack, level, blockState, blockPos, livingEntity);
                }
            }
        }
        return super.mineBlock(itemStack, level, blockState, blockPos, livingEntity);
    }

    public void doMine(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, LivingEntity livingEntity) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        AttributeMap attributes = livingEntity.getAttributes();
        RandomSource random = level.getRandom();

        //0.004
        float seedlingChance = 0.008F;
        float addSeedlingChance = (float) attributes.getValue(ModAttributes.SEEDLING_CHANCE);

        seedlingChance += seedlingChance * addSeedlingChance;

        if (blockState.getBlock() instanceof PollenBlock)
            if (MathUtils.collapseChance(seedlingChance, random) > 0) {
                Set<String> tags = livingEntity.getTags();
                whatSeedlingTag(level, blockPos, tags, "1");
                whatSeedlingTag(level, blockPos, tags, "2");
                whatSeedlingTag(level, blockPos, tags, "3");
                whatSeedlingTag(level, blockPos, tags, "4");
                whatSeedlingTag(level, blockPos, tags, "5");
                whatSeedlingTag(level, blockPos, tags, "6");
                whatSeedlingTag(level, blockPos, tags, "7");
                whatSeedlingTag(level, blockPos, tags, "8");
                whatSeedlingTag(level, blockPos, tags, "9");
                whatSeedlingTag(level, blockPos, tags, "10");
                whatSeedlingTag(level, blockPos, tags, "11");
                whatSeedlingTag(level, blockPos, tags, "12");
                whatSeedlingTag(level, blockPos, tags, "13");
                whatSeedlingTag(level, blockPos, tags, "14");
                whatSeedlingTag(level, blockPos, tags, "15");
                whatSeedlingTag(level, blockPos, tags, "16");
                whatSeedlingTag(level, blockPos, tags, "17");
                whatSeedlingTag(level, blockPos, tags, "18");
                whatSeedlingTag(level, blockPos, tags, "19");
                whatSeedlingTag(level, blockPos, tags, "20");
                whatSeedlingTag(level, blockPos, tags, "21");
            }

        if (livingEntity instanceof ServerPlayer player) {
            ItemStack belt = ((ModPlayer) livingEntity).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
            if (belt.is(ModItems.VOLTAIC_ELECTRIBELT)) {
                for (BlockPos offset : (player.hasEffect(ModMobEffects.OVERCLOCKED) ? _3X3 : PLUS)) {
                    BlockPos found = TokenType.findFirst(level, blockPos.offset(offset), 4, Direction.UP, ModBlocks.REDSTONE_LAYER);
                    if (found != null) {
                        BlockState foundState = level.getBlockState(found);
                        int ordinal = foundState.getValue(RedstoneLayerBlock.TYPE).ordinal();
                        int typeCount = RedstoneType.values().length;
                        if (foundState.getValue(RedstoneLayerBlock.CRYSTALLIZED))
                            foundState = foundState.setValue(RedstoneLayerBlock.TYPE, RedstoneType.values()[Math.min(ordinal + 1, typeCount - 1)]);
                        else foundState = foundState.setValue(RedstoneLayerBlock.CRYSTALLIZED, true);
                        level.setBlock(found, foundState, 3);
                    }
                }
            }

            int toolBreakMultiplier = 1;

            int triggeringLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TRIGGERING), livingEntity);
            if (level.getRandom().nextFloat() <= 0.15F * triggeringLevel)
                toolBreakMultiplier++;

            Direction up = livingEntity.getDirection();
            Direction right = up.getClockWise();
            Direction left = up.getCounterClockWise();
            Direction down = right.getClockWise();
            for (int r = 0; r < toolBreakMultiplier; r++) {
                cursor.set(blockPos);

                if (r > 0)
                    breakPollenTool(level, player, cursor);

                if (itemStack.is(ModItems.RAKE)) {
                    cursor.move(up);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.MAGNET)) {
                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.BROOM)) {
                    plusShapeBreak(level, player, blockPos);
                } else if (itemStack.is(ModItems.SHEARS_COLLECTOR)) {
                    cursor.move(right);
                    breakPollenTool(level, player, cursor);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.SCYTHE)) {
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.LARGE_MALLET)) {
                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.HONEY_SCEPTRE) || itemStack.is(ModItems.PLATINUM_SCEPTRE)) {
                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right, 4);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up, 2);
                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down, 4);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.FRYING_PAN)) {
                    fryingPanAbility(itemStack, level, blockState, blockPos, player);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);


                } else if (itemStack.is(ModItems.GOLDEN_SAW)) {
                    goldenSawAbility(itemStack, level, blockState, blockPos, player);

                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down, 3);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)) {
                    for (PollenModification modification : TRAJECTORIAL_NEWTONS_SCOOPER)
                        breakPollenTool(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
                } else if (itemStack.is(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER)) {
                    for (PollenModification modification : HYPER_PARABOLIC_SINGULARITY_SCOOPER)
                        breakPollenTool(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
                } else if (itemStack.is(ModItems.REDSTONE_DOOHICKEY)) {
                    cursor.move(up);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(down);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(down);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(up);
                    breakPollenRedstoneTool(level, player, cursor);

                    cursor.move(up);
                    breakPollenRedstoneTool(level, player, cursor);
                } else if (itemStack.is(ModItems.EXPLOSCYTHE)) {
                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(down);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(up);
                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);

                } else if (itemStack.is(ModItems.COAGO_BALLER)) {
                    breakPollenTool(level, player, cursor);

                    cursor.move(up, 2);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    cursor.move(down);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(left);
                    cursor.move(up);
                    breakPollenTool(level, player, cursor);

                    cursor.move(right);
                    cursor.move(up);
                    breakPollenTool(level, player, cursor);
                } else if (itemStack.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                    for (PollenModification modification : OOZED_OUT_COAGO_BALLER)
                        for (int i = 0; i < modification.layers(); i++)
                            breakPollenTool(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
                } else if (itemStack.is(ModItems.EXPLOSCYTHE_EX)) {
                    for (PollenModification modification : EXPLOSCYTHE_EX)
                        for (int i = 0; i < modification.layers(); i++)
                            breakPollenTool(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
                } else if (itemStack.is(ModItems.REDSTONE_THINGAMAJIG)) {
                    for (PollenModification modification : REDSTONE_THINGAMAJIG)
                        for (int i = 0; i < modification.layers(); i++)
                            breakPollenRedstoneTool(level, player, cursor.setWithOffset(blockPos, modification.pos()));
                }
            }
        }
    }

    public void doHydrate(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, LivingEntity livingEntity) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        AttributeMap attributes = livingEntity.getAttributes();
        RandomSource random = level.getRandom();

        Direction up = livingEntity.getDirection();
        Direction right = up.getClockWise();
        Direction left = up.getCounterClockWise();
        Direction down = right.getClockWise();

        if (livingEntity instanceof ServerPlayer player) {
            regrowPollen(level, player, cursor);
            regrowPollen(level, player, cursor);

            if (itemStack.is(ModItems.RAKE)) {
                cursor.move(up);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.MAGNET)) {
                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(left, 2);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.BROOM)) {
                plusShapeBreak(level, player, blockPos);
            } else if (itemStack.is(ModItems.SHEARS_COLLECTOR)) {
                cursor.move(right);
                regrowPollen(level, player, cursor);
                regrowPollen(level, player, cursor);

                cursor.move(left, 2);
                regrowPollen(level, player, cursor);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.SCYTHE)) {
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);
                regrowPollen(level, player, cursor);

                cursor.move(left, 2);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.LARGE_MALLET)) {
                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(left, 2);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(down, 2);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.HONEY_SCEPTRE) || itemStack.is(ModItems.PLATINUM_SCEPTRE)) {
                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(left, 2);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(down, 2);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(right, 4);
                regrowPollen(level, player, cursor);

                cursor.move(up, 2);
                cursor.move(left, 2);
                regrowPollen(level, player, cursor);

                cursor.move(down, 4);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.FRYING_PAN)) {
                fryingPanAbility(itemStack, level, blockState, blockPos, player);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(left, 2);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(down, 2);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);


            } else if (itemStack.is(ModItems.GOLDEN_SAW)) {
                goldenSawAbility(itemStack, level, blockState, blockPos, player);

                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(down, 3);
                regrowPollen(level, player, cursor);

                cursor.move(down);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)) {
                for (PollenModification modification : TRAJECTORIAL_NEWTONS_SCOOPER)
                    regrowPollen(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
            } else if (itemStack.is(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER)) {
                for (PollenModification modification : HYPER_PARABOLIC_SINGULARITY_SCOOPER)
                    regrowPollen(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
            } else if (itemStack.is(ModItems.REDSTONE_DOOHICKEY)) {
                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.EXPLOSCYTHE)) {
                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(down);
                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                regrowPollen(level, player, cursor);

            } else if (itemStack.is(ModItems.COAGO_BALLER)) {
                regrowPollen(level, player, cursor);

                cursor.move(up, 2);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(up);
                regrowPollen(level, player, cursor);

                cursor.move(right);
                cursor.move(up);
                regrowPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.OOZED_OUT_COAGO_BALLER)) {
                for (PollenModification modification : OOZED_OUT_COAGO_BALLER)
                    for (int i = 0; i < modification.layers(); i++)
                        regrowPollen(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
            } else if (itemStack.is(ModItems.EXPLOSCYTHE_EX)) {
                for (PollenModification modification : EXPLOSCYTHE_EX)
                    for (int i = 0; i < modification.layers(); i++)
                        regrowPollen(level, player, cursor.setWithOffset(blockPos, PatternUtils.rotate(modification.pos(), up)));
            } else if (itemStack.is(ModItems.REDSTONE_THINGAMAJIG)) {
                for (PollenModification modification : REDSTONE_THINGAMAJIG)
                    for (int i = 0; i < modification.layers(); i++)
                        regrowPollen(level, player, cursor.setWithOffset(blockPos, modification.pos()));
            }
        }

    }

    public static void plusShapeBreak(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        Direction up = player.getDirection();
        Direction right = up.getClockWise();
        Direction left = up.getCounterClockWise();
        Direction down = right.getClockWise();

        cursor.move(right);
        breakPollenTool(level, player, cursor);

        cursor.move(left, 2);
        breakPollenTool(level, player, cursor);

        cursor.move(up);
        cursor.move(right);
        breakPollenTool(level, player, cursor);

        cursor.move(down, 2);
        breakPollenTool(level, player, cursor);
    }

    public static void goldenSawAbility(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, Player player) {
        int blocksBroken = itemStack.getComponents().get(ModComponents.BLOCKS_BROKEN) + 1;
        itemStack.set(ModComponents.BLOCKS_BROKEN, blocksBroken);
        if (blocksBroken >= 15) {
            itemStack.set(ModComponents.BLOCKS_BROKEN, 0);
            if (player instanceof ServerPlayer serverPlayer) {
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.PLAYER_ATTACK_SWEEP), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1, 1, level.random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }

            BlockPos.MutableBlockPos cursor = blockPos.mutable();
            Direction up = player.getDirection();
            Direction right = up.getClockWise();
            Direction left = up.getCounterClockWise();
            Direction down = right.getClockWise();

            breakPollenTool(level, player, cursor);

            cursor.move(up);
            breakPollenTool(level, player, cursor);

            cursor.move(up);
            breakPollenTool(level, player, cursor);

            cursor.move(down, 3);
            breakPollenTool(level, player, cursor);

            cursor.move(down);
            breakPollenTool(level, player, cursor);


            cursor.move(right);
            breakPollenTool(level, player, cursor);

            cursor.move(up);
            breakPollenTool(level, player, cursor);

            cursor.move(up);
            breakPollenTool(level, player, cursor);

            cursor.move(up);
            breakPollenTool(level, player, cursor);

            cursor.move(up);
            breakPollenTool(level, player, cursor);


            cursor.move(left, 2);
            breakPollenTool(level, player, cursor);

            cursor.move(down);
            breakPollenTool(level, player, cursor);

            cursor.move(down);
            breakPollenTool(level, player, cursor);

            cursor.move(down);
            breakPollenTool(level, player, cursor);

            cursor.move(down);
            breakPollenTool(level, player, cursor);
        }
    }

    public static void fryingPanAbility(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, Player player) {
        int blocksBroken = itemStack.getComponents().get(ModComponents.BLOCKS_BROKEN) + 1;
        itemStack.set(ModComponents.BLOCKS_BROKEN, blocksBroken);
        if (blocksBroken >= 15) {
            itemStack.set(ModComponents.BLOCKS_BROKEN, 0);
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 100, 9, false, false, true));

            if (player instanceof ServerPlayer serverPlayer) {
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BELL_RESONATE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1, 1, level.random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }
        }
    }

    public static void regrowPollen(Level level, Player player, BlockPos pos) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockState state = level.getBlockState(cursor);
        if (state.getBlock() instanceof PollenBlock pollenBlock) {
            int height = state.getValue(pollenBlock.heightProperty);
            int maxHeight = pollenBlock.heightProperty.max;
            int newHeight = Math.min(height + 1, maxHeight);
            level.setBlock(cursor, state.setValue(pollenBlock.heightProperty, newHeight), 2);
        }
    }

    public static void breakPollen(Level level, Player player, BlockPos pos) {
        breakPollen(level, player, pos, BreakSource.DEFAULT);
    }

    public static void breakPollenTool(Level level, Player player, BlockPos pos) {
        breakPollen(level, player, pos, BreakSource.TOOL);
    }

    public static void breakPollenRedstoneTool(Level level, Player player, BlockPos pos) {
        breakPollen(level, player, pos, BreakSource.TOOL_CAN_BREAK_YELLOW);
    }

    public static void breakPollen(Level level, Player player, BlockPos pos, BreakSource source) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof PollenBlock && (source.canBreakYellow || state.getValue(PollenBlock.TYPE) != PollenType.YELLOW)) {
            BlockState newState = PollenBlock.dropAndSetHeight(level, pos, state, player, source);
            level.setBlock(pos, newState, Block.UPDATE_ALL);
        }
    }

    @Override
    public void initializeItemStack(ItemStack stack) {
        stack.set(DataComponents.CAN_BREAK, stack.getItem().components().get(DataComponents.CAN_BREAK));
    }
}