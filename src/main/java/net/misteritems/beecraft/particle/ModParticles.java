package net.misteritems.beecraft.particle;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.misteritems.beecraft.Beecraft;

public class ModParticles {
    public static final SimpleParticleType REDSTONE = register("redstone", FabricParticleTypes.simple());
    public static final SimpleParticleType ELECTRIC = register("electric", FabricParticleTypes.simple());
    public static final SimpleParticleType BOMB = register("bomb", FabricParticleTypes.simple());
    public static final SimpleParticleType RADIOACTIVE = register("radioactive", FabricParticleTypes.simple());
    public static final SimpleParticleType SLIME = register("slime", FabricParticleTypes.simple());
    public static final SimpleParticleType EXCLAMATION = register("exclamation", FabricParticleTypes.simple());
    public static final SimpleParticleType QUASAR = register("quasar", FabricParticleTypes.simple());

    public static <T extends ParticleOptions> ParticleType<T> register(String name, ParticleType<T> particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), particleType);
    }

    public static SimpleParticleType register(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), particleType);
    }

    public static void init() {
    }
}