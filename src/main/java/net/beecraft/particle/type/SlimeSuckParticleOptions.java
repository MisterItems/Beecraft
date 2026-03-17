package net.beecraft.particle.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.particle.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class SlimeSuckParticleOptions implements ParticleOptions {
    public static final MapCodec<SlimeSuckParticleOptions> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            Vec3.CODEC.fieldOf("destination").forGetter(SlimeSuckParticleOptions::getDestination),
                            Codec.INT.fieldOf("arrival_in_ticks").forGetter(SlimeSuckParticleOptions::getArrivalInTicks),
                            BlockState.CODEC.fieldOf("block_state").forGetter(SlimeSuckParticleOptions::getBlockState)
                    )
                    .apply(instance, SlimeSuckParticleOptions::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, SlimeSuckParticleOptions> STREAM_CODEC = StreamCodec.composite(
            Vec3.STREAM_CODEC,
            SlimeSuckParticleOptions::getDestination,
            ByteBufCodecs.VAR_INT,
            SlimeSuckParticleOptions::getArrivalInTicks,
            ByteBufCodecs.idMapper(Block.BLOCK_STATE_REGISTRY),
            SlimeSuckParticleOptions::getBlockState,
            SlimeSuckParticleOptions::new
    );
    private final Vec3 destination;
    private final int arrivalInTicks;
    private final BlockState blockState;

    public SlimeSuckParticleOptions(Vec3 destination, int arrivalInTicks, BlockState blockState) {
        this.destination = destination;
        this.arrivalInTicks = arrivalInTicks;
        this.blockState = blockState;
    }

    @Override
    public ParticleType<SlimeSuckParticleOptions> getType() {
        return ModParticles.SLIME_SUCK;
    }

    public Vec3 getDestination() {
        return this.destination;
    }

    public int getArrivalInTicks() {
        return this.arrivalInTicks;
    }

    public BlockState getBlockState() {
        return this.blockState;
    }
}
