package net.beecraft.particle;

import net.beecraft.Beecraft;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModParticles {
    public static final SimpleParticleType REDSTONE = register("redstone", FabricParticleTypes.simple());
    public static final SimpleParticleType ELECTRIC = register("electric", FabricParticleTypes.simple());
    public static final SimpleParticleType BOMB = register("bomb", FabricParticleTypes.simple());
    public static final SimpleParticleType RADIOACTIVE = register("radioactive", FabricParticleTypes.simple());
    public static final SimpleParticleType SLIME = register("slime", FabricParticleTypes.simple());
    public static final SimpleParticleType EXCLAMATION = register("exclamation", FabricParticleTypes.simple());
    public static final SimpleParticleType QUASAR = register("quasar", FabricParticleTypes.simple());
    public static final SimpleParticleType REPEATER = register("repeater", FabricParticleTypes.simple());
    public static final SimpleParticleType ELECTRIC_REPEATER = register("electric_repeater", FabricParticleTypes.simple());
    public static final SimpleParticleType BOOM = register("boom", FabricParticleTypes.simple());

    public static <T extends ParticleOptions> ParticleType<T> register(String name, ParticleType<T> particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Beecraft.id(name), particleType);
    }

    public static SimpleParticleType register(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Beecraft.id(name), particleType);
    }

    public static void init() {
    }
}