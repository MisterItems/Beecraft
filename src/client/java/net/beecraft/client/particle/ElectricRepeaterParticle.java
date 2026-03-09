package net.beecraft.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.client.particle.type.group.RepeaterParticleGroup;
import net.beecraft.client.renderer.ModRenderTypes;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

@Environment(EnvType.CLIENT)
public class ElectricRepeaterParticle extends RepeaterParticle {
    public static final Identifier REPEATER = Beecraft.id("textures/particle/electric_repeater.png");

    public ElectricRepeaterParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        maxLifetime = 20;
        lifetimeO = maxLifetime;
    }

    public RepeaterParticleGroup.RepeaterParticleRenderState extractRenderState(Camera camera, float partialTick) {
        PoseStack poseStack = new PoseStack();
        return new RepeaterParticleGroup.RepeaterParticleRenderState(ModRenderTypes.QUASAR.apply(REPEATER), poseStack, partialTick, Mth.lerp(partialTick, lifetimeO, lifetime), maxLifetime, Mth.lerp(partialTick, xo, x), Mth.lerp(partialTick, yo, y), Mth.lerp(partialTick, zo, z));
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            return new ElectricRepeaterParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}
