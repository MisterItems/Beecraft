package net.misteritems.beecraft.client.renderer.sprout;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.client.renderer.ModShaders;
import net.misteritems.beecraft.entity.custom.Sprout;
import org.jetbrains.annotations.NotNull;

@Environment(EnvType.CLIENT)
public class SproutRenderer<T extends Sprout> extends EntityRenderer<T, SproutRenderState> {
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/sprout/sprout.png");
    public static final ResourceLocation BORDER = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/sprout/border.png");
    public final EntityModel<SproutRenderState> model;

    public SproutRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new SproutModel(context.bakeLayer(SproutModel.LAYER_LOCATION));
    }

    @Override
    public void render(SproutRenderState renderState, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        model.setupAnim(renderState);
        VertexConsumer vertexConsumer = bufferSource.getBuffer(model.renderType(TEXTURE));
        model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();

        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.setShaderTexture(0, BORDER);
        RenderSystem.depthMask(Minecraft.useShaderTransparency());
        RenderSystem.setShader(ModShaders.SPROUT_BORDER);
        RenderSystem.polygonOffset(-3.0F, -3.0F);
        RenderSystem.enablePolygonOffset();
        RenderSystem.disableCull();

        BufferBuilder builder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

        AABB bog = new AABB(new BlockPos(Mth.floor(renderState.x), Mth.floor(renderState.y), Mth.floor(renderState.z))).inflate(14);
        PoseStack.Pose pose = poseStack.last();
        float minX = (float) (bog.minX - renderState.x);
        float minY = -1.0F;
        float minZ = (float) (bog.minZ - renderState.z);
        float maxX = (float) (bog.maxX - renderState.x);
        float maxY = 49.0F;
        float maxZ = (float) (bog.maxZ - renderState.z);
        quad(builder, pose, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, minY, maxZ, minX, minY, maxZ);
        quad(builder, pose, minX, maxY, minZ, maxX, maxY, minZ, maxX, minY, minZ, minX, minY, minZ);
        quad(builder, pose, maxX, maxY, minZ, maxX, maxY, maxZ, maxX, minY, maxZ, maxX, minY, minZ);
        quad(builder, pose, minX, maxY, minZ, minX, maxY, maxZ, minX, minY, maxZ, minX, minY, minZ);

        upload(builder);

        RenderSystem.enableCull();
        RenderSystem.polygonOffset(0.0F, 0.0F);
        RenderSystem.disablePolygonOffset();
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
    }

    public static void upload(BufferBuilder builder) {
        MeshData meshData = builder.build();
        if (meshData != null) BufferUploader.drawWithShader(meshData);
    }

    public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4) {
        vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F);
        vertex(consumer, pose, x2, y2, z2, 1.0F, 0.0F);
        vertex(consumer, pose, x3, y3, z3, 1.0F, 1.0F);
        vertex(consumer, pose, x4, y4, z4, 0.0F, 1.0F);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v) {
        consumer.addVertex(pose, x, y, z).setUv(u, v);
    }

    @Override
    public boolean shouldRender(T livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return true;
    }

    @NotNull
    @Override
    public SproutRenderState createRenderState() {
        return new SproutRenderState();
    }

    @Override
    public void extractRenderState(T entity, SproutRenderState renderState, float partialTick) {
        super.extractRenderState(entity, renderState, partialTick);
        renderState.health = entity.getHealth();
        renderState.maxHealth = entity.getMaxHealth();
    }
}
