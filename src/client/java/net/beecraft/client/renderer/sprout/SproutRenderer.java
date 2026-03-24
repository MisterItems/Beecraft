package net.beecraft.client.renderer.sprout;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.beecraft.Beecraft;
import net.beecraft.client.renderer.ModRenderTypes;
import net.beecraft.entity.SproutRarity;
import net.beecraft.entity.custom.Sprout;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.text.DecimalFormat;

@Environment(EnvType.CLIENT)
public class SproutRenderer<T extends Sprout> extends EntityRenderer<T, SproutRenderState> {
    public static final Identifier TEXTURE = Beecraft.id("textures/entity/sprout/");
    public static final Identifier BORDER = Beecraft.id("textures/entity/sprout/border.png");
    public final EntityModel<SproutRenderState> model;
    private static final AABB BOUNDS = new AABB(new BlockPos(0, 0, 0)).inflate(8);
    
    public SproutRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new SproutModel(context.bakeLayer(SproutModel.LAYER_LOCATION));
    }

    public static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("00");

    @Override
    public void submit(SproutRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera) {
        if (renderState.maxHealth <= 0 || renderState.rarity == SproutRarity.UNSET || renderState.timer <= 0) return;
        Identifier texture = TEXTURE.withSuffix(renderState.rarity.getSerializedName() + ".png");
        float d = (float) renderState.health / renderState.maxHealth;
        float scale = Mth.lerp(d, 5.0F, 1.0F);
        poseStack.pushPose();
        poseStack.scale(-scale, -scale, scale);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        poseStack.mulPose(Axis.YP.rotationDegrees(renderState.rotation));
        model.setupAnim(renderState);
        nodeCollector.submitModel(model,
                renderState,
                poseStack,
                model.renderType(texture),
                renderState.lightCoords,
                OverlayTexture.NO_OVERLAY,
                renderState.outlineColor,
                null
        );
        poseStack.popPose();
        if (renderState.timer >= 0) {
            int seconds = Mth.ceil(renderState.timer / 20.0F);
            Vec3 cameraPos = camera.pos;
            Vec3 timerPos = cameraPos.subtract(new Vec3(renderState.x, renderState.y, renderState.z)).normalize();
            Vec3 healthPos = cameraPos.subtract(new Vec3(renderState.x, renderState.y, renderState.z)).normalize();
            renderNameTag(renderState, new Vec3(timerPos.x, scale * 1.5F, timerPos.z), Component.literal(DECIMAL_FORMAT.format(Mth.floor(seconds / 60.0F)) + ":" + DECIMAL_FORMAT.format(seconds % 60)), poseStack, nodeCollector, camera, 0.875F);
            renderNameTag(renderState, new Vec3(healthPos.x, scale * 0.75F, healthPos.z), Component.literal("Health: §c" + renderState.health), poseStack, nodeCollector, camera, 1.0F);
        }

//        if (needsRebuild) buildBuffer(renderState, poseStack);
//        TextureManager textureManager = Minecraft.getInstance().getTextureManager();
//        AbstractTexture abstractTexture = textureManager.getTexture(BORDER);
//        RenderPipeline renderPipeline = ModRenderPipelines.SPROUT_BORDER;
//        RenderTarget mainTarget = Minecraft.getInstance().getMainRenderTarget();
//        RenderTarget weatherTarget = Minecraft.getInstance().levelRenderer.getWeatherTarget();
//        GpuTextureView gpuTextureView;
//        GpuTextureView gpuTextureView2;
//        if (weatherTarget != null) {
//            gpuTextureView = weatherTarget.getColorTextureView();
//            gpuTextureView2 = weatherTarget.getDepthTextureView();
//        } else {
//            gpuTextureView = mainTarget.getColorTextureView();
//            gpuTextureView2 = mainTarget.getDepthTextureView();
//        }
//
//        GpuBuffer gpuBuffer = indices.getBuffer(6);
//        Vec3 cameraPos = camera.pos;
//        GpuBufferSlice gpuBufferSlice = RenderSystem.getDynamicUniforms()
//                .writeTransform(
//                        RenderSystem.getModelViewMatrix(),
//                        new Vector4f(1.0F),
//                        new Vector3f((float) (renderState.x - cameraPos.x), (float) (renderState.y - cameraPos.y), (float) (renderState.z - cameraPos.z)),
//                        new Matrix4f()
//                );
//
//        try (RenderPass renderPass = RenderSystem.getDevice()
//                .createCommandEncoder()
//                .createRenderPass(() -> "Sprout border", gpuTextureView, OptionalInt.empty(), gpuTextureView2, OptionalDouble.empty())) {
//            renderPass.setPipeline(renderPipeline);
//            RenderSystem.bindDefaultUniforms(renderPass);
//            renderPass.setUniform("DynamicTransforms", gpuBufferSlice);
//            renderPass.setIndexBuffer(gpuBuffer, this.indices.type());
//            renderPass.bindTexture("Sampler0", abstractTexture.getTextureView(), abstractTexture.getSampler());
//            renderPass.setVertexBuffer(0, sproutBorderBuffer);
//            ArrayList<RenderPass.Draw<SproutRenderer<T>>> arrayList = new ArrayList<>();
//
//            arrayList.add(new RenderPass.Draw<>(0, sproutBorderBuffer, gpuBuffer, this.indices.type(), 6 * 4, 6));
//
//            renderPass.drawMultipleIndexed(arrayList, null, null, Collections.emptyList(), this);
//        }
        poseStack.translate(-0.5F, 0.0F, -0.5F);
        nodeCollector.submitCustomGeometry(poseStack, ModRenderTypes.SPROUT_BORDER.apply(BORDER), (pose, vertexConsumer) -> {
            float minX = (float) (BOUNDS.minX);
            float minY = 0.0F;
            float minZ = (float) (BOUNDS.minZ);
            float maxX = (float) (BOUNDS.maxX);
            float maxY1 = 50.0F;
            float maxY2 = -25.0F;
            float maxZ = (float) (BOUNDS.maxZ);
            quad(vertexConsumer, pose, minX, maxY1, maxZ, maxX, maxY1, maxZ, maxX, minY, maxZ, minX, minY, maxZ, 0, 0, 1);
            quad(vertexConsumer, pose, minX, maxY1, minZ, maxX, maxY1, minZ, maxX, minY, minZ, minX, minY, minZ, 0, 0, -1);
            quad(vertexConsumer, pose, maxX, maxY1, minZ, maxX, maxY1, maxZ, maxX, minY, maxZ, maxX, minY, minZ, 1, 0, 0);
            quad(vertexConsumer, pose, minX, maxY1, minZ, minX, maxY1, maxZ, minX, minY, maxZ, minX, minY, minZ, -1, 0, 0);
            quad(vertexConsumer, pose, minX, maxY2, maxZ, maxX, maxY2, maxZ, maxX, minY, maxZ, minX, minY, maxZ, 0, 0, 1);
            quad(vertexConsumer, pose, minX, maxY2, minZ, maxX, maxY2, minZ, maxX, minY, minZ, minX, minY, minZ, 0, 0, -1);
            quad(vertexConsumer, pose, maxX, maxY2, minZ, maxX, maxY2, maxZ, maxX, minY, maxZ, maxX, minY, minZ, 1, 0, 0);
            quad(vertexConsumer, pose, minX, maxY2, minZ, minX, maxY2, maxZ, minX, minY, maxZ, minX, minY, minZ, -1, 0, 0);
        });
    }

//    private final GpuBuffer sproutBorderBuffer = RenderSystem.getDevice()
//            .createBuffer(() -> "Sprout border vertex buffer", 40, 32L * DefaultVertexFormat.POSITION_TEX.getVertexSize());
//    private final RenderSystem.AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(VertexFormat.Mode.QUADS);
//
//    private void buildBuffer(SproutRenderState renderState, PoseStack poseStack) {
//        try (ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized(DefaultVertexFormat.POSITION_TEX.getVertexSize() * 4 * 8)) {
//            BufferBuilder builder = new BufferBuilder(byteBufferBuilder, VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
//
//            AABB bog = new AABB(new BlockPos(Mth.floor(renderState.x), Mth.floor(renderState.y), Mth.floor(renderState.z))).inflate(8);
//            PoseStack.Pose pose = poseStack.last();
//            float minX = (float) (bog.minX - renderState.x);
//            float minY = 0.0F;
//            float minZ = (float) (bog.minZ - renderState.z);
//            float maxX = (float) (bog.maxX - renderState.x);
//            float maxY1 = 50.0F;
//            float maxY2 = -25.0F;
//            float maxZ = (float) (bog.maxZ - renderState.z);
//            quad(builder, pose, minX, maxY1, maxZ, maxX, maxY1, maxZ, maxX, minY, maxZ, minX, minY, maxZ);
//            quad(builder, pose, minX, maxY1, minZ, maxX, maxY1, minZ, maxX, minY, minZ, minX, minY, minZ);
//            quad(builder, pose, maxX, maxY1, minZ, maxX, maxY1, maxZ, maxX, minY, maxZ, maxX, minY, minZ);
//            quad(builder, pose, minX, maxY1, minZ, minX, maxY1, maxZ, minX, minY, maxZ, minX, minY, minZ);
//            quad(builder, pose, minX, maxY2, maxZ, maxX, maxY2, maxZ, maxX, minY, maxZ, minX, minY, maxZ);
//            quad(builder, pose, minX, maxY2, minZ, maxX, maxY2, minZ, maxX, minY, minZ, minX, minY, minZ);
//            quad(builder, pose, maxX, maxY2, minZ, maxX, maxY2, maxZ, maxX, minY, maxZ, maxX, minY, minZ);
//            quad(builder, pose, minX, maxY2, minZ, minX, maxY2, maxZ, minX, minY, maxZ, minX, minY, minZ);
//
//            try (MeshData meshData = builder.buildOrThrow()) {
//                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(sproutBorderBuffer.slice(), meshData.vertexBuffer());
//            }
//
//            needsRebuild = false;
//        }
//    }
//
//    private boolean needsRebuild = true;

    private void renderNameTag(SproutRenderState renderState, Vec3 pos, Component component, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera, float scale) {
        poseStack.pushPose();
        poseStack.scale(scale, scale, scale);
        nodeCollector.submitNameTag(poseStack, pos, 0, component, true, renderState.lightCoords, renderState.distanceToCameraSq, camera);
        poseStack.popPose();
    }

    //    public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4) {
//        vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F);
//        vertex(consumer, pose, x2, y2, z2, 1.0F, 0.0F);
//        vertex(consumer, pose, x3, y3, z3, 1.0F, 1.0F);
//        vertex(consumer, pose, x4, y4, z4, 0.0F, 1.0F);
//    }
//
//    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v) {
//        consumer.addVertex(pose, x, y, z).setUv(u, v);
//    }

    public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, float normalX, float normalY, float normalZ) {
        vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F, normalX, normalY, normalZ);
        vertex(consumer, pose, x2, y2, z2, 1.0F, 0.0F, normalX, normalY, normalZ);
        vertex(consumer, pose, x3, y3, z3, 1.0F, 1.0F, normalX, normalY, normalZ);
        vertex(consumer, pose, x4, y4, z4, 0.0F, 1.0F, normalX, normalY, normalZ);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, float normalX, float normalY, float normalZ) {
        consumer.addVertex(pose, x, y, z).setUv(u, v).setNormal(pose, normalX, normalY, normalZ);
    }

    @Override
    public boolean shouldRender(T livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return true;
    }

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
