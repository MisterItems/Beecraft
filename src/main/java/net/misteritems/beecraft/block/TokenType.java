package net.misteritems.beecraft.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.misteritems.beecraft.block.custom.PollenBlock;
import net.misteritems.beecraft.block.custom.RedstoneLayerBlock;
import net.misteritems.beecraft.block.custom.SlimeLayerBlock;
import net.misteritems.beecraft.block.custom.TokenBlock;
import net.misteritems.beecraft.block.entity.custom.TokenBlockEntity;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.item.custom.CollectorItem;
import net.misteritems.beecraft.particle.ModParticles;
import net.misteritems.beecraft.util.PatternUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;

public enum TokenType implements StringRepresentable {
    BOMB("bomb", SoundEvents.NOTE_BLOCK_BASS, 0.5F, 1.0F, TokenType::bomb),
    BOOST("boost", SoundEvents.NOTE_BLOCK_CHIME, 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.POLLEN_BOOST, 300, 9)),
    SLIME("slime", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SLIME_BLOCK_BREAK), 0.5F, 1.0F, (level, pos, state, player) -> slimeLayersSpawn(level, pos, 25, false, false)),
    REDSTONE("redstone", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.REDSTONE_TORCH_BURNOUT), 0.5F, 1.0F,
            (level, pos, state, player) ->
                    layerSpawn(level, pos.above(2),
                            ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, RedstoneType.REDSTONE),
                            false
                    )),
    SPEED("speed", SoundEvents.NOTE_BLOCK_BELL, 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, MobEffects.MOVEMENT_SPEED, 300, 4)),
    LESSER_CONVERSION("lesser_conversion", SoundEvents.NOTE_BLOCK_COW_BELL, 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.LESSER_INSTANT_CONVERSION, 300, 4)),
    REPEATER("repeater", SoundEvents.NOTE_BLOCK_HARP, 0.5F, 1.0F, TokenType::repeaterTokenBreak),
    BOMB_BOOST("bomb_boost", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIRECHARGE_USE), 0.5F, 1.0F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.BOMB_BOOST, 300, 4)),
    COAGULATED_SLIME("coagulated_slime", SoundEvents.NOTE_BLOCK_HAT, 0.35F, 1F, (level, pos, state, player) -> slimeLayersSpawn(level, pos, 25, false, true)),
    MEGA_BOMB("mega_bomb", SoundEvents.GENERIC_EXPLODE, 0.35F, 2F, TokenType::megaBomb),
    ELECTRIC("electric", SoundEvents.NOTE_BLOCK_PLING, 0.35F, 1.2F, (level, pos, state, player) ->
            layerSpawn(level, pos.above(2),
                    ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, RedstoneType.ELECTRIC),
                    true
            )),
    COMPARATOR("comparator", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SOUL_SAND_BREAK), 0.5F, 0.65F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.COMPARING, 300, 4)),
    GUNPOWDERFUL("gunpowderful", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SAND_BREAK), 0.4F, 1F, (level, pos, state, player) -> durationIncreasingEffect(player, ModMobEffects.GUNPOWDERFUL, 60, 60)),
    HASTE("haste", SoundEvents.NOTE_BLOCK_FLUTE, 0.45F, 1F, (level, pos, state, player) -> effect(player, MobEffects.DIG_SPEED, 300, 4)),
    CRYSTAL("crystal", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.AMETHYST_BLOCK_BREAK), 1F, 1F, (level, pos, state, player) -> turnToCrystal(level, pos.above(2))),
    CRIT_CHANCE("crit_chance", SoundEvents.NOTE_BLOCK_SNARE, 1F, 1F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.CRIT_CHANCE, 300, 4)),
    ATOMIC("atomic", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), 0.5F, 1.0F, (level, pos, state, player) ->
            atomicLayers(level, pos.above(),
                    ModBlocks.ATOMIC_LAYER.defaultBlockState()
            )),
    BOMB_CHAIN("bomb_chain", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.CHAIN_PLACE), 0.5F, 1.0F, (level, pos, state, player) -> scalingDurationIncreasingEffect(player, ModMobEffects.BOMB_CHAIN, 200, 40, 9)),
    OOZED("oozed", BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SLIME_HURT), 0.65F, 1.5F, (level, pos, state, player) -> scalingEffect(player, ModMobEffects.OOZED, 300, 4)),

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

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }

    @FunctionalInterface
    public interface TokenPickup {
        void pickup(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player);
    }

    public static void bomb(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player) {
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
                    aboveBlockEntity.ownerUUID = player.getUUID();
            }
        }
        if (player.getMainHandItem().is(ModItems.EXPLOSCYTHE_EX) && level.getRandom().nextFloat() <= 0.25F) {
            BlockPos above = pos.above();
            level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, BOMB), Block.UPDATE_ALL);
            if (level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                aboveBlockEntity.ownerUUID = player.getUUID();
        }
    }

    public static void megaBomb(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player) {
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
            level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, MEGA_BOMB), Block.UPDATE_ALL);
            if (level.getBlockEntity(pos) instanceof TokenBlockEntity blockEntity && level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                aboveBlockEntity.ownerUUID = blockEntity.ownerUUID;
        }
        if (player.getMainHandItem().is(ModItems.EXPLOSCYTHE_EX) && level.getRandom().nextFloat() <= 0.25F) {
            BlockPos above = pos.above();
            level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, MEGA_BOMB), Block.UPDATE_ALL);
            if (level.getBlockEntity(pos) instanceof TokenBlockEntity blockEntity && level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                aboveBlockEntity.ownerUUID = blockEntity.ownerUUID;
        }
    }

    @Nullable
    public static BlockPos findFirstPollenBelow(ServerLevel level, BlockPos pos, int searchDepth) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        BlockPos found = null;
        for (int i = 0; i < searchDepth; i++) {
            BlockState current = level.getBlockState(cursor);
            if (current.is(ModBlocks.POLLEN)) {
                found = cursor.immutable();
                break;
            }
            cursor.move(Direction.DOWN);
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

    public static void repeaterTokenFill(Level level, Player player, BlockState blockState, HashSet<BlockPos> hashy, BlockPos blockPos, ThreadLocal<Integer> recursion) {
        var type = blockState.getValue(RedstoneLayerBlock.TYPE);
        var zerg = type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC
                ? BlockPos.betweenClosed(blockPos.offset(-2, 0, -2), blockPos.offset(2, 0, 2))
                : BlockPos.betweenClosed(blockPos.offset(-1, 0, -1), blockPos.offset(1, 0, 1));
        for (BlockPos cursor : zerg) {
            if (!hashy.contains(cursor) && level.getBlockState(cursor).is(ModBlocks.REDSTONE_LAYER)) {
                hashy.add(cursor.immutable());
                BlockPos.MutableBlockPos scanCursor = cursor.mutable();
                for (int i = 0; i < 8; i++) {
                    scanCursor.move(Direction.DOWN);
                    if (level.getBlockState(scanCursor).is(ModBlocks.POLLEN)) {
                        if (level instanceof ServerLevel serverLevel)
                            spawnRedstoneParticle(serverLevel, blockPos.below(2));
                        for (int i1 = 0; i1 < 3; i1++) CollectorItem.redstoneAbilityBreakPollen(level, player, scanCursor);
                        break;
                    }
                }
                if (recursion.get() > 0) {
                    recursion.set(recursion.get() - 1);
                    repeaterTokenFill(level, player, blockState, hashy, cursor.immutable(), recursion);
                }
            }
        }
    }

    public static void repeaterTokenBreak(ServerLevel level, BlockPos blockPos, BlockState blockState, ServerPlayer player) {
        BlockPos pos = null;
        for (BlockPos cursor : BlockPos.betweenClosed(blockPos.offset(-1, 0, -1), blockPos.offset(1, 8, 1))) {
            blockState = level.getBlockState(cursor);
            if (blockState.is(ModBlocks.REDSTONE_LAYER)) {
                pos = cursor.immutable();
                break;
            }
        }
        if (pos != null && blockState.is(ModBlocks.REDSTONE_LAYER)) {
            HashSet<BlockPos> hashy = new HashSet<>();
            ThreadLocal<Integer> recursion = ThreadLocal.withInitial(() -> 24);
            repeaterTokenFill(level, player, blockState, hashy, pos, recursion);
        }
    }

    private static void spawnRedstoneParticle(ServerLevel serverLevel, BlockPos above) {
        serverLevel.sendParticles(ModParticles.REDSTONE,
                above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                5, 0.25, 0, 0.25, 1);
    }

    public static void basicBombBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        Direction up = player.getDirection();
        Direction right = up.getClockWise();
        Direction left = up.getCounterClockWise();
        Direction down = right.getClockWise();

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
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left, 2);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 2);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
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
                spawnBombParticle(serverLevel, cursor.above());
                i++;
            }
        }
    }

    public static void advancedBombBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        Direction up = player.getDirection();
        Direction right = up.getClockWise();
        Direction left = up.getCounterClockWise();
        Direction down = right.getClockWise();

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
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left, 2);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 2);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right, 4);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up, 2);
                cursor.move(left, 2);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 4);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());
                i++;
            }
        }
    }

    public static void ultimateBombBreakPollen(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        Direction up = player.getDirection();
        Direction right = up.getClockWise();
        Direction left = up.getCounterClockWise();
        Direction down = right.getClockWise();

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
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left, 3);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 3);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                CollectorItem.breakPollen(level, player, cursor, BreakSource.BOMB);
                spawnBombParticle(serverLevel, cursor.above());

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

    public static void spawnBombParticle(ServerLevel serverLevel, BlockPos above) {
        serverLevel.sendParticles(ModParticles.BOMB,
                above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                5, 0.25, 0, 0.25, 1);
    }

    public static void slimeLayersSpawn(ServerLevel level, BlockPos pos, int count, boolean particles, boolean coagulated) {
        if (!level.isClientSide) {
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
                            if (glockstate.is(ModBlocks.POLLEN)) {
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
                            if ((!coagulated && glockstate.isAir() && level.getBlockState(cursor.below()).is(ModBlocks.POLLEN)) || glockstate.is(ModBlocks.SLIME_LAYER)) {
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
                        level.setBlock(cursor, slimestate.setValue(SlimeLayerBlock.HEIGHT, coagulated ? glurgstate.getValue(SlimeLayerBlock.HEIGHT) : Math.min(glurgstate.getValue(SlimeLayerBlock.HEIGHT) + 1, SlimeLayerBlock.HEIGHT.max)).setValue(SlimeLayerBlock.TYPE, coagulated ? SlimeType.COAGULATED : glurgstate.getValue(SlimeLayerBlock.TYPE)), Block.UPDATE_ALL);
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

    public static void growFlowers(ServerLevel level, BlockPos pos) {
        for (BlockPos cursor : BlockPos.betweenClosed(pos.offset(-2, 0, -2), pos.offset(2, 0, 2))) {
            BlockState state = level.getBlockState(cursor);
            if (state.is(ModBlocks.POLLEN))
                level.setBlock(cursor, state.setValue(PollenBlock.HEIGHT, Math.max(state.getValue(PollenBlock.HEIGHT) - 5, PollenBlock.HEIGHT.min)), 3);
        }
    }
}
