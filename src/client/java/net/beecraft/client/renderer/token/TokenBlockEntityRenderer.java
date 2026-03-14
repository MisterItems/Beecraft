package net.beecraft.client.renderer.token;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.beecraft.Beecraft;
import net.beecraft.block.entity.custom.TokenBlockEntity;
import net.beecraft.client.BeecraftClient;
import net.beecraft.client.renderer.ModRenderTypes;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@Environment(EnvType.CLIENT)
public record TokenBlockEntityRenderer(BlockEntityRendererProvider.Context context) implements BlockEntityRenderer<TokenBlockEntity, TokenRenderState> {
    public static final Identifier RING = Beecraft.id("textures/entity/token/ring.png");

    @Override
    public TokenRenderState createRenderState() {
        return new TokenRenderState();
    }

    @Override
    public void extractRenderState(TokenBlockEntity blockEntity, TokenRenderState renderState, float partialTick, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPosition, breakProgress);
        LivingEntity owner = blockEntity.getOwner();
        if (owner != null) {
            renderState.ownerDisplayName = owner.getDisplayName();
            renderState.ownerUUID = owner.getUUID();
        } else {
            renderState.ownerDisplayName = null;
            renderState.ownerUUID = null;
        }
    }

    @Override
    public void submit(TokenRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState camera) {
        Component displayName = renderState.ownerDisplayName;
        int ringColor = BeecraftClient.config.tokenRingColor.value;
        UUID ownerUUID = renderState.ownerUUID;
        if (ARGB.alpha(ringColor) != 0 && (ownerUUID == null || ownerUUID.equals(Minecraft.getInstance().player.getUUID()))) {
            poseStack.pushPose();
            poseStack.translate(0.5F, 0.5F, 0.5F);
            nodeCollector.submitCustomGeometry(
                    poseStack,
                    ModRenderTypes.BOOM.apply(RING),
                    new SubmitNodeCollector.CustomGeometryRenderer() {
                        @Override
                        public void render(PoseStack.Pose pose, VertexConsumer vertexConsumer) {
                            AABB bog = new AABB(-0.5, 0, -0.5, 0.5, 0, 0.5);
                            float minX = (float) (bog.minX);
                            float minY = (float) (bog.minY);
                            float minZ = (float) (bog.minZ);
                            float maxX = (float) (bog.maxX);
                            float maxZ = (float) (bog.maxZ);
                            quad(vertexConsumer, pose, minX, minY, minZ, maxX, minY, minZ, maxX, minY, maxZ, minX, minY, maxZ, ringColor);
                        }

                        public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, int color) {
                            vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F, color);
                            vertex(consumer, pose, x2, y2, z2, 1.0F, 0.0F, color);
                            vertex(consumer, pose, x3, y3, z3, 1.0F, 1.0F, color);
                            vertex(consumer, pose, x4, y4, z4, 0.0F, 1.0F, color);
                        }

                        private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int color) {
                            consumer.addVertex(pose, x, y, z).setUv(u, v).setColor(color);
                        }
                    }
            );
            poseStack.popPose();
        }
        if (displayName != null && (Minecraft.getInstance().player.getUUID().equals(ownerUUID) || BeecraftClient.config.otherTokenNames.value)) {
            nodeCollector.submitNameTag(
                    poseStack,
                    new Vec3(0.5, 0.5, 0.5),
                    0,
                    displayName,
                    !BeecraftClient.config.translucentTokenNames.value,
                    renderState.lightCoords,
                    camera.pos.distanceToSqr(Vec3.atCenterOf(renderState.blockPos)),
                    camera
            );
        }
    }
}