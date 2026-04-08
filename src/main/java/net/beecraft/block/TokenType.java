package net.beecraft.block;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.block.custom.RedstoneLayerBlock;
import net.beecraft.block.custom.SlimeLayerBlock;
import net.beecraft.block.custom.TokenBlock;
import net.beecraft.block.entity.custom.DenseSlimeBlockEntity;
import net.beecraft.block.entity.custom.TokenBlockEntity;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.custom.CollectorItem;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.particle.ModParticles;
import net.beecraft.particle.type.BoomParticleOptions;
import net.beecraft.sound.ModSounds;
import net.beecraft.tag.ModBlockTags;
import net.beecraft.util.MathUtils;
import net.beecraft.util.PatternUtils;
import net.beecraft.util.PollenModification;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public enum TokenType implements StringRepresentable {
    BOMB("bomb", SoundEvents.NOTE_BLOCK_BASS, 0.5F, 1.0F, TokenType::bomb),
    BOOST("boost", SoundEvents.NOTE_BLOCK_CHIME, 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.POLLEN_BOOST, 300, 9)),
    SLIME("slime", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SLIME_BLOCK_BREAK), 0.5F, 1.0F, (level, pos, state, player) -> {
        slimeLayersSpawn(level, pos, 25, false, false, false);
        incrementSlimeTokens(level, pos, player);
    }),
    REDSTONE("redstone", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.REDSTONE_TORCH_BURNOUT), 0.5F, 1.0F,
            (level, pos, state, player) ->
                    layerSpawn(level, pos.above(2),
                            ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, RedstoneType.REDSTONE),
                            false
                    )),
    SPEED("speed", SoundEvents.NOTE_BLOCK_BELL, 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, MobEffects.SPEED, 300, 4)),
    LESSER_CONVERSION("lesser_conversion", SoundEvents.NOTE_BLOCK_COW_BELL, 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.LESSER_INSTANT_CONVERSION, 300, 4)),
    REPEATER("repeater", SoundEvents.NOTE_BLOCK_HARP, 0.5F, 1.0F, (level, pos, state, player) -> {
        ((ModPlayer) player).beecraft$addToRepeaterCounter();
        repeater(level, pos, player, 24);
    }),
    BOMB_BOOST("bomb_boost", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIRECHARGE_USE), 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.BOMB_BOOST, 300, 4)),
    COAGULATED_SLIME("coagulated_slime", SoundEvents.NOTE_BLOCK_HAT, 0.35F, 1F, (level, pos, state, player) -> {
        slimeLayersSpawn(level, pos, 25, false, true, false);
        incrementSlimeTokens(level, pos, player);
        ((ModPlayer) player).beecraft$addToCoagulatedCounter();
    }),
    MEGA_BOMB("mega_bomb", SoundEvents.GENERIC_EXPLODE, 0.35F, 2F, TokenType::megaBomb),
    ELECTRIC("electric", SoundEvents.NOTE_BLOCK_PLING, 0.35F, 1.2F, (level, pos, state, player) ->
            layerSpawn(level, pos.above(2),
                    ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, RedstoneType.ELECTRIC),
                    true
            )),
    COMPARATOR("comparator", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SOUL_SAND_BREAK), 0.5F, 0.65F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.COMPARING, 300, 4)),
    GUNPOWDERFUL("gunpowderful", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SAND_BREAK), 0.4F, 1F, (level, pos, state, player) -> {
        int retrigger = 0;
        if (player.hasEffect(ModMobEffects.BOMB_BOOST))
            retrigger = MathUtils.collapseChance(0.1F * (player.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1), level.random);
        for (int i = 0; i < retrigger + 1; i++) {
            ((ModPlayer) player).beecraft$addToGunpowderfulCounter(60);
            durationIncreasingEffect(player, ModMobEffects.GUNPOWDERFUL, 60, 60);
        }
    }),
    HASTE("haste", SoundEvents.NOTE_BLOCK_FLUTE, 0.45F, 1F, (level, pos, state, player) -> effect(player, MobEffects.HASTE, 300, 4)),
    CRYSTAL("crystal", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.AMETHYST_BLOCK_BREAK), 1F, 1F, (level, pos, state, player) -> turnToCrystal(level, pos.above(2))),
    CRIT_CHANCE("crit_chance", SoundEvents.NOTE_BLOCK_SNARE, 1F, 1F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.CRIT_CHANCE, 300, 4)),
    ATOMIC("atomic", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), 0.5F, 1.0F, (level, pos, state, player) ->
            atomicLayers(level, pos.above(),
                    ModBlocks.ATOMIC_LAYER.defaultBlockState()
            )),
    BOMB_CHAIN("bomb_chain", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.CHAIN_PLACE), 0.5F, 1.0F, (level, pos, state, player) -> scalingDurationIncreasingEffect(player, ModMobEffects.BOMB_CHAIN, 200, 40, 9)),
    OOZED("oozed", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SLIME_HURT), 0.65F, 1.5F, (level, pos, state, player) -> {
        scalingEffect(player, ModMobEffects.OOZED, 300, 4);
        incrementSlimeTokens(level, pos, player);
    }),
    SCULK("sculk", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SCULK_CATALYST_BREAK), 0.8F, 1.0F, (level, pos, state, player) -> {
        slimeLayersSpawn(level, pos, 15, false, true, true);
        incrementSlimeTokens(level, pos, player);
    }),
    QUASAR("quasar", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.WITHER_SPAWN), 0.1F, 2F, (level, pos, state, player) -> {
        int retrigger = 0;
        if (player.hasEffect(ModMobEffects.BOMB_BOOST))
            retrigger = MathUtils.collapseChance(0.1F * (player.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1), level.random);
        for (int i = 0; i < retrigger + 1; i++) {
            quasar(level, pos, player, 4, 8);
        }
    }),
    SLUDGE("sludge", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.CORAL_BLOCK_BREAK), 0.5F, 1.0F, (level, pos, state, player) -> sludge(level, pos, player, 3)),
    ;
    public final String name;
    public final Holder<SoundEvent> pickupSound;
    public final float pickupVolume;
    public final float pickupPitch;
    public final TokenPickup onPickup;

    TokenType(String name, Holder<SoundEvent> pickupSound, float pickupVolume, float pickupPitch, TokenPickup onPickup) {
        this.name = name;
        this.pickupSound = pickupSound;
        this.pickupVolume = pickupVolume;
        this.pickupPitch = pickupPitch;
        this.onPickup = onPickup;
    }

    public ClientboundSoundPacket constructSoundPacket(double x, double y, double z, long seed) {
        return new ClientboundSoundPacket(pickupSound, SoundSource.PLAYERS, x, y, z, pickupVolume, pickupPitch, seed);
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    @FunctionalInterface
    public interface TokenPickup {
        void pickup(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player);
    }

    public static void incrementSlimeTokens(ServerLevel level, BlockPos pos, ServerPlayer player) {
        ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
        if (belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT)) {
            int newNum = belt.get(ModComponents.SLIME_TOKENS) + 1;
            if (newNum >= 20) {
                BlockPos found = findFirstPollenBelow(level, pos, 8);
                if (found != null) {
                    ClientboundSoundEntityPacket customSound = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.SLIMEGROWTH_SLUDGEBELT_ACTIVATE), SoundSource.PLAYERS, player, 1F, 1, level.random.nextLong());
                    player.connection.send(customSound);

                    ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.15F, 1, level.random.nextLong());
                    player.connection.send(soundPacket);

                    newNum = 0;
                    for (BlockPos cursor : BlockPos.betweenClosed(found.offset(-2, 1, -2), found.offset(2, 1, 2))) {
                        BlockState curState = level.getBlockState(cursor);
                        if (curState.is(ModBlocks.SLIME_LAYER))
                            level.setBlock(cursor, curState.setValue(SlimeLayerBlock.TYPE, SlimeType.COAGULATED).setValue(SlimeLayerBlock.SCULK, true).setValue(SlimeLayerBlock.HEIGHT, Math.min(curState.getValue(SlimeLayerBlock.HEIGHT) + 3, SlimeLayerBlock.HEIGHT.max)), 3);
                    }
                }
            }
            belt.set(ModComponents.SLIME_TOKENS, newNum);
        }
    }

    public static void bomb(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player) {
        ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
        if (belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT)) scalingEffect(player, ModMobEffects.BOMB_STACK, 1200, 99);
        if (player.hasEffect(ModMobEffects.BOMB_CHAIN))
            scalingDurationIncreasingEffect(player, ModMobEffects.BOMB_CHAIN, 200, 40, 9);
        BlockPos found = findFirstPollenBelow(level, pos, 8);
        if (found != null) {
            if (player.hasEffect(ModMobEffects.GUNPOWDERFUL))
                advancedBombBreakPollen(level, player, found);
            else basicBombBreakPollen(level, player, found);
        }
        if (player.getMainHandItem().is(ModItems.EXPLOSCYTHE) && level.getRandom().nextFloat() <= 0.10F) {
            BlockPos above = pos.above();
            if (level.getBlockState(above).isAir()) {
                level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, BOMB), Block.UPDATE_ALL);
                if (level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                    aboveBlockEntity.ownerUUID = Optional.of(EntityReference.of(player.getUUID()));
            }
        } else if (player.getMainHandItem().is(ModItems.EXPLOSCYTHE_EX) && level.getRandom().nextFloat() <= 0.25F) {
            BlockPos above = pos.above();
            if (level.getBlockState(above).isAir()) {
                level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, BOMB), Block.UPDATE_ALL);
                if (level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                    aboveBlockEntity.ownerUUID = Optional.of(EntityReference.of(player.getUUID()));
            }
        }
    }

    public static void megaBomb(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player) {
        ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
        if (belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT)) scalingEffect(player, ModMobEffects.BOMB_STACK, 1200, 99);
        if (player.hasEffect(ModMobEffects.BOMB_CHAIN))
            scalingDurationIncreasingEffect(player, ModMobEffects.BOMB_CHAIN, 200, 40, 9);
        BlockPos found = findFirstPollenBelow(level, pos, 8);
        if (found != null) {
            if (player.hasEffect(ModMobEffects.GUNPOWDERFUL))
                ultimateBombBreakPollen(level, player, found);
            else advancedBombBreakPollen(level, player, found);
        }
        if (player.getMainHandItem().is(ModItems.EXPLOSCYTHE) && level.getRandom().nextFloat() <= 0.10F) {
            BlockPos above = pos.above();
            if (level.getBlockState(above).isAir()) {
                level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, MEGA_BOMB), Block.UPDATE_ALL);
                if (level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                    aboveBlockEntity.ownerUUID = Optional.of(EntityReference.of(player.getUUID()));
            }
        }
        if (player.getMainHandItem().is(ModItems.EXPLOSCYTHE_EX) && level.getRandom().nextFloat() <= 0.25F) {
            BlockPos above = pos.above();
            if (level.getBlockState(above).isAir()) {
                level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, MEGA_BOMB), Block.UPDATE_ALL);
                if (level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                    aboveBlockEntity.ownerUUID = Optional.of(EntityReference.of(player.getUUID()));
            }
        }
    }

    public static void sludge(ServerLevel level, BlockPos pos, ServerPlayer player, int radius) {
        SlimeLayerBlock.HoneyAndWads totalDrops = new SlimeLayerBlock.HoneyAndWads(0, 0, 0, 0);
        SlimeLayerBlock.HoneyAndWads condensedTotal = new SlimeLayerBlock.HoneyAndWads(0, 0, 0, 0);
        for (BlockPos cursor : BlockPos.betweenClosed(pos.offset(-radius, -radius, -radius), pos.offset(radius, radius, radius))) {
            BlockState curState = level.getBlockState(cursor);
            if (curState.is(ModBlocks.SLIME_LAYER)) {
                SlimeLayerBlock.HoneyAndWads drops = SlimeLayerBlock.getDrops(level, cursor, curState, player, false);
                totalDrops.honey += drops.honey;
                totalDrops.wads += drops.wads;
                totalDrops.fruit += drops.fruit;
                totalDrops.rareFruit += drops.rareFruit;
                level.setBlock(cursor, Blocks.AIR.defaultBlockState(), 2);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, curState), false, false, cursor.getX() + 0.5, cursor.getY() + 0.5, cursor.getZ() + 0.5, 25, 0.25, 0.25, 0.25, 0.0);
            } else if (level.getBlockEntity(cursor) instanceof DenseSlimeBlockEntity blockEntity) {
                SlimeLayerBlock.HoneyAndWads drops = blockEntity.stored;
                condensedTotal.honey += drops.honey;
                condensedTotal.wads += drops.wads;
                totalDrops.fruit += drops.fruit;
                totalDrops.rareFruit += drops.rareFruit;
                level.setBlock(cursor, Blocks.AIR.defaultBlockState(), 2);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, curState), false, false, cursor.getX() + 0.5, cursor.getY() + 0.5, cursor.getZ() + 0.5, 25, 0.25, 0.25, 0.25, 0.0);
            }
        }
        float honey = totalDrops.honey * 3.0F + condensedTotal.honey;
        float wads = totalDrops.wads + condensedTotal.wads;
        float fruit = totalDrops.fruit + condensedTotal.fruit;
        float rareFruit = totalDrops.rareFruit + condensedTotal.rareFruit;
        if (honey > 0 || wads > 0) {
            level.setBlock(pos, ModBlocks.DENSE_SLIME.defaultBlockState(), 2);
            if (level.getBlockEntity(pos) instanceof DenseSlimeBlockEntity blockEntity) {
                blockEntity.stored.honey = honey;
                blockEntity.stored.wads = wads;
                blockEntity.stored.fruit = fruit;
                blockEntity.stored.rareFruit = rareFruit;
                blockEntity.owner = EntityReference.of(player);
            }
        }
    }

    public static void quasar(ServerLevel level, BlockPos pos, ServerPlayer player, int iterations, int gunpowderfulIterations) {
        if (player.hasEffect(ModMobEffects.BOMB_CHAIN))
            scalingDurationIncreasingEffect(player, ModMobEffects.BOMB_CHAIN, 200, 40, 9);
        BlockPos the = findFirstPollenBelow(level, pos, 8);
        if (the != null) {
            BlockPos.MutableBlockPos cursor = the.mutable();
            for (int i = 0; i < (player.hasEffect(ModMobEffects.GUNPOWDERFUL) ? gunpowderfulIterations : iterations); i++) {
                BlockState curState = level.getBlockState(cursor);
                if (!(curState.getBlock() instanceof PollenBlock)) return;
                Vec3 particlePos = Vec3.atBottomCenterOf(cursor);
                level.sendParticles(ModParticles.QUASAR, true, true, particlePos.x, particlePos.y, particlePos.z, 1, 0, 0, 0, 0);
                for (int j = 0; j < 10; j++) CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                TreeMap<Integer, ArrayList<BlockPos>> candidateMap = new TreeMap<>();
                for (BlockPos scan : BlockPos.betweenClosed(cursor.offset(-1, -1, -1), cursor.offset(1, 1, 1))) {
                    BlockState scanState = level.getBlockState(scan);
                    if (!(scanState.getBlock() instanceof PollenBlock scanBlock) || scanState.getValue(PollenBlock.TYPE) == PollenType.YELLOW) continue;
                    int height = scanState.getValue(scanBlock.heightProperty);
                    if (!candidateMap.containsKey(height)) candidateMap.put(height, new ArrayList<>(9));
                    candidateMap.get(height).add(scan.immutable());
                }
                Map.Entry<Integer, ArrayList<BlockPos>> lastEntry = candidateMap.lastEntry();
                if (lastEntry != null) {
                    ArrayList<BlockPos> highest = lastEntry.getValue();
                    cursor.set(highest.get(level.random.nextInt(highest.size())));
                }
            }
        }
    }

    @Nullable
    public static BlockPos findFirstPollenBelow(Level level, BlockPos pos, int searchDepth) {
        return findFirst(level, pos, searchDepth, Direction.DOWN, ModBlockTags.POLLEN_BLOCK);
    }

    @Nullable
    public static BlockPos findFirst(Level level, BlockPos pos, int searchDepth, Direction direction, Block block) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockPos found = null;
        for (int i = 0; i < searchDepth; i++) {
            BlockState current = level.getBlockState(cursor);
            if (current.is(block)) {
                found = cursor.immutable();
                break;
            }
            cursor.move(direction);
        }
        return found;
    }

    @Nullable
    public static BlockPos findFirst(Level level, BlockPos pos, int searchDepth, Direction direction, TagKey<Block> block) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockPos found = null;
        for (int i = 0; i < searchDepth; i++) {
            BlockState current = level.getBlockState(cursor);
            if (current.is(block)) {
                found = cursor.immutable();
                break;
            }
            cursor.move(direction);
        }
        return found;
    }

    public static void effect(ServerPlayer player, Holder<MobEffect> effect, int duration, int amplifier) {
        player.addEffect(new MobEffectInstance(effect, duration, amplifier, false, false, true));
    }

    public static void scalingEffect(ServerPlayer player, Holder<MobEffect> effect, int duration, int maxLevel) {
        if (player.hasEffect(effect))
            player.addEffect(new MobEffectInstance(effect, duration, Math.min(player.getEffect(effect).getAmplifier() + 1, maxLevel), false, false, true));
        else
            player.addEffect(new MobEffectInstance(effect, duration, 0, false, false, true));
    }

    public static void durationIncreasingEffect(ServerPlayer player, Holder<MobEffect> effect, int initialDuration, int amount) {
        if (player.hasEffect(effect))
            player.addEffect(new MobEffectInstance(effect, (player.getEffect(effect).getDuration() + amount), 0, false, false, true));
        else
            player.addEffect(new MobEffectInstance(effect, initialDuration, 0, false, false, true));
    }

    public static void scalingDurationIncreasingEffect(ServerPlayer player, Holder<MobEffect> effect, int initialDuration, int amount, int maxLevel) {
        if (player.hasEffect(effect))
            player.addEffect(new MobEffectInstance(effect, (player.getEffect(effect).getDuration() + amount), Math.min(player.getEffect(effect).getAmplifier() + 1, maxLevel), false, false, true));
        else
            player.addEffect(new MobEffectInstance(effect, initialDuration, 0, false, false, true));
    }

    public static final BlockPos[][] REDSTONE_LAYERS = new BlockPos[][]{
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "  #  ",
                    "# # #",
                    "#####",
                    "# # #",
                    "  #  "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " # # ",
                    "# # #",
                    " ### ",
                    "# # #",
                    " # # "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " # # ",
                    "## ##",
                    "  #  ",
                    "## ##",
                    " # # "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " ### ",
                    "#   #",
                    "# # #",
                    "#   #",
                    " ### "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "#   #",
                    " ### ",
                    " ### ",
                    " ### ",
                    "#   #"
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "## ##",
                    "#   #",
                    " # # ",
                    "#   #",
                    "## ##"
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " ##  ",
                    "  ## ",
                    "## ##",
                    " ##  ",
                    "  ## "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "## ##",
                    " # # ",
                    "  #  ",
                    " # # ",
                    "## ##"
            )
    };
    public static final BlockPos[][] ELECTRIC_LAYERS = new BlockPos[][]{
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "#   #",
                    "#   #",
                    "#####",
                    "#   #",
                    "#   #"
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "#   #",
                    " ### ",
                    "#   #",
                    " ### ",
                    "#   #"
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " # # ",
                    "#   #",
                    "#####",
                    "#   #",
                    " # # "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "# # #",
                    " # # ",
                    "#   #",
                    " # # ",
                    "# # #"
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " # # ",
                    "# # #",
                    "# # #",
                    "# # #",
                    " # # "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " # # ",
                    " ### ",
                    "## ##",
                    " ### ",
                    " # # "
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    "##  #",
                    "## # ",
                    "  #  ",
                    " # ##",
                    "#  ##"
            ),
            PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
                    " ##  ",
                    "## # ",
                    "# # #",
                    " # ##",
                    "  ## "
            )
    };

    public static void layerSpawn(ServerLevel level, BlockPos pos, BlockState layerState, boolean electric) {
        RandomSource random = level.getRandom();
        BlockPos[] positions = (electric ? ELECTRIC_LAYERS : REDSTONE_LAYERS)[random.nextInt((electric ? ELECTRIC_LAYERS : REDSTONE_LAYERS).length)];
        BlockPos.MutableBlockPos cursor = pos.mutable();
        Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        for (BlockPos offset : positions) {
            cursor.setWithOffset(pos, PatternUtils.rotate(offset, direction));
            BlockState glockstate = level.getBlockState(cursor);
            if (glockstate.isAir()) {
                level.setBlock(cursor, layerState, Block.UPDATE_ALL);
                level.scheduleTick(cursor.immutable(), layerState.getBlock(), 400);
            }
        }
    }

    public static final BlockPos[] ATOMIC_LAYER_OFFSETS = PatternUtils.readPositionPattern(new BlockPos(2, 0, 2),
            "  #  ",
            " ### ",
            "#####",
            " ### ",
            "  #  "
    );

    public static void atomicLayers(ServerLevel level, BlockPos pos, BlockState layerState) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        for (BlockPos offset : ATOMIC_LAYER_OFFSETS) {
            cursor.setWithOffset(pos, offset);
            BlockState state = level.getBlockState(cursor);
            if (state.isAir()) {
                level.setBlock(cursor, ModBlocks.ATOMIC_LAYER.defaultBlockState(), 3);
                level.scheduleTick(cursor.immutable(), layerState.getBlock(), 400);
            }
        }
    }

    public static void repeater(ServerLevel level, BlockPos pos, ServerPlayer player, int iterations) {
        BlockPos redstoneLayerStart = null;
        for (BlockPos cursor : BlockPos.betweenClosed(pos.offset(-1, 0, -1), pos.offset(1, 8, 1))) {
            if (level.getBlockState(cursor).is(ModBlocks.REDSTONE_LAYER) && level.getBlockState(cursor.below(3)).getBlock() instanceof PollenBlock) {
                redstoneLayerStart = cursor.immutable();
                break;
            }
        }
        if (redstoneLayerStart != null) {
            BlockPos.MutableBlockPos cursor = redstoneLayerStart.mutable();
            Set<BlockPos> visited = new ObjectOpenHashSet<>();
            int i = 0;
            ArrayList<BlockPos> electricPositions = BlockPos.betweenClosedStream(-2, 0, -2, 2, 0, 2).collect(() -> new ArrayList<>(25), (blockPos, e) -> blockPos.add(e.immutable()), ArrayList::addAll);
            ArrayList<BlockPos> redstonePositions = BlockPos.betweenClosedStream(-1, 0, -1, 1, 0, 1).collect(() -> new ArrayList<>(9), (blockPos, e) -> blockPos.add(e.immutable()), ArrayList::addAll);
            ArrayDeque<BlockPos> fallback = new ArrayDeque<>();
            while (i < iterations) {
                BlockState curState = level.getBlockState(cursor);
                RedstoneType type = curState.getValue(RedstoneLayerBlock.TYPE);
                if (!visited.contains(cursor)) {
                    BlockPos pollenPos = cursor.offset(0, -3, 0);
                    if (level.getBlockState(pollenPos).getBlock() instanceof PollenBlock) {
                        for (int i1 = 0; i1 < 3; i1++) CollectorItem.breakPollen(level, player, pollenPos, BreakSource.REPEATER);
                        Vec3 particlePos = Vec3.atBottomCenterOf(pollenPos);
                        level.sendParticles((switch (type) {
                            case REDSTONE, CRYSTAL_REDSTONE -> ModParticles.REPEATER;
                            case ELECTRIC, CRYSTALLIZED_ELECTRIC -> ModParticles.ELECTRIC_REPEATER;
                        }), true, true, particlePos.x, particlePos.y, particlePos.z, 1, 0, 0, 0, 0);
                        i++;
                        visited.add(cursor.immutable());
                    }
                }
                ArrayList<BlockPos> positions = type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC ? electricPositions : redstonePositions;
                int order = level.random.nextInt(positions.size());
                int count = 0;
                for (int k = 0; k < positions.size(); k++) {
                    BlockPos relPos = cursor.offset(positions.get((k + order) % positions.size()));
                    if (!visited.contains(relPos)) {
                        BlockState relState = level.getBlockState(relPos);
                        if (relState.is(ModBlocks.REDSTONE_LAYER)) {
                            BlockPos pollenPos = relPos.below(3);
                            if (level.getBlockState(pollenPos).getBlock() instanceof PollenBlock) {
                                if (count <= 0) cursor.set(relPos);
                                else if (count > 1) break;
                                count++;
                                fallback.addFirst(cursor.immutable());
                            }
                        }
                    }
                }
                if (count <= 0) {
                    BlockPos fallbackPos = fallback.pollLast();
                    if (fallbackPos == null) break;
                    cursor.set(fallbackPos);
                }
            }
        }
    }

    public static final PollenModification[] BOMB_PATTERN = PatternUtils.readModificationPattern(new BlockPos(1, 0, 1),
            " |2| ",
            "2|2|2",
            " |2| "
    );
    public static final PollenModification[] MEGABOMB_PATTERN = PatternUtils.readModificationPattern(new BlockPos(2, 0, 2),
            " | |1| | ",
            " |1|2|1| ",
            "1|2|2|2|1",
            " |1|2|1| ",
            " | |1| | "
    );
    public static final PollenModification[] ULTIMATE_BOMB_PATTERN = PatternUtils.readModificationPattern(new BlockPos(2, 0, 2),
            "2|2|3|2|2",
            "2|3|3|3|2",
            "3|3|3|3|3",
            "2|3|3|3|2",
            "2|2|3|2|2"
    );

    public static void basicBombBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        float bombMultiplier = 0;
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(new BoomParticleOptions(1.0F),
                    blockPos.getX() + 0.5, blockPos.getY() + 1.25, blockPos.getZ() + 0.5,
                    1, 0, 0, 0, 1);
            if (player.hasEffect(ModMobEffects.BOMB_BOOST)) {
                if (level.getRandom().nextFloat() <= (0.1F * (player.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1)))
                    bombMultiplier = 0F;
                else
                    bombMultiplier = 1F;
            }
            int i = 1;
            while (i <= (1 + bombMultiplier)) {
                for (PollenModification destroyPos : BOMB_PATTERN) {
                    BlockPos offset = destroyPos.pos();
                    int layers = destroyPos.layers();
                    cursor.setWithOffset(blockPos, offset);
                    for (int b = 0; b < layers; b++) CollectorItem.breakPollen(serverLevel, player, cursor, BreakSource.BOMB);
//                    spawnBombParticle(serverLevel, cursor.above());
                }
                cursor.set(blockPos);
                i++;
            }
        }
    }

    public static void oneBlockBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();

        float bombMultiplier = 0;
        if (level instanceof ServerLevel serverLevel) {
            if (player.hasEffect(ModMobEffects.BOMB_BOOST)) {
                if (level.getRandom().nextFloat() <= (0.1F * (player.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1)))
                    bombMultiplier = 0F;
                else
                    bombMultiplier = 1F;
            }
            int i = 1;
            while (i <= (1 + bombMultiplier)) {
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
//                spawnBombParticle(serverLevel, cursor.above());
                i++;
            }
        }
    }

    public static void advancedBombBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        float bombMultiplier = 0;
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(new BoomParticleOptions(1.5F),
                    blockPos.getX() + 0.5, blockPos.getY() + 1.25, blockPos.getZ() + 0.5,
                    1, 0, 0, 0, 1);
            if (player.hasEffect(ModMobEffects.BOMB_BOOST)) {
                if (level.getRandom().nextFloat() <= (0.1F * (player.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1)))
                    bombMultiplier = 0F;
                else
                    bombMultiplier = 1F;
            }
            int i = 1;
            while (i <= (1 + bombMultiplier)) {
                for (PollenModification destroyPos : MEGABOMB_PATTERN) {
                    BlockPos offset = destroyPos.pos();
                    int layers = destroyPos.layers();
                    cursor.setWithOffset(blockPos, offset);
                    for (int b = 0; b < layers; b++) CollectorItem.breakPollen(serverLevel, player, cursor, BreakSource.BOMB);
//                    spawnBombParticle(serverLevel, cursor.above());
                }
                cursor.set(blockPos);
                i++;
            }
        }
    }

    public static void ultimateBombBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        float bombMultiplier = 0;
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(new BoomParticleOptions(2.0F),
                    blockPos.getX() + 0.5, blockPos.getY() + 1.25, blockPos.getZ() + 0.5,
                    1, 0, 0, 0, 1);
            if (player.hasEffect(ModMobEffects.BOMB_BOOST)) {
                if (level.getRandom().nextFloat() <= (0.1F * (player.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1)))
                    bombMultiplier = 0F;
                else
                    bombMultiplier = 1F;
            }
            int i = 1;
            while (i <= (1 + bombMultiplier)) {
                for (PollenModification destroyPos : ULTIMATE_BOMB_PATTERN) {
                    BlockPos offset = destroyPos.pos();
                    int layers = destroyPos.layers();
                    cursor.setWithOffset(blockPos, offset);
                    for (int b = 0; b < layers; b++) CollectorItem.breakPollen(serverLevel, player, cursor, BreakSource.BOMB);
//                    spawnBombParticle(serverLevel, cursor.above());
                }
                cursor.set(blockPos);
                i++;
            }
        }
    }

    public static void redstoneLayerBreakPollenDoohickey(Level level, Player player, BlockPos blockPos) {
        if (player instanceof ServerPlayer serverPlayer) {
            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_CHIME, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.25F, 1.5F, level.random.nextLong());
            serverPlayer.connection.send(soundPacket);
        }
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        if (level instanceof ServerLevel) {
            CollectorItem.breakPollen(level, player, cursor.below(3));
            if (player.hasEffect(ModMobEffects.POLLEN_BOOST)) {
                int amplifier = player.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier();
                if (amplifier >= 9) {
                    player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, 9, false, false, true));
                    amplifier = 8;
                }
                player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, amplifier + 1, false, false, true));
            } else
                player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, 0, false, false, true));
        }
    }

    public static void redstoneLayerBreakPollenThingamajig(Level level, Player player, BlockPos blockPos) {
        if (player instanceof ServerPlayer serverPlayer) {
            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_CHIME, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.25F, 1.5F, level.random.nextLong());
            serverPlayer.connection.send(soundPacket);
        }
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        if (level instanceof ServerLevel) {
            CollectorItem.breakPollen(level, player, cursor.below(3));
            if (player.hasEffect(ModMobEffects.POLLEN_BOOST)) {
                int amplifier = player.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier();
                if (amplifier >= 9) {
                    player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 500, 9, false, false, true));
                    amplifier = 8;
                    if (player.hasEffect(ModMobEffects.POLLEN_BOOST_PLUS)) {
                        int plusAmplifier = player.getEffect(ModMobEffects.POLLEN_BOOST_PLUS).getAmplifier();
                        if (plusAmplifier >= 9)
                            plusAmplifier = 8;
                        player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST_PLUS, 500, plusAmplifier + 1, false, false, true));
                    } else
                        player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST_PLUS, 500, 0, false, false, true));
                }
                player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 500, amplifier + 1, false, false, true));
            } else
                player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 500, 0, false, false, true));
        }
    }

    public static void spawnBombParticle(ServerLevel serverLevel, BlockPos pos) {
        serverLevel.sendParticles(ModParticles.BOMB,
                pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                5, 0.25, 0, 0.25, 1);
    }

    public static void slimeLayersSpawn(ServerLevel level, BlockPos pos, int count, boolean particles, boolean coagulated, boolean sculk) {
        if (!level.isClientSide()) {
            BlockPos.MutableBlockPos cursor = pos.mutable();
            RandomSource random = level.getRandom();
            for (int i = 0; i <= count; i++) {
                cursor.setWithOffset(pos, random.nextIntBetweenInclusive(-3, 3), 0, random.nextIntBetweenInclusive(-3, 3));
                BlockState cursorState = level.getBlockState(cursor);
                boolean spawn = false;
                if (cursorState.is(ModBlocks.SLIME_LAYER)) spawn = true;
                else {
                    if (cursorState.isAir())
                        for (int i1 = 0; i1 < 2; i1++) {
                            cursor.move(Direction.DOWN);
                            BlockState glockstate = level.getBlockState(cursor);
                            if (glockstate.getBlock() instanceof PollenBlock) {
                                cursor.move(Direction.UP);
                                if (!coagulated || level.getBlockState(cursor).is(ModBlocks.SLIME_LAYER)) spawn = true;
                                break;
                            } else if (glockstate.is(ModBlocks.SLIME_LAYER)) {
                                spawn = true;
                                break;
                            }
                        }
                    else
                        for (int i1 = 0; i1 < 2; i1++) {
                            cursor.move(Direction.UP);
                            BlockState glockstate = level.getBlockState(cursor);
                            if ((!coagulated && glockstate.isAir() && level.getBlockState(cursor.below()).getBlock() instanceof PollenBlock) || glockstate.is(ModBlocks.SLIME_LAYER)) {
                                spawn = true;
                                break;
                            }
                        }
                }
                if (spawn) {
                    BlockState glurgstate = level.getBlockState(cursor);
                    BlockState slimestate = ModBlocks.SLIME_LAYER.defaultBlockState();
                    BlockPos above = cursor.above();
                    if (!coagulated && glurgstate.isAir()) {
                        level.setBlock(cursor, slimestate, Block.UPDATE_ALL);
                        if (particles)
                            level.sendParticles(ModParticles.SLIME,
                                    above.getX() + 0.5, above.getY() - 0.25, above.getZ() + 0.5,
                                    10, 0.25, 0, 0.25, 1);
                    } else if (glurgstate.is(ModBlocks.SLIME_LAYER)) {
                        level.setBlock(cursor, slimestate.setValue(SlimeLayerBlock.HEIGHT, coagulated ? glurgstate.getValue(SlimeLayerBlock.HEIGHT) : Math.min(glurgstate.getValue(SlimeLayerBlock.HEIGHT) + 1, SlimeLayerBlock.HEIGHT.max)).setValue(SlimeLayerBlock.TYPE, coagulated && !sculk ? SlimeType.COAGULATED : glurgstate.getValue(SlimeLayerBlock.TYPE)).setValue(SlimeLayerBlock.SCULK, sculk || glurgstate.getValue(SlimeLayerBlock.SCULK)), Block.UPDATE_ALL);
                        if (particles)
                            level.sendParticles(ModParticles.SLIME,
                                    above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                                    10, 0.25, 0, 0.25, 1);
                    }
                }
            }
        }
    }

    private static void turnToCrystal(ServerLevel level, BlockPos pos) {
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                BlockPos newPos = pos.mutable().setX(pos.getX() + x).setZ(pos.getZ() + z);
                BlockState state = level.getBlockState(newPos);
                if (state.is(ModBlocks.REDSTONE_LAYER)) {
                    if (state.getValue(RedstoneLayerBlock.TYPE) == RedstoneType.REDSTONE)
                        level.setBlock(newPos, ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, RedstoneType.CRYSTAL_REDSTONE), Block.UPDATE_ALL);
                    if (state.getValue(RedstoneLayerBlock.TYPE) == RedstoneType.ELECTRIC)
                        level.setBlock(newPos, ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, RedstoneType.CRYSTALLIZED_ELECTRIC), Block.UPDATE_ALL);
                }
            }
        }
    }
}
