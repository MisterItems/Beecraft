package net.beecraft.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.block.entity.custom.HoneyConverterBlockEntity;
import net.beecraft.client.renderer.ModModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

@Environment(EnvType.CLIENT)
public final class HoneyConverterBlockEntityRenderer implements BlockEntityRenderer<HoneyConverterBlockEntity, HoneyConverterRenderState> {
    public static final Identifier TEXTURE = Beecraft.id("textures/entity/honey_converter/honey_converter.png");
    private final MaterialSet materials;
    private final HoneyConverterModel model;

    public HoneyConverterBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        materials = context.materials();
        model = new HoneyConverterModel(context.bakeLayer(ModModelLayers.HONEY_CONVERTER));
    }

    @Override
    public HoneyConverterRenderState createRenderState() {
        return new HoneyConverterRenderState();
    }

    @Override
    public void extractRenderState(HoneyConverterBlockEntity blockEntity, HoneyConverterRenderState renderState, float partialTick, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPosition, breakProgress);
        renderState.animating = blockEntity.getAnimating();
        renderState.ageInTicks = blockEntity.animateTicks + partialTick;
    }

    @Override
    public void submit(HoneyConverterRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);

        if (renderState.animating) {
            poseStack.translate(0.0F, 0.5F, 0.0F);

            Vector3f vec = new Vector3f(0, 1, 0)
                    .rotateX(0.05F)
                    .rotateY(Mth.DEG_TO_RAD * renderState.ageInTicks * 20.0F);
            poseStack.mulPose(
                    new Matrix4f()
                            .rotateX((float) Math.atan2(vec.z, vec.y))
                            .rotateZ((float) Math.atan2(vec.x, vec.y))
            );

            poseStack.scale(1.0F, 1.0F + (1.0F + Mth.sin(renderState.ageInTicks * 0.5F)) * 0.025F, 1.0F);
            poseStack.translate(0.0F, -0.5F, 0.0F);
        }

        poseStack.translate(0.0F, -1.0F, 0.0F);

        nodeCollector.submitModel(
                model,
                Unit.INSTANCE,
                poseStack,
                model.renderType(TEXTURE),
                renderState.lightCoords,
                OverlayTexture.NO_OVERLAY,
                0,
                renderState.breakProgress
        );
        poseStack.popPose();
    }

    @Environment(EnvType.CLIENT)
    public static class HoneyConverterModel extends Model<Unit> {
        public HoneyConverterModel(ModelPart root) {
            super(root, RenderTypes::entityCutoutNoCull);
        }

        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();
            partdefinition.addOrReplaceChild("root", CubeListBuilder.create().texOffs(0, 18).addBox(-16.0F, -6.0F, 0.0F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
                    .texOffs(56, 36).addBox(-14.0F, -2.0F, 2.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 0).addBox(-16.0F, -10.0F, 0.0F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 36).addBox(-15.0F, -8.0F, 1.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 52).addBox(-15.0F, -4.0F, 1.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
                    .texOffs(64, 24).addBox(-15.0F, -13.0F, 1.0F, 10.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(56, 50).addBox(-15.0F, -13.0F, 5.0F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 75).addBox(-15.0F, -16.0F, 2.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                    .texOffs(78, 31).addBox(-15.0F, -15.0F, 3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(72, 76).addBox(-15.0F, -16.0F, 9.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(68, 81).addBox(-15.0F, -15.0F, 10.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                    .texOffs(52, 70).addBox(-15.0F, -14.0F, 11.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(32, 82).addBox(-15.0F, -14.0F, 4.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                    .texOffs(56, 63).addBox(-5.0F, -13.0F, 1.0F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                    .texOffs(52, 76).addBox(-2.0F, -15.0F, 4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(62, 76).addBox(-2.0F, -16.0F, 3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(14, 75).addBox(-2.0F, -16.0F, 9.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                    .texOffs(60, 81).addBox(-2.0F, -15.0F, 10.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                    .texOffs(8, 82).addBox(-2.0F, -14.0F, 11.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                    .texOffs(76, 81).addBox(-2.0F, -14.0F, 5.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 82).addBox(-13.0F, -15.0F, 1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(38, 82).addBox(-13.0F, -14.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(82, 76).addBox(-7.0F, -14.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(64, 31).addBox(-8.0F, -16.0F, 1.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(14, 81).addBox(-14.0F, -16.0F, 1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(50, 81).addBox(-7.0F, -15.0F, 1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 68).addBox(-11.0F, -13.0F, 11.0F, 10.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(64, 12).addBox(-5.0F, -16.0F, 2.0F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
                    .texOffs(28, 74).addBox(-11.0F, -16.0F, 11.0F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                    .texOffs(64, 0).addBox(-14.0F, -16.0F, 5.0F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
                    .texOffs(28, 68).addBox(-14.0F, -16.0F, 2.0F, 9.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                    .texOffs(64, 33).addBox(-7.0F, -16.0F, 14.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(38, 80).addBox(-14.0F, -16.0F, 14.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(24, 82).addBox(-13.0F, -15.0F, 14.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(52, 68).addBox(-11.0F, -14.0F, 14.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(44, 82).addBox(-7.0F, -14.0F, 14.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(26, 80).addBox(-8.0F, -15.0F, 14.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 24.0F, -8.0F));

            return LayerDefinition.create(meshdefinition, 128, 128);
        }
    }
}