package net.misteritems.beecraft.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.misteritems.beecraft.block.entity.custom.TokenBlockEntity;
import org.joml.Matrix4f;

@Environment(EnvType.CLIENT)
public record TokenBlockEntityRenderer(BlockEntityRendererProvider.Context context) implements BlockEntityRenderer<TokenBlockEntity> {
    @Override
    public void render(TokenBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        LivingEntity owner = blockEntity.getOwner();
        if (owner != null) {
            Component displayName = owner.getDisplayName();
            if (displayName != null) {
                String stringName = displayName.getString();
                renderNameTag(new Vec3(0.5, 0.5, 0.5), displayName.copy().append(stringName.charAt(stringName.length() - 1) == 's' ? "'" : "'s"), poseStack, bufferSource, packedLight, 0.02F);
            }
        }
    }

    private void renderNameTag(Vec3 pos, Component component, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, float scale) {
        poseStack.pushPose();
        poseStack.translate(pos.x, pos.y + 0.5, pos.z);
        poseStack.mulPose(context.getBlockEntityRenderDispatcher().camera.rotation());
        poseStack.scale(scale, -scale, scale);
        Matrix4f matrix4f = poseStack.last().pose();
        Font font = context.getFont();
        float f = (float) (-font.width(component)) / 2.0F;
        int k = (int) (Minecraft.getInstance().options.getBackgroundOpacity(0.25F) * 255.0F) << 24;
        font.drawInBatch(component, f, 0, -2130706433, false, matrix4f, multiBufferSource, Font.DisplayMode.SEE_THROUGH, k, packedLight);
        font.drawInBatch(component, f, 0, -1, false, matrix4f, multiBufferSource, Font.DisplayMode.NORMAL, 0, LightTexture.lightCoordsWithEmission(packedLight, 2));
        poseStack.popPose();
    }
}