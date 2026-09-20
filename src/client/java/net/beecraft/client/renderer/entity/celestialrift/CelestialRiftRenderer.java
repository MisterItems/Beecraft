package net.beecraft.client.renderer.entity.celestialrift;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.beecraft.Beecraft;
import net.beecraft.client.renderer.ModRenderTypes;
import net.beecraft.entity.custom.CelestialRift;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

@Environment(EnvType.CLIENT)
public class CelestialRiftRenderer<T extends CelestialRift> extends EntityRenderer<T, CelestialRiftRenderState> {
    public static final Identifier TEXTURE = Beecraft.id("textures/entity/celestial_rift/celestial_rift.png");
    public static final Identifier CELESTIAL = Beecraft.id("textures/entity/celestial.png");
    public final EntityModel<CelestialRiftRenderState> model;

    public CelestialRiftRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new CelestialRiftModel(context.bakeLayer(CelestialRiftModel.LAYER_LOCATION));
    }

    @Override
    protected int getBlockLightLevel(CelestialRift entity, BlockPos pos) {
        return 15;
    }

    @Override
    public void submit(CelestialRiftRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(new Matrix4f()
                .rotateX(renderState.pitch * Mth.DEG_TO_RAD)
                .rotateY(renderState.yaw * Mth.DEG_TO_RAD)
        );
        float fraction = renderState.timeLeft / renderState.duration;
        float scale = 0.1F + fraction * 0.9F;
        poseStack.scale(-scale, -scale, scale);
        model.setupAnim(renderState);
        RenderType renderType = ModRenderTypes.CELESTIAL.apply(CELESTIAL, TEXTURE, true);
        poseStack.mulPose(new Matrix4f()
                .rotateX(Mth.sin(renderState.ageInTicks * 0.0025F) * 0.5F)
                .rotateY(Mth.sin(renderState.ageInTicks * 0.0025F + Mth.HALF_PI) * 0.5F)
                .rotateZ(Mth.sin(renderState.ageInTicks * 0.0025F + Mth.PI) * 0.5F)
        );
        nodeCollector.submitCustomGeometry(poseStack, renderType, (pose, vertexConsumer) -> {
            quad(vertexConsumer, pose,
                    2, -2, 0,
                    2, 2, 0,
                    -2, 2, 0,
                    -2, -2, 0,
                    0, 0, 1,
                    renderState.lightCoords,
                    false
            );
            quad(vertexConsumer, pose,
                    -2, -2, 0,
                    -2, 2, 0,
                    2, 2, 0,
                    2, -2, 0,
                    0, 0, -1,
                    renderState.lightCoords,
                    true
            );
        });
        poseStack.popPose();
    }

    public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, float normalX, float normalY, float normalZ, int packedLight, boolean mirror) {
        if (mirror) {
            vertex(consumer, pose, x1, y1, z1, 1.0F, 0.0F, normalX, normalY, normalZ, packedLight);
            vertex(consumer, pose, x2, y2, z2, 1.0F, 1.0F, normalX, normalY, normalZ, packedLight);
            vertex(consumer, pose, x3, y3, z3, 0.0F, 1.0F, normalX, normalY, normalZ, packedLight);
            vertex(consumer, pose, x4, y4, z4, 0.0F, 0.0F, normalX, normalY, normalZ, packedLight);
        } else {
            vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F, normalX, normalY, normalZ, packedLight);
            vertex(consumer, pose, x2, y2, z2, 0.0F, 1.0F, normalX, normalY, normalZ, packedLight);
            vertex(consumer, pose, x3, y3, z3, 1.0F, 1.0F, normalX, normalY, normalZ, packedLight);
            vertex(consumer, pose, x4, y4, z4, 1.0F, 0.0F, normalX, normalY, normalZ, packedLight);
        }
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, float normalX, float normalY, float normalZ, int packedLight) {
        consumer.addVertex(pose, x, y, z)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setColor(1.0F, 1.0F, 1.0F, 1.0F)
                .setNormal(pose, normalX, normalY, normalZ);
    }

    @Override
    public boolean shouldRender(T livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return true;
    }

    @Override
    public CelestialRiftRenderState createRenderState() {
        return new CelestialRiftRenderState();
    }

    @Override
    public void extractRenderState(T entity, CelestialRiftRenderState renderState, float partialTick) {
        super.extractRenderState(entity, renderState, partialTick);
        long gameTime = entity.level().getGameTime();
        renderState.timeLeft = (entity.getEnd() - gameTime) - partialTick;
        renderState.duration = entity.getDuration();
        renderState.pitch = entity.getXRot();
        renderState.yaw = entity.getYRot();
    }
}
