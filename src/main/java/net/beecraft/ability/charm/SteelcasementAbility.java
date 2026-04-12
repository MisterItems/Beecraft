package net.beecraft.ability.charm;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.ability.BeecraftAbilities;
import net.beecraft.ability.BeecraftAbility;
import net.beecraft.ability.BeecraftAbilityType;
import net.beecraft.block.PollenModifier;
import net.beecraft.block.TokenType;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.sound.ModSounds;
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

import java.util.ArrayDeque;
import java.util.ArrayList;

public class SteelcasementAbility extends BeecraftAbility {
    public static final MapCodec<SteelcasementAbility> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            EntityReference.<Player>codec().fieldOf("owner").forGetter(ability -> ability.playerRef),
            BlockPos.CODEC.fieldOf("start_pos").forGetter(ability -> ability.startPos),
            Codec.INT.fieldOf("duration").forGetter(ability -> ability.duration),
            Codec.INT.fieldOf("time").forGetter(ability -> ability.time),
            BlockPos.CODEC.listOf().fieldOf("flood").forGetter(ability -> ability.flood.stream().toList())
    ).apply(instance, (owner, pos, duration, time, flood) -> {
        SteelcasementAbility ability = new SteelcasementAbility(owner, pos, duration);
        ability.time = time;
        ability.flood.addAll(flood);
        return ability;
    }));

    public final EntityReference<Player> playerRef;
    public BlockPos startPos;
    public final int duration;
    public int time;
    private final ArrayDeque<BlockPos> flood = new ArrayDeque<>();

    public SteelcasementAbility(EntityReference<Player> playerRef, BlockPos playerPos, int duration) {
        this.playerRef = playerRef;
        this.startPos = playerPos;
        this.duration = duration;
    }

    @Override
    public void start(ServerLevel level) {
        Player player = playerRef.getEntity(level, Player.class);
        if (player != null) level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.STEELCASEMENT_CORE_ACTIVATE), SoundSource.PLAYERS, 1.0F, 1.0F, level.random.nextLong());

        BlockPos found = TokenType.findFirstPollenBelow(level, startPos, 8);
        if (found == null) for (BlockPos cursor : BlockPos.betweenClosed(startPos.offset(-1, -8, -1), startPos.offset(1, 2, 1))) {
            if (level.getBlockState(cursor).getBlock() instanceof PollenBlock) {
                found = cursor;
                break;
            }
        }

        startPos = found;
        if (startPos != null) {
            BlockState state = level.getBlockState(startPos);
            level.setBlock(startPos, state.setValue(PollenBlock.MODIFIER, PollenModifier.ENCASED), 2);
            flood.addFirst(startPos);
        } else time = duration;
    }

    @Override
    public void tick(ServerLevel level) {
        if (!flood.isEmpty()) {
            if (level.getGameTime() % 2 == 0) {
                Player player = playerRef.getEntity(level, Player.class);
                if (player != null) level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.COPPER_GRATE_BREAK), SoundSource.PLAYERS, 1.0F, 1.0F, level.random.nextLong());
                ArrayList<BlockPos> next = new ArrayList<>();
                while (true) {
                    BlockPos cursor = flood.pollFirst();
                    if (cursor == null) break;
                    for (Direction direction : Direction.Plane.HORIZONTAL) {
                        BlockPos relPos = cursor.relative(direction);
                        BlockState relState = level.getBlockState(relPos);
                        if (relState.getBlock() instanceof PollenBlock && relState.getValue(PollenBlock.MODIFIER) == PollenModifier.NONE) {
                            level.setBlock(relPos, relState.setValue(PollenBlock.MODIFIER, PollenModifier.ENCASED), 2);
                            next.add(relPos);
                        }
                    }
                }
                flood.addAll(next);
            }
        } else time++;
    }

    @Override
    public void end(ServerLevel level) {
        if (startPos != null) {
            Player player = playerRef.getEntity(level, Player.class);
            if (player != null) {
                level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ANVIL_LAND), SoundSource.PLAYERS, 0.5F, 1.5F, level.random.nextLong());
                level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ANVIL_BREAK), SoundSource.PLAYERS, 2.0F, 1.0F, level.random.nextLong());
            }
            BlockPos firstPos = TokenType.findFirstPollenBelow(level, startPos, 8);
            if (firstPos != null) {
                BlockState state = level.getBlockState(firstPos);
                level.setBlock(firstPos, state.setValue(PollenBlock.MODIFIER, PollenModifier.NONE), 2);
                flood.addFirst(firstPos);
            }
            BlockParticleOption particle = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.ANVIL.defaultBlockState());
            while (true) {
                BlockPos cursor = flood.pollLast();
                if (cursor == null) break;
                for (Direction direction : Direction.Plane.HORIZONTAL) {
                    BlockPos relPos = cursor.relative(direction);
                    BlockState relState = level.getBlockState(relPos);
                    if (relState.getBlock() instanceof PollenBlock) {
                        PollenModifier modifier = relState.getValue(PollenBlock.MODIFIER);
                        if (modifier != PollenModifier.NONE && modifier != PollenModifier.BLOSSOMING) {
                            level.setBlock(relPos, relState.setValue(PollenBlock.MODIFIER, PollenModifier.NONE), 2);
                            level.sendParticles(particle, false, false, relPos.getX() + 0.5, relPos.getY() + 1.0, relPos.getZ() + 0.5, 5, 0.25, 0.25, 0.25, 1.0);
                            flood.addFirst(relPos);
                        }
                    }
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
        return BeecraftAbilities.STEELCASEMENT_CORE;
    }
}
