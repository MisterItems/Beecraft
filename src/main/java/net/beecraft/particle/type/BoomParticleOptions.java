package net.beecraft.particle.type;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.particle.ModParticles;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ScalableParticleOptionsBase;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class BoomParticleOptions extends ScalableParticleOptionsBase {
    public static final MapCodec<BoomParticleOptions> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            SCALE.fieldOf("scale").forGetter(ScalableParticleOptionsBase::getScale)
                    )
                    .apply(instance, BoomParticleOptions::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, BoomParticleOptions> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT,
            ScalableParticleOptionsBase::getScale,
            BoomParticleOptions::new
    );

    public BoomParticleOptions(float scale) {
        super(scale);
    }

    @Override
    public ParticleType<?> getType() {
        return ModParticles.BOOM;
    }
}
