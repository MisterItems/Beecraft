package net.misteritems.beecraft.client.renderer.sprout;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.client.renderer.ModShaders;
import net.misteritems.beecraft.entity.SproutRarity;
import net.misteritems.beecraft.entity.custom.Sprout;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import java.text.DecimalFormat;

@Environment(EnvType.CLIENT)
public class SproutRenderer<T extends Sprout> extends EntityRenderer<T, SproutRenderState> {
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/sprout/");
    public static final ResourceLocation BORDER = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/sprout/border.png");
    public final EntityModel<SproutRenderState> model;

    public SproutRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new SproutModel(context.bakeLayer(SproutModel.LAYER_LOCATION));
    }

    public static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("00");

    @Override
    public void render(SproutRenderState renderState, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (renderState.maxHealth <= 0 || renderState.rarity == SproutRarity.UNSET || renderState.timer <= 0) return;
        ResourceLocation texture = TEXTURE.withSuffix(renderState.rarity.getSerializedName() + ".png");
        float d = (float) renderState.health / renderState.maxHealth;
        float scale = Mth.lerp(d, 5.0F, 1.0F);
        poseStack.pushPose();
        poseStack.scale(-scale, -scale, scale);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        poseStack.mulPose(Axis.YP.rotationDegrees(renderState.rotation));
        model.setupAnim(renderState);
        VertexConsumer vertexConsumer = bufferSource.getBuffer(model.renderType(texture));
        model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        if (renderState.timer >= 0) {
            int seconds = Mth.ceil(renderState.timer / 20.0F);
            Vec3 cameraPos = entityRenderDispatcher.camera.getPosition();
            Vec3 timerPos = cameraPos.subtract(new Vec3(renderState.x, renderState.y, renderState.z)).normalize();
            Vec3 healthPos = cameraPos.subtract(new Vec3(renderState.x, renderState.y, renderState.z)).normalize();
            renderNameTag(new Vec3(timerPos.x, scale * 1.5F, timerPos.z), Component.literal(DECIMAL_FORMAT.format(Mth.floor(seconds / 60.0F)) + ":" + DECIMAL_FORMAT.format(seconds % 60)), poseStack, bufferSource, packedLight, 0.04375F);
            renderNameTag(new Vec3(healthPos.x, scale * 0.75F, healthPos.z), Component.literal("Health: §c" + renderState.health), poseStack, bufferSource, packedLight, 0.05F);
        }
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
        float minY = 0.0F;
        float minZ = (float) (bog.minZ - renderState.z);
        float maxX = (float) (bog.maxX - renderState.x);
        float maxY1 = 50.0F;
        float maxY2 = -25.0F;
        float maxZ = (float) (bog.maxZ - renderState.z);
        quad(builder, pose, minX, maxY1, maxZ, maxX, maxY1, maxZ, maxX, minY, maxZ, minX, minY, maxZ);
        quad(builder, pose, minX, maxY1, minZ, maxX, maxY1, minZ, maxX, minY, minZ, minX, minY, minZ);
        quad(builder, pose, maxX, maxY1, minZ, maxX, maxY1, maxZ, maxX, minY, maxZ, maxX, minY, minZ);
        quad(builder, pose, minX, maxY1, minZ, minX, maxY1, maxZ, minX, minY, maxZ, minX, minY, minZ);
        quad(builder, pose, minX, maxY2, maxZ, maxX, maxY2, maxZ, maxX, minY, maxZ, minX, minY, maxZ);
        quad(builder, pose, minX, maxY2, minZ, maxX, maxY2, minZ, maxX, minY, minZ, minX, minY, minZ);
        quad(builder, pose, maxX, maxY2, minZ, maxX, maxY2, maxZ, maxX, minY, maxZ, maxX, minY, minZ);
        quad(builder, pose, minX, maxY2, minZ, minX, maxY2, maxZ, minX, minY, maxZ, minX, minY, minZ);

        upload(builder);

        RenderSystem.enableCull();
        RenderSystem.polygonOffset(0.0F, 0.0F);
        RenderSystem.disablePolygonOffset();
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
    }

    private void renderNameTag(Vec3 pos, Component component, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, float scale) {
        poseStack.pushPose();
        poseStack.translate(pos.x, pos.y + 0.5, pos.z);
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        poseStack.scale(scale, -scale, scale);
        Matrix4f matrix4f = poseStack.last().pose();
        Font font = this.getFont();
        float f = (float) (-font.width(component)) / 2.0F;
        int k = (int) (Minecraft.getInstance().options.getBackgroundOpacity(0.25F) * 255.0F) << 24;
        font.drawInBatch(component, f, 0, -2130706433, false, matrix4f, multiBufferSource, Font.DisplayMode.SEE_THROUGH, k, packedLight);
        font.drawInBatch(component, f, 0, -1, false, matrix4f, multiBufferSource, Font.DisplayMode.NORMAL, 0, LightTexture.lightCoordsWithEmission(packedLight, 2));
        poseStack.popPose();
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
        long gameTime = entity.level().getGameTime();
        renderState.timer = (int) (entity.getEnd() - gameTime);
        renderState.rarity = entity.getRarity();
        renderState.rotation = entity.getYRot();
    }
}
