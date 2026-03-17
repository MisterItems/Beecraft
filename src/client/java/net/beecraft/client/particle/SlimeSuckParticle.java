package net.beecraft.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.client.particle.type.ModParticleRenderTypes;
import net.beecraft.client.particle.type.group.SlimeSuckParticleGroup;
import net.beecraft.particle.type.SlimeSuckParticleOptions;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

@Environment(EnvType.CLIENT)
public class SlimeSuckParticle extends Particle {
    public final Vec3 from;
    public final Vec3 to;
    public final int duration;
    public final BlockState blockState;
    protected int lifetimeO;

    public SlimeSuckParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, Vec3 destination, int duration, BlockState blockState) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.from = new Vec3(x, y, z);
        this.to = destination;
        this.duration = duration;
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.lifetime = duration;
        this.lifetimeO = lifetime;
        this.blockState = blockState;
    }

    public SlimeSuckParticleGroup.SlimeSuckParticleRenderState extractRenderState(Camera camera, float partialTick) {
        PoseStack poseStack = new PoseStack();
        return new SlimeSuckParticleGroup.SlimeSuckParticleRenderState(blockState, poseStack, partialTick, Mth.lerp(partialTick, lifetimeO, lifetime), duration, Mth.lerp(partialTick, xo, x), Mth.lerp(partialTick, yo, y), Mth.lerp(partialTick, zo, z), getLightColor(partialTick), camera.position());
    }

    @Override
    public ParticleRenderType getGroup() {
        return ModParticleRenderTypes.SLIME_SUCK;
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
            float fraction = 1.0F - (float) lifetime / (float) duration;
            float sin = Mth.sin(fraction * Mth.PI);
            x = Mth.lerp(fraction, from.x, to.x);
            y = Mth.lerp(fraction, from.y, to.y + sin * 3.0F);
            z = Mth.lerp(fraction, from.z, to.z);
        }
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SlimeSuckParticleOptions> {
        public Particle createParticle(SlimeSuckParticleOptions options, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            return new SlimeSuckParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, options.getDestination(), options.getArrivalInTicks(), options.getBlockState());
        }
    }
}
