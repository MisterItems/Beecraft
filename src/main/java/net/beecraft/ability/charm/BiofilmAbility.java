package net.beecraft.ability.charm;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.beecraft.ability.BeecraftAbilities;
import net.beecraft.ability.BeecraftAbility;
import net.beecraft.ability.BeecraftAbilityType;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.TokenType;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.block.custom.SlimeLayerBlock;
import net.beecraft.block.entity.custom.DenseSlimeBlockEntity;
import net.beecraft.particle.type.SlimeSuckParticleOptions;
import net.beecraft.sound.ModSounds;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Set;

public class BiofilmAbility extends BeecraftAbility {
    public static final MapCodec<BiofilmAbility> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            EntityReference.<Player>codec().fieldOf("owner").forGetter(ability -> ability.playerRef),
            BlockPos.CODEC.fieldOf("start_pos").forGetter(ability -> ability.startPos),
            Codec.INT.fieldOf("duration").forGetter(ability -> ability.duration),
            Codec.INT.fieldOf("time").forGetter(ability -> ability.time),
            BlockPos.CODEC.listOf().fieldOf("flood").forGetter(ability -> ability.flood.stream().toList()),
            BlockPos.CODEC.listOf().fieldOf("visited").forGetter(ability -> ability.visited.stream().toList()),
            SlimeLayerBlock.HoneyAndWads.CODEC.fieldOf("total_drops").forGetter(ability -> ability.totalDrops)
    ).apply(instance, (owner, pos, duration, time, flood, visited, totalHoney) -> {
        BiofilmAbility ability = new BiofilmAbility(owner, pos, duration);
        ability.time = time;
        ability.flood.addAll(flood);
        ability.totalDrops = totalHoney;
        return ability;
    }));

    public final EntityReference<Player> playerRef;
    public BlockPos startPos;
    public final int duration;
    public int time;
    private final ArrayDeque<BlockPos> flood = new ArrayDeque<>();
    private final Set<BlockPos> visited = new ObjectOpenHashSet<>();
    public SlimeLayerBlock.HoneyAndWads totalDrops = new SlimeLayerBlock.HoneyAndWads(0, 0, 0, 0);

    public BiofilmAbility(EntityReference<Player> playerRef, BlockPos playerPos, int duration) {
        this.playerRef = playerRef;
        this.startPos = playerPos;
        this.duration = duration;
    }

    @Override
    public void start(ServerLevel level) {
        Player player = playerRef.getEntity(level, Player.class);
        if (player != null) level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.BIOFILM_NUCLEOTIDE_ACTIVATE), SoundSource.PLAYERS, 1.0F, 1.0F, level.random.nextLong());

        BlockPos found = TokenType.findFirstPollenBelow(level, startPos, 8);
        if (found == null) for (BlockPos cursor : BlockPos.betweenClosed(startPos.offset(-1, -8, -1), startPos.offset(1, 2, 1))) {
            if (level.getBlockState(cursor).getBlock() instanceof PollenBlock) {
                found = cursor;
                break;
            }
        }

        startPos = found;
        if (startPos != null) {
            flood.addFirst(startPos);
        } else time = duration;
    }

    @Override
    public void tick(ServerLevel level) {
        BlockPos aboveStart = startPos.above();
        if (!flood.isEmpty()) {
            if (level.getGameTime() % 2 == 0) {
                Player player = playerRef.getEntity(level, Player.class);
                ArrayList<BlockPos> next = new ArrayList<>();
                while (true) {
                    BlockPos cursor = flood.pollFirst();
                    if (cursor == null) break;
                    for (Direction direction : Direction.Plane.HORIZONTAL) {
                        BlockPos relPos = cursor.relative(direction);
                        BlockState relState = level.getBlockState(relPos);
                        if (relState.getBlock() instanceof PollenBlock && !visited.contains(relPos)) {
                            BlockPos above = relPos.above();
                            BlockState aboveState = level.getBlockState(above);
                            checkAndAdd(level, above, aboveState, player, aboveStart, true);
                            next.add(relPos);
                            visited.add(relPos);
                        }
                    }
                }
                flood.addAll(next);
            }
        } else {
            if (level.getGameTime() % 2 == 0) {
                Player player = playerRef.getEntity(level, Player.class);
                if (player != null) level.playSeededSound(null, player, SoundEvents.NOTE_BLOCK_BASS, SoundSource.PLAYERS, 1.0F, 1.0F, level.random.nextLong());
            }
            time++;
        }

        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ModBlocks.DENSE_SLIME.defaultBlockState()), false, false, aboveStart.getX() + 1.0 + MathUtils.randomNegPos1Float(level.random) * 0.1, aboveStart.getY() + 1.0 + MathUtils.randomNegPos1Float(level.random) * 0.1, aboveStart.getZ() + 1.0 + MathUtils.randomNegPos1Float(level.random) * 0.1, 25, 0.25, 0.25, 0.25, 0);
    }

    private void checkAndAdd(ServerLevel level, BlockPos above, BlockState aboveState, Player player, BlockPos aboveStart, boolean checkIfDoubleHeight) {
        if (aboveState.is(ModBlocks.SLIME_LAYER)) {
            if (player != null) {
                SlimeLayerBlock.HoneyAndWads drops = SlimeLayerBlock.getDrops(level, above, aboveState, player, false);
                totalDrops.honey += drops.honey * 3.0F;
                totalDrops.wads += drops.wads;
                totalDrops.fruit += drops.fruit;
                totalDrops.rareFruit += drops.rareFruit;
                level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, aboveState), false, false, above.getX() + 0.5, above.getY(), above.getZ() + 0.5, 5, 0.25, 0.25, 0.25, 1.0);
            }
            suckParticle(level, aboveStart, above, aboveState);
        } else if (aboveState.is(ModBlocks.DENSE_SLIME)) {
            if (level.getBlockEntity(above) instanceof DenseSlimeBlockEntity blockEntity) {
                if (blockEntity.owner == null || blockEntity.owner.equals(playerRef)) {
                    SlimeLayerBlock.HoneyAndWads drops = blockEntity.stored;
                    totalDrops.honey += drops.honey;
                    totalDrops.wads += drops.wads;
                    totalDrops.fruit += drops.fruit;
                    totalDrops.rareFruit += drops.rareFruit;
                    level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
                    level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, aboveState), false, false, above.getX() + 0.5, above.getY(), above.getZ() + 0.5, 5, 0.25, 0.25, 0.25, 1.0);
                }
            }
            suckParticle(level, aboveStart, above, aboveState);
            if (checkIfDoubleHeight) {
                BlockPos aboveTwo = above.above();
                checkAndAdd(level, aboveTwo, level.getBlockState(aboveTwo), player, aboveStart, false);
            }
        }
    }

    public void suckParticle(ServerLevel level, BlockPos destination, BlockPos pos, BlockState blockPos) {
        level.sendParticles(new SlimeSuckParticleOptions(new Vec3(destination.getX() + 1.0 + MathUtils.randomNegPos1Float(level.random) * 0.5, destination.getY() + 1.0 + MathUtils.randomNegPos1Float(level.random) * 0.5, destination.getZ() + 1.0 + MathUtils.randomNegPos1Float(level.random) * 0.5), duration, blockPos), false, false, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 1, 0, 0, 0, 0);
    }

    @Override
    public void end(ServerLevel level) {
        if (startPos != null && (totalDrops.honey > 0 || totalDrops.wads > 0)) {
            float frac = 1.0F / 8.0F;
            float splitHoney = totalDrops.honey * frac;
            float splitWads = totalDrops.wads * frac;
            float splitFruit = totalDrops.fruit * frac;
            float splitRareFruit = totalDrops.rareFruit * frac;
            BlockParticleOption particle = new BlockParticleOption(ParticleTypes.BLOCK, ModBlocks.DENSE_SLIME.defaultBlockState());
            Player player = playerRef.getEntity(level, Player.class);
            if (player != null) {
                level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SLIME_BLOCK_PLACE), SoundSource.PLAYERS, 1.0F, 0.75F, level.random.nextLong());
                level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.TUFF_PLACE), SoundSource.PLAYERS, 1.0F, 0.75F, level.random.nextLong());
            }
            for (BlockPos cursor : BlockPos.betweenClosed(startPos.offset(0, 1, 0), startPos.offset(1, 2, 1))) {
                level.setBlock(cursor, ModBlocks.DENSE_SLIME.defaultBlockState(), 2);
                level.sendParticles(particle, false, false, cursor.getX() + 0.5, cursor.getY() + 0.6, cursor.getZ() + 0.5, 25, 0.5, 0.5, 0.5, 1.0);
                if (level.getBlockEntity(cursor) instanceof DenseSlimeBlockEntity blockEntity) {
                    blockEntity.stored.honey = splitHoney;
                    blockEntity.stored.wads = splitWads;
                    blockEntity.stored.fruit = splitFruit;
                    blockEntity.stored.rareFruit = splitRareFruit;
                    blockEntity.owner = playerRef;
                }
            }
        }
    }

    @Override
    public boolean shouldEnd(ServerLevel level) {
        return time >= duration;
    }

    @Override
    public BeecraftAbilityType<?> type() {
        return BeecraftAbilities.BIOFILM_NUCLEOTIDE;
    }
}
