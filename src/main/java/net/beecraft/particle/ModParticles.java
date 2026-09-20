package net.beecraft.particle;

import com.mojang.serialization.MapCodec;
import net.beecraft.Beecraft;
import net.beecraft.particle.type.BoomParticleOptions;
import net.beecraft.particle.type.RepeaterParticleOptions;
import net.beecraft.particle.type.SlimeSuckParticleOptions;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.function.Function;

public class ModParticles {
    public static final SimpleParticleType REDSTONE = register("redstone", FabricParticleTypes.simple());
    public static final SimpleParticleType ELECTRIC = register("electric", FabricParticleTypes.simple());
    public static final SimpleParticleType PLASMA = register("plasma", FabricParticleTypes.simple());
    public static final SimpleParticleType SPARK = register("spark", FabricParticleTypes.simple());
    public static final SimpleParticleType BOMB = register("bomb", FabricParticleTypes.simple());
    public static final SimpleParticleType RADIOACTIVE = register("radioactive", FabricParticleTypes.simple());
    public static final SimpleParticleType SLIME = register("slime", FabricParticleTypes.simple());
    public static final SimpleParticleType EXCLAMATION = register("exclamation", FabricParticleTypes.simple());
    public static final SimpleParticleType RIFT_AMBIENCE = register("rift_ambience", FabricParticleTypes.simple());
    public static final SimpleParticleType QUASAR = register("quasar", FabricParticleTypes.simple());
    public static final ParticleType<RepeaterParticleOptions> REPEATER = register("repeater", false,
            particleType -> RepeaterParticleOptions.CODEC,
            particleType -> RepeaterParticleOptions.STREAM_CODEC
    );
    public static final SimpleParticleType RING = register("ring", FabricParticleTypes.simple());
    public static final ParticleType<BoomParticleOptions> BOOM = register("boom", false,
            particleType -> BoomParticleOptions.CODEC,
            particleType -> BoomParticleOptions.STREAM_CODEC
    );
    public static final SimpleParticleType PISTON = register("piston", FabricParticleTypes.simple());
    public static final ParticleType<SlimeSuckParticleOptions> SLIME_SUCK = register("slime_suck", false,
            particleType -> SlimeSuckParticleOptions.CODEC,
            particleType -> SlimeSuckParticleOptions.STREAM_CODEC
    );
    public static final SimpleParticleType CHARGED_SPARK = register("charged_spark", FabricParticleTypes.simple());

    public static <T extends ParticleOptions> ParticleType<T> register(String name, ParticleType<T> particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Beecraft.id(name), particleType);
    }

    public static SimpleParticleType register(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Beecraft.id(name), particleType);
    }

    private static <T extends ParticleOptions> ParticleType<T> register(String name, boolean overrideLimiter, Function<ParticleType<T>, MapCodec<T>> codecGetter, Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodecGetter) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Beecraft.id(name), new ParticleType<T>(overrideLimiter) {
            @Override
            public MapCodec<T> codec() {
                return codecGetter.apply(this);
            }

            @Override
            public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
                return streamCodecGetter.apply(this);
            }
        });
    }

    public static void init() {
    }
}