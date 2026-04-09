package net.beecraft.particle.type;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.block.RedstoneType;
import net.beecraft.particle.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record RepeaterParticleOptions(RedstoneType redstoneType) implements ParticleOptions {
    public static final MapCodec<RepeaterParticleOptions> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            RedstoneType.CODEC.fieldOf("redstone_type").forGetter(RepeaterParticleOptions::redstoneType)
                    )
                    .apply(instance, RepeaterParticleOptions::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, RepeaterParticleOptions> STREAM_CODEC = StreamCodec.composite(
            RedstoneType.STREAM_CODEC,
            options -> options.redstoneType,
            RepeaterParticleOptions::new
    );

    @Override
    public ParticleType<?> getType() {
        return ModParticles.REPEATER;
    }
}
