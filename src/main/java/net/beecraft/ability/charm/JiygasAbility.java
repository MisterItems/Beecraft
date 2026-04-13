package net.beecraft.ability.charm;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.beecraft.ability.BeecraftAbilities;
import net.beecraft.ability.BeecraftAbility;
import net.beecraft.ability.BeecraftAbilityType;
import net.beecraft.block.PollenModifier;
import net.beecraft.block.TokenType;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.particle.ModParticles;
import net.beecraft.particle.type.BoomParticleOptions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector2i;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class JiygasAbility extends BeecraftAbility {
    public static final MapCodec<JiygasAbility> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            EntityReference.<Player>codec().fieldOf("owner").forGetter(ability -> ability.playerRef),
            Codec.INT.listOf(2, 2).fieldOf("offset").forGetter(ability -> List.of(ability.offset.x, ability.offset.y)),
            BlockPos.CODEC.fieldOf("start_pos").forGetter(ability -> ability.startPos),
            Codec.INT.fieldOf("duration").forGetter(ability -> ability.duration),
            Codec.INT.fieldOf("time").forGetter(ability -> ability.time),
            BlockPos.CODEC.listOf().fieldOf("flood").forGetter(ability -> ability.flood.stream().toList()),
            BlockPos.CODEC.listOf().fieldOf("visited").forGetter(ability -> ability.visited.stream().toList())
    ).apply(instance, (owner, offset, pos, duration, time, flood, visited) -> {
        JiygasAbility ability = new JiygasAbility(owner, new Vector2i(offset.get(0), offset.get(1)), pos, duration);
        ability.time = time;
        ability.flood.addAll(flood);
        return ability;
    }));

    public final EntityReference<Player> playerRef;
    public final Vector2i offset;
    public BlockPos startPos;
    public final int duration;
    public int time;
    private final ArrayDeque<BlockPos> flood = new ArrayDeque<>();
    private final Set<BlockPos> visited = new ObjectOpenHashSet<>();

    public JiygasAbility(EntityReference<Player> playerRef, Vector2i offset, BlockPos playerPos, int duration) {
        this.playerRef = playerRef;
        this.offset = offset;
        this.startPos = playerPos;
        this.duration = duration;
    }

    @Override
    public void start(ServerLevel level) {
        Player player = playerRef.getEntity(level, Player.class);
//        if (player != null) level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.STEELCASEMENT_CORE_ACTIVATE), SoundSource.PLAYERS, 1.0F, 1.0F, level.random.nextLong());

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
        if (!flood.isEmpty()) {
            Player player = playerRef.getEntity(level, Player.class);
            ArrayList<BlockPos> next = new ArrayList<>();
            while (true) {
                BlockPos cursor = flood.pollFirst();
                if (cursor == null) break;
                for (Direction direction : Direction.Plane.HORIZONTAL) {
                    BlockPos relPos = cursor.relative(direction);
                    BlockState relState = level.getBlockState(relPos);
                    if (relState.getBlock() instanceof PollenBlock && !visited.contains(relPos)) {
                        int x = relPos.getX() + offset.x;
                        int z = relPos.getZ() + offset.y;
                        if (x % 4 == 0 && (z + x / 2) % 4 == 0) {
                            BlockPos offsetPos = relPos.offset(Math.round(level.random.triangle(0.0F, 1.0F)), 0, Math.round(level.random.triangle(0.0F, 1.0F)));
                            BlockState offsetState = level.getBlockState(offsetPos);
                            if (offsetState.getBlock() instanceof PollenBlock) {
                                level.sendParticles(ModParticles.PISTON, false, false, offsetPos.getX() + 0.5, offsetPos.getY() + 1.5, offsetPos.getZ() + 0.5, 1, 0, 0, 0, 0);
                                level.sendParticles(new BoomParticleOptions(0.75F), false, false, offsetPos.getX() + 0.5, offsetPos.getY() + 1.1, offsetPos.getZ() + 0.5, 1, 0, 0, 0, 0);
                                level.setBlock(offsetPos, relState.setValue(PollenBlock.MODIFIER, PollenModifier.CONCENTRATED), 2);
                                if (player != null)
                                    level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.PISTON_EXTEND), SoundSource.PLAYERS, 0.5F, 2.0F, level.random.nextLong());
                            }
                        }
                        next.add(relPos);
                        visited.add(relPos);
                    }
                }
            }
            flood.addAll(next);
        } else time++;
    }

    @Override
    public void end(ServerLevel level) {
        if (startPos != null) {
            Player player = playerRef.getEntity(level, Player.class);
            if (player != null) {
                level.playSeededSound(null, player, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.PISTON_CONTRACT), SoundSource.PLAYERS, 0.5F, 0.65F, level.random.nextLong());
            }
            BlockPos firstPos = TokenType.findFirstPollenBelow(level, startPos, 8);
            if (firstPos != null) {
                BlockState state = level.getBlockState(firstPos);
                level.setBlock(firstPos, state.setValue(PollenBlock.MODIFIER, PollenModifier.NONE), 2);
                flood.addFirst(firstPos);
            }
            while (true) {
                BlockPos cursor = flood.pollLast();
                if (cursor == null) break;
                for (Direction direction : Direction.Plane.HORIZONTAL) {
                    BlockPos relPos = cursor.relative(direction);
                    BlockState relState = level.getBlockState(relPos);
                    if (relState.getBlock() instanceof PollenBlock && visited.contains(relPos)) {
                        PollenModifier modifier = relState.getValue(PollenBlock.MODIFIER);
                        if (modifier != PollenModifier.NONE && modifier != PollenModifier.BLOSSOMING) {
                            level.setBlock(relPos, relState.setValue(PollenBlock.MODIFIER, PollenModifier.NONE), 2);
                            level.sendParticles(ModParticles.RING, false, false, relPos.getX() + 0.5, relPos.getY() + 1.0, relPos.getZ() + 0.5, 10, 0.25, 0.25, 0.25, 1.0);
                        }
                        flood.addFirst(relPos);
                        visited.remove(relPos);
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
        return BeecraftAbilities.JIYGAS_INTELLECTUAL;
    }
}
