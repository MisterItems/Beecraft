package net.beecraft.client.renderer.honeyconverter;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.block.entity.custom.TokenBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

@Environment(EnvType.CLIENT)
public record TokenBlockEntityRenderer(BlockEntityRendererProvider.Context context) implements BlockEntityRenderer<TokenBlockEntity, TokenRenderState> {
    @Override
    public TokenRenderState createRenderState() {
        return new TokenRenderState();
    }

    @Override
    public void extractRenderState(TokenBlockEntity blockEntity, TokenRenderState renderState, float partialTick, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPosition, breakProgress);
        LivingEntity owner = blockEntity.getOwner();
        renderState.ownerDisplayName = owner != null ? owner.getDisplayName() : null;
    }

    @Override
    public void submit(TokenRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState cameraRenderState) {
        Component displayName = renderState.ownerDisplayName;
        if (displayName != null) {
            nodeCollector.submitNameTag(
                    poseStack,
                    new Vec3(0.5, 0.5, 0.5),
                    0,
                    displayName,
                    false,
                    renderState.lightCoords,
                    cameraRenderState.pos.distanceToSqr(Vec3.atCenterOf(renderState.blockPos)),
                    cameraRenderState
            );
        }
    }
}