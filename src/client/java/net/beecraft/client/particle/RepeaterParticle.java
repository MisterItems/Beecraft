package net.beecraft.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.block.RedstoneType;
import net.beecraft.client.particle.type.ModParticleRenderTypes;
import net.beecraft.client.particle.type.group.RepeaterParticleGroup;
import net.beecraft.client.renderer.ModRenderTypes;
import net.beecraft.particle.type.RepeaterParticleOptions;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

@Environment(EnvType.CLIENT)
public class RepeaterParticle extends Particle {
    public static final Identifier REDSTONE = Beecraft.id("textures/particle/repeater.png");
    public static final Identifier ELECTRIC = Beecraft.id("textures/particle/electric_repeater.png");
    public static final Identifier PLASMA = Beecraft.id("textures/particle/plasma_repeater.png");
    public int maxLifetime = 30;
    protected int lifetimeO;
    public final RedstoneType redstoneType;

    public RepeaterParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RedstoneType redstoneType) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.lifetime = maxLifetime;
        this.lifetimeO = lifetime;
        this.redstoneType = redstoneType;
    }

    public RepeaterParticleGroup.RepeaterParticleRenderState extractRenderState(Camera camera, float partialTick) {
        PoseStack poseStack = new PoseStack();
        return new RepeaterParticleGroup.RepeaterParticleRenderState(ModRenderTypes.QUASAR.apply(switch (redstoneType) {
            case REDSTONE -> REDSTONE;
            case ELECTRIC -> ELECTRIC;
            case PLASMA -> PLASMA;
        }), poseStack, partialTick, Mth.lerp(partialTick, lifetimeO, lifetime), maxLifetime, Mth.lerp(partialTick, xo, x), Mth.lerp(partialTick, yo, y), Mth.lerp(partialTick, zo, z));
    }

    @Override
    public ParticleRenderType getGroup() {
        return ModParticleRenderTypes.REPEATER;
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
            this.xd *= 1;
            this.yd *= 1;
            this.zd *= 1;
        }
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<RepeaterParticleOptions> {
        public Particle createParticle(RepeaterParticleOptions options, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            return new RepeaterParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, options.redstoneType());
        }
    }
}
