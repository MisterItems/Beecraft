package net.beecraft.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.client.particle.type.ModParticleRenderTypes;
import net.beecraft.client.particle.type.group.QuasarParticleGroup;
import net.beecraft.client.renderer.ModRenderTypes;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

@Environment(EnvType.CLIENT)
public class QuasarParticle extends Particle {
    public final int maxLifetime = 40;
    protected int lifetimeO;

    public QuasarParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.lifetime = maxLifetime;
        this.lifetimeO = lifetime;
    }

    public QuasarParticleGroup.QuasarParticleRenderState extractRenderState(Camera camera, float partialTick) {
        PoseStack poseStack = new PoseStack();
        return new QuasarParticleGroup.QuasarParticleRenderState(ModRenderTypes.QUASAR.apply(QUASAR), poseStack, partialTick, Mth.lerp(partialTick, lifetimeO, lifetime), maxLifetime, Mth.lerp(partialTick, xo, x), Mth.lerp(partialTick, yo, y), Mth.lerp(partialTick, zo, z));
    }

    @Override
    public ParticleRenderType getGroup() {
        return ModParticleRenderTypes.QUASAR;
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

    public static final Identifier QUASAR = Beecraft.id("textures/particle/quasar.png");

//    @Override
//    public static void renderCustom(PoseStack poseStack, float partialTick) {
//        RenderSystem.enableBlend();
//        RenderSystem.enableDepthTest();
//        RenderSystem.setShaderTexture(0, QUASAR);
//        RenderSystem.depthMask(Minecraft.useShaderTransparency());
//        RenderSystem.setShader(ModShaders.SPROUT_BORDER);
//        RenderSystem.disableCull();
//        RenderSystem.polygonOffset(-1.0F, -1.0F);
//        RenderSystem.enablePolygonOffset();
//
//        BufferBuilder builder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
//

    /// /        Vec3 vec3 = camera.position();
    /// /        float xOffset = (float) (Mth.lerp(partialTick, xo, x) - vec3.x());
    /// /        float yOffset = (float) (Mth.lerp(partialTick, yo, y) - vec3.y());
    /// /        float zOffset = (float) (Mth.lerp(partialTick, zo, z) - vec3.z());
    /// /        float smoothLifetime = Mth.lerp(partialTick, lifetimeO, lifetime);
//        float fraction = smoothLifetime / maxLifetime;
//        AABB bog = new AABB(-0.25, 0, -0.25, 0.25, fraction * 5.0, 0.25);
//        float minX = (float) (bog.minX + xOffset);
//        float minY = (float) (bog.minY + yOffset);
//        float minZ = (float) (bog.minZ + zOffset);
//        float maxX = (float) (bog.maxX + xOffset);
//        float maxY = (float) (bog.maxY + yOffset);
//        float maxZ = (float) (bog.maxZ + zOffset);
//        PoseStack.Pose pose = poseStack.last();
//        quad(builder, pose, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, minY, maxZ, minX, minY, maxZ, fraction);
//        quad(builder, pose, minX, maxY, minZ, maxX, maxY, minZ, maxX, minY, minZ, minX, minY, minZ, fraction);
//        quad(builder, pose, maxX, maxY, minZ, maxX, maxY, maxZ, maxX, minY, maxZ, maxX, minY, minZ, fraction);
//        quad(builder, pose, minX, maxY, minZ, minX, maxY, maxZ, minX, minY, maxZ, minX, minY, minZ, fraction);
//
//        upload(builder);
//
//        RenderSystem.polygonOffset(0.0F, 0.0F);
//        RenderSystem.disablePolygonOffset();
//        RenderSystem.enableCull();
//        RenderSystem.disableBlend();
//        RenderSystem.depthMask(true);
//    }
//
//    @Override
//    public void render(VertexConsumer buffer, Camera camera, float partialTick) {
//    }
//
//    public static void upload(BufferBuilder builder) {
//        MeshData meshData = builder.build();
//        if (meshData != null) BufferUploader.drawWithShader(meshData);
//    }
//
//    public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, float boing) {
//        vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F);
//        vertex(consumer, pose, x2, y2, z2, 1.0F, 0.0F);
//        vertex(consumer, pose, x3, y3, z3, 1.0F, boing);
//        vertex(consumer, pose, x4, y4, z4, 0.0F, boing);
//    }
//
//    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v) {
//        consumer.addVertex(pose, x, y, z).setUv(u, v);
//    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            return new QuasarParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}
