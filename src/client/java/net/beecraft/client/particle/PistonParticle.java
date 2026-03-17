package net.beecraft.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.client.particle.type.ModParticleRenderTypes;
import net.beecraft.client.particle.type.group.PistonParticleGroup;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

@Environment(EnvType.CLIENT)
public class PistonParticle extends Particle {
    public static final Identifier PISTON = Beecraft.id("textures/particle/piston.png");
    public int maxLifetime = 20;
    protected int lifetimeO;

    public PistonParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.lifetime = maxLifetime;
        this.lifetimeO = lifetime;
    }

    public PistonParticleGroup.PistonParticleRenderState extractRenderState(Camera camera, float partialTick) {
        PoseStack poseStack = new PoseStack();
        return new PistonParticleGroup.PistonParticleRenderState(RenderTypes.entitySolid(PISTON), poseStack, partialTick, Mth.lerp(partialTick, lifetimeO, lifetime), maxLifetime, Mth.lerp(partialTick, xo, x), Mth.lerp(partialTick, yo, y), Mth.lerp(partialTick, zo, z), getLightColor(partialTick), camera.position());
    }

    @Override
    public ParticleRenderType getGroup() {
        return ModParticleRenderTypes.PISTON;
    }

    @Override
    public void move(double x, double y, double z) {
        this.setBoundingBox(this.getBoundingBox().move(x, y, z));
        this.setLocationFromBoundingbox();
    }

    @Override
    public void tick() {
        lifetimeO = lifetime;
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.lifetime-- <= 0) this.remove();
        else {
            this.move(this.xd, this.yd, this.zd);
            this.xd *= 1.0;
            this.yd *= 1.0;
            this.zd *= 1.0;
        }
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            return new PistonParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}
