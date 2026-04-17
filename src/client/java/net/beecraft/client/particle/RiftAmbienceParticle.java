package net.beecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public class RiftAmbienceParticle extends SingleQuadParticle {
    private final Vector3f direction;
    private final double xSpeed;
    private final double ySpeed;
    private final double zSpeed;

    public RiftAmbienceParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, TextureAtlasSprite sprite) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed, sprite);
        this.setSize(0.02F, 0.02F);
        this.quadSize *= random.nextFloat() * 0.6F + 0.5F;
        this.lifetime = 100;
        this.direction = new Vector3f(0, 0, 0.05F + random.nextFloat() * 0.05F);
        direction.rotateY(random.nextFloat() * Mth.TWO_PI);
        float brightness = random.nextFloat();
        setColor(brightness, brightness, brightness);
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.zSpeed = zSpeed;
    }

    @Override
    protected Layer getLayer() {
        return Layer.OPAQUE;
    }

    @Override
    public void move(double x, double y, double z) {
        this.setBoundingBox(this.getBoundingBox().move(x, y, z));
        this.setLocationFromBoundingbox();
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.lifetime-- <= 0) {
            this.remove();
        } else {
            direction.rotateY(-0.05F);
            this.xd = direction.x * xSpeed;
            this.yd = direction.y * ySpeed;
            this.zd = direction.z * zSpeed;
            this.move(this.xd, this.yd, this.zd);
        }
    }

    @Override
    protected int getLightColor(float partialTick) {
        return 15728880;
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            RiftAmbienceParticle particle = new RiftAmbienceParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, sprites.get(random));
            particle.setLifetime(100 + random.nextIntBetweenInclusive(-20, 20));
            return particle;
        }
    }
}
