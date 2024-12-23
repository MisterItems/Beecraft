package net.misteritems.beecraft.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.ticks.TickPriority;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.item.BonusType;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.item.custom.CollectorItem;
import net.misteritems.beecraft.item.custom.TalismanItem;
import net.misteritems.beecraft.particle.ModParticles;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class TokenBlock extends Block {
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 1, 16);

    /*
    1bomb, 2boost, 3slimedrop, 4redstone, 5speed, 6lesserinstant, 7repeater, 8bombboost, 9coagulateddrop, 10megabomb, 11electric, 12comparator, 13bombclone,
    14gunpowderful, 15haste, 16crystal
     */
    public TokenBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, 1));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE);
    }

    @NotNull
    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return collisionContext.isHoldingItem(Items.DEBUG_STICK) ? Shapes.block() : Shapes.empty();
    }

    @Override
    protected void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        if (entity instanceof ServerPlayer serverPlayer) {
            level.removeBlock(blockPos, true);

            int tokenType = blockState.getValue(TYPE);

            int type = tokenType;
            ClientboundSoundPacket soundPacket = switch (type) {
                default ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_BASS, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 2 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_CHIME, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 3, 9 ->
                        new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SLIME_BLOCK_BREAK), SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 4 ->
                        new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.REDSTONE_TORCH_BURNOUT), SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 5 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_BELL, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 6 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_COW_BELL, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 7 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_HARP, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 8 ->
                        new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIRECHARGE_USE), SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 1, level.random.nextLong());
                case 10 ->
                        new ClientboundSoundPacket(SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.35F, 0.75F, level.random.nextLong());
                case 11 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_HAT, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.35F, 1F, level.random.nextLong());
                case 12 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_PLING, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.35F, 1.2F, level.random.nextLong());
                case 13 ->
                        new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SOUL_SAND_BREAK), SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.5F, 0.65F, level.random.nextLong());
                case 14 ->
                        new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SAND_BREAK), SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.8F, 1F, level.random.nextLong());
                case 15 ->
                        new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_FLUTE, SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 0.45F, 1F, level.random.nextLong());
                case 16 ->
                        new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.AMETHYST_BLOCK_BREAK), SoundSource.PLAYERS, entity.getX(), entity.getY(), entity.getZ(), 1F, 1F, level.random.nextLong());

            };
            serverPlayer.connection.send(soundPacket);


            int tokenDoMultiplier = 1;

            /////////////////////////armor
            for (ItemStack itemStack : serverPlayer.getArmorAndBodyArmorSlots()) {
                if (itemStack.is(ModItems.POLLEN_LEGGINGS) && level.getRandom().nextFloat() <= 0.05F)
                    tokenDoMultiplier++;
                if (itemStack.is(ModItems.GOLDEN_HONEY_LEGGINGS) && level.getRandom().nextFloat() <= 0.10F)
                    tokenDoMultiplier++;
                if (itemStack.is(ModItems.PLATINUM_HONEY_LEGGINGS) && level.getRandom().nextFloat() <= 0.17F)
                    tokenDoMultiplier++;
            }
            ///////////////////////
            if (entity instanceof ServerPlayer player) {
                for (ItemStack item : player.getInventory().items) {

                    if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK2) && level.getRandom().nextFloat() <= 0.05F)
                        tokenDoMultiplier++;
                    if (item.is(ModItems.MAD_SCIENTIST_TALISMAN_MK3) && level.getRandom().nextFloat() <= 0.10F)
                        tokenDoMultiplier++;


                    //TALISMANS
                    if (item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> zooge = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;
                        for (BonusType type2 : zooge) {
                            float jerry = level.getRandom().nextFloat();
                            float chance = type2.chances[tier];
                            switch (type2) {
                                case DOUBLE_TOKEN -> {
                                    if (jerry < chance)
                                        tokenDoMultiplier++;
                                }
                            }
                        }
                        break;
                    }
                }
            }

            if (serverPlayer.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && level.getRandom().nextFloat() <= 0.2F)
                tokenDoMultiplier++;
            if (!serverPlayer.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && serverPlayer.hasEffect(ModMobEffects.EVIL_MIX) && level.getRandom().nextFloat() <= 0.1F)
                tokenDoMultiplier++;


            int redstoneTokenBonus = 1;
            if (serverPlayer.hasEffect(ModMobEffects.OVERCLOCKED)) {
                redstoneTokenBonus = 2;
                ClientboundSoundPacket overclockedSoundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.LEVER_CLICK), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.5F, 1, level.random.nextLong());
                serverPlayer.connection.send(overclockedSoundPacket);
            }
            if (serverPlayer.hasEffect(ModMobEffects.COMPARING))
                if (((serverPlayer.getEffect(ModMobEffects.COMPARING).getAmplifier() + 1) * 0.05) >= level.getRandom().nextFloat()) {
                    redstoneTokenBonus++;
                    ClientboundSoundPacket overclockedSoundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.LEVER_CLICK), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.5F, 1, level.random.nextLong());
                    serverPlayer.connection.send(overclockedSoundPacket);
                }


            int i = 1;
            while (i <= tokenDoMultiplier) {
                i++;
                //REDSTONE TOKENS
                int i1 = 1;
                while (i1 <= redstoneTokenBonus) {
                    i1++;

                    if (i1 > 2) {
                        ClientboundSoundPacket overclockedSoundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BELL_BLOCK), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.5F, 1.7F, level.random.nextLong());
                        serverPlayer.connection.send(overclockedSoundPacket);
                    }

                    //redstone
                    if (tokenType == 4) {
                        redstoneLayersSpawn(level, serverPlayer, "redstone");
                    }
                    //repeater
                    if (tokenType == 7) {
                        repeaterTokenBreak(level, serverPlayer, blockPos, blockState);
                    }
                    //electric
                    if (tokenType == 11) {
                        redstoneLayersSpawn(level, serverPlayer, "electric");
                    }
                    //comparator
                    if (tokenType == 12) {
                        if (serverPlayer.hasEffect(ModMobEffects.COMPARING)) {
                            int amplifier = serverPlayer.getEffect(ModMobEffects.COMPARING).getAmplifier();
                            if (amplifier >= 4)
                                amplifier = 3;
                            serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.COMPARING, 300, amplifier + 1, false, false, true));
                        } else
                            serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.COMPARING, 300, 0, false, false, true));
                    }
                }

                //bomb
                if (tokenType == 1) {
                    if (serverPlayer.hasEffect(ModMobEffects.GUNPOWDERFUL)) {
                        advancedBombBreakPollen(level, serverPlayer, blockPos.below());
                    } else {
                        basicBombBreakPollen(level, serverPlayer, blockPos.below());
                    }
                    if (serverPlayer.getMainHandItem().is(ModItems.EXPLOSCYTHE) && level.getRandom().nextFloat() <= 0.25F) {
                        level.setBlock(blockPos.above(), ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, 13), Block.UPDATE_ALL);
                    }
                }
                //boost
                if (tokenType == 2) {
                    if (serverPlayer.hasEffect(ModMobEffects.POLLEN_BOOST)) {
                        int amplifier = serverPlayer.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier();
                        if (amplifier >= 4)
                            amplifier = 3;
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, amplifier + 1, false, false, true));
                    } else
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, 0, false, false, true));
                }
                //slimedrop
                if (tokenType == 3) {
                    slimeLayersSpawn(level, serverPlayer, 1);
                }
                //speed
                if (tokenType == 5) {
                    if (serverPlayer.hasEffect(MobEffects.MOVEMENT_SPEED)) {
                        int amplifier = serverPlayer.getEffect(MobEffects.MOVEMENT_SPEED).getAmplifier();
                        if (amplifier >= 4)
                            amplifier = 3;
                        serverPlayer.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, amplifier + 1, false, false, true));
                    } else
                        serverPlayer.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0, false, false, true));
                }
                //lesser instant
                if (tokenType == 6) {
                    if (serverPlayer.hasEffect(ModMobEffects.LESSER_INSTANT_CONVERSION)) {
                        int amplifier = serverPlayer.getEffect(ModMobEffects.LESSER_INSTANT_CONVERSION).getAmplifier();
                        if (amplifier >= 4)
                            amplifier = 3;
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.LESSER_INSTANT_CONVERSION, 300, amplifier + 1, false, false, true));
                    } else
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.LESSER_INSTANT_CONVERSION, 300, 0, false, false, true));
                }
                //bombboost
                if (tokenType == 8) {
                    if (serverPlayer.hasEffect(ModMobEffects.BOMB_BOOST)) {
                        int amplifier = serverPlayer.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier();
                        if (amplifier >= 4)
                            amplifier = 3;
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, amplifier + 1, false, false, true));
                    } else
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.BOMB_BOOST, 300, 0, false, false, true));
                }
                //coagulateddrop
                if (tokenType == 9) {
                    slimeLayersSpawn(level, serverPlayer, 2);
                }
                //megabomb
                if (tokenType == 10) {
                    advancedBombBreakPollen(level, serverPlayer, blockPos.below());
                    if (serverPlayer.getMainHandItem().is(ModItems.EXPLOSCYTHE) && level.getRandom().nextFloat() <= 0.25F) {
                        level.setBlock(blockPos.above(), ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, 13), Block.UPDATE_ALL);
                    }
                }
                //bombclone
                if (tokenType == 13) {
                    basicBombBreakPollen(level, serverPlayer, blockPos.below(2));
                }
                //gunpowderful
                if (tokenType == 14) {
                    if (!serverPlayer.hasEffect(ModMobEffects.GUNPOWDERFUL)) {
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.GUNPOWDERFUL, 60, 0, false, false, true));
                    } else {
                        serverPlayer.addEffect(new MobEffectInstance(ModMobEffects.GUNPOWDERFUL, (60 + serverPlayer.getEffect(ModMobEffects.GUNPOWDERFUL).getDuration()), 0, false, false, true));
                    }
                }
                //haste
                if (tokenType == 15) {
                    serverPlayer.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 300, 4, false, false, true));
                }
                //crystal
                if (tokenType == 16) {
                    turnToCrystal(level, serverPlayer, blockPos.above(2), blockState);
                }
            }
        }
        super.entityInside(blockState, level, blockPos, entity);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        level.scheduleTick(pos, ModBlocks.TOKEN, 2400, TickPriority.EXTREMELY_HIGH);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.tick(state, level, pos, random);
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
    }

    //METHODS YAY AUTISM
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
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left, 2);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 2);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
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
                CollectorItem.breakPollen(level, player, cursor);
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
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left, 2);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 2);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up);
                cursor.move(left);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(right, 4);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(up, 2);
                cursor.move(left, 2);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());

                cursor.move(down, 4);
                CollectorItem.breakPollen(level, player, cursor);
                CollectorItem.breakPollen(level, player, cursor);
                spawnBombParticle(serverLevel, cursor.above());
                i++;
            }
        }
    }

    public static void redstoneLayerBreakPollen(Level level, Player player, BlockPos blockPos) {
        if (player instanceof ServerPlayer serverPlayer) {
            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_CHIME, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.25F, 1.5F, level.random.nextLong());
            serverPlayer.connection.send(soundPacket);
        }
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        if (level instanceof ServerLevel serverLevel) {
            CollectorItem.breakPollen(level, player, cursor.below(3));
            if (player.hasEffect(ModMobEffects.POLLEN_BOOST)) {
                int amplifier = player.getEffect(ModMobEffects.POLLEN_BOOST).getAmplifier();
                if (amplifier >= 4)
                    amplifier = 3;
                player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, amplifier + 1, false, false, true));
            } else
                player.addEffect(new MobEffectInstance(ModMobEffects.POLLEN_BOOST, 300, 0, false, false, true));
        }
    }

    private static void spawnBombParticle(ServerLevel serverLevel, BlockPos above) {
        serverLevel.sendParticles(ModParticles.BOMB,
                above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                10, 0.25, 0, 0.25, 1);
    }

    public static void slimeLayersSpawn(Level level, ServerPlayer serverPlayer, int type) {
        if (!level.isClientSide) {
            BlockPos pos = serverPlayer.blockPosition();
            BlockPos.MutableBlockPos cursor = pos.mutable();
            RandomSource random = level.getRandom();
            for (int i = 0; i <= 10; i++) {
                cursor.setX(pos.getX() + random.nextIntBetweenInclusive(-3, 3));
                cursor.setY(pos.getY());
                cursor.setZ(pos.getZ() + random.nextIntBetweenInclusive(-3, 3));

                BlockState cursorState = level.getBlockState(cursor);
                boolean spawn = false;
                if (cursorState.isAir())
                    for (int i1 = 0; i1 < 2; i1++) {
                        cursor.move(Direction.DOWN);
                        BlockState glockstate = level.getBlockState(cursor);

                        if (glockstate.is(ModBlocks.SLIME_LAYER)) {
                            spawn = true;
                            break;
                        }
                        if (glockstate.is(ModBlocks.POLLEN)) {
                            cursor.move(Direction.UP);
                            spawn = true;
                            break;
                        }
                    }
                else
                    for (int i1 = 0; i1 < 2; i1++) {
                        cursor.move(Direction.UP);
                        BlockState glockstate = level.getBlockState(cursor);
                        if ((glockstate.isAir() && level.getBlockState(cursor.below()).is(ModBlocks.POLLEN)) || glockstate.is(ModBlocks.SLIME_LAYER)) {
                            spawn = true;
                            break;
                        }
                    }
                if (spawn) {
                    BlockState glurgstate = level.getBlockState(cursor);
                    BlockState slimestate = ModBlocks.SLIME_LAYER.defaultBlockState().setValue(SlimeLayerBlock.TYPE, type);
                    if (glurgstate.isAir())
                        level.setBlock(cursor, slimestate, Block.UPDATE_ALL);
                    else if (glurgstate.is(ModBlocks.SLIME_LAYER))
                        level.setBlock(cursor, slimestate.setValue(SlimeLayerBlock.HEIGHT, Math.min(glurgstate.getValue(SlimeLayerBlock.HEIGHT) + 1, SlimeLayerBlock.HEIGHT.max)), Block.UPDATE_ALL);
                }
            }
        }
    }

    private static void redstoneLayersSpawn(Level level, ServerPlayer serverPlayer, String type) {
        if (!level.isClientSide) {
            BlockPos.MutableBlockPos pos = serverPlayer.blockPosition().mutable();
            RandomSource random = level.getRandom();
            BlockPos.MutableBlockPos usedPos = pos;
            pos.setY(pos.getY() + 3);

            int i = 0;
            int max = 6;
            if (Objects.equals(type, "electric"))
                max -= 3;
            while (i <= max) {
                usedPos.setX(pos.getX() + random.nextIntBetweenInclusive(-1, 1));
                usedPos.setZ(pos.getZ() + random.nextIntBetweenInclusive(-1, 1));
                BlockState glockstate = level.getBlockState(usedPos);
                if (glockstate.isAir()) {
                    if (Objects.equals(type, "redstone"))
                        level.setBlock(usedPos, ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, 1), Block.UPDATE_ALL);
                    else
                        level.setBlock(usedPos, ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, 2), Block.UPDATE_ALL);
                    level.scheduleTick(pos, ModBlocks.REDSTONE_LAYER, 400);
                }
                i++;
            }
        }
    }

    public static final BlockPos[] REPEATER_SCAN_OFFSETS = new BlockPos[]{BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};
    public static final BlockPos[] REPEATER_FILL_OFFSETS = new BlockPos[]{BlockPos.ZERO, new BlockPos(1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(1, 0, 1), new BlockPos(-1, 0, 0), new BlockPos(0, 0, -1), new BlockPos(-1, 0, -1), new BlockPos(-1, 0, 1), new BlockPos(1, 0, -1)};

    public static void repeaterTokenFill(Level level, Player player, BlockPos.MutableBlockPos cursor, BlockState blockState, HashSet<BlockPos> hashy, BlockPos blockPos, ThreadLocal<Integer> recursion) {
        for (BlockPos offset : REPEATER_FILL_OFFSETS) {
            cursor.set(blockPos.offset(offset));
            if (!hashy.contains(cursor) && level.getBlockState(cursor).is(ModBlocks.REDSTONE_LAYER)) {
                hashy.add(cursor.immutable());
                BlockPos.MutableBlockPos scanCursor = cursor.mutable();
                for (int i = 0; i < 8; i++) {
                    scanCursor.move(Direction.DOWN);
                    blockState = level.getBlockState(scanCursor);
                    if (blockState.is(ModBlocks.POLLEN)) {
                        if (level instanceof ServerLevel serverLevel)
                            spawnRedstoneParticle(serverLevel, blockPos.below(2));
                        CollectorItem.redstoneAbilityBreakPollen(level, player, scanCursor);
                        CollectorItem.redstoneAbilityBreakPollen(level, player, scanCursor);
                        CollectorItem.redstoneAbilityBreakPollen(level, player, scanCursor);
                        break;
                    }
                }
                if (recursion.get() > 0) {
                    recursion.set(recursion.get() - 1);
                    repeaterTokenFill(level, player, cursor, blockState, hashy, cursor.immutable(), recursion);

                }
            }
        }
    }

    public static void repeaterTokenBreak(Level level, Player player, BlockPos blockPos, BlockState blockState) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        l1:
        for (BlockPos offset : REPEATER_SCAN_OFFSETS) {
            cursor.set(blockPos.offset(offset));
            for (int i = 0; i < 8; i++) {
                cursor.move(Direction.UP);
                blockState = level.getBlockState(cursor);
                if (blockState.is(ModBlocks.REDSTONE_LAYER)) {
                    break l1;
                }
            }
        }
        if (blockState.is(ModBlocks.REDSTONE_LAYER)) {
            HashSet<BlockPos> hashy = new HashSet<>();
            ThreadLocal<Integer> recursion = ThreadLocal.withInitial(() -> 16);
            repeaterTokenFill(level, player, cursor, blockState, hashy, cursor.immutable(), recursion);
        } else {
            basicBombBreakPollen(level, player, blockPos);
        }
    }

    private static void spawnRedstoneParticle(ServerLevel serverLevel, BlockPos above) {
        serverLevel.sendParticles(ModParticles.REDSTONE,
                above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                10, 0.25, 0, 0.25, 1);
    }

    private static void turnToCrystal(Level level, Player player, BlockPos pos, BlockState state) {
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                BlockPos newPos = pos.mutable().setX(pos.getX() + x).setZ(pos.getZ() + z);
                state = level.getBlockState(newPos);
                if (state.is(ModBlocks.REDSTONE_LAYER)) {
                    if (state.getValue(RedstoneLayerBlock.TYPE) == 1)
                        level.setBlock(newPos, ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, 3), Block.UPDATE_ALL);
                    if (state.getValue(RedstoneLayerBlock.TYPE) == 2)
                        level.setBlock(newPos, ModBlocks.REDSTONE_LAYER.defaultBlockState().setValue(RedstoneLayerBlock.TYPE, 4), Block.UPDATE_ALL);
                }
            }
        }
    }
}

