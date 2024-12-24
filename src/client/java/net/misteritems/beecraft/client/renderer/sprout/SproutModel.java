package net.misteritems.beecraft.client.renderer.sprout;// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.misteritems.beecraft.Beecraft;

public class SproutModel extends EntityModel<SproutRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "sprout"), "main");

    public SproutModel(ModelPart root) {
        super(root.getChild("root"));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -9.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 15).addBox(-2.7F, -15.0F, -1.7F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(12, 9).addBox(-3.3F, -21.0F, -1.2F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(16, 25).addBox(-3.0F, -25.0F, -0.7F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 25).addBox(-6.0F, -5.0F, 0.0F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.715F, -30.3388F, -0.8F, -2.4761F, -0.1999F, -0.0479F));
        root.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 7).addBox(-6.0F, -5.0F, 0.0F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.915F, -29.6388F, -0.5F, -2.3199F, -0.082F, 0.0822F));
        root.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 31).addBox(-2.0F, -4.0F, 0.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.015F, -28.1388F, -0.4F, -2.0249F, 0.0192F, 0.305F));
        root.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(32, 3).addBox(-2.0F, -4.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.785F, -26.2388F, -2.2F, -1.496F, -0.0899F, 2.6375F));
        root.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, -4.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.315F, -27.4388F, -1.9F, -1.7805F, 0.0192F, 0.305F));
        root.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(8, 31).addBox(-2.0F, -4.0F, 0.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.115F, -27.8388F, -0.4F, -1.9376F, 0.0192F, 0.305F));
        root.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(28, 30).addBox(-2.0F, -3.0F, 0.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.985F, -26.9388F, 0.0F, -1.2227F, 0.0262F, 2.5968F));
        root.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(16, 0).addBox(-6.0F, -5.0F, 0.0F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.385F, -30.5388F, -1.6F, -0.9682F, -0.1653F, 3.0805F));
        root.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(16, 19).addBox(-6.0F, -5.0F, 0.0F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.185F, -29.0388F, -1.6F, -1.0496F, -0.0371F, 2.8509F));
        root.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(28, 13).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -24.7F, -0.5F, -1.5708F, 0.0F, 2.3998F));
        root.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(28, 25).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2F, -25.0F, -1.5F, -1.7101F, 0.0097F, 0.5927F));
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(SproutRenderState renderState) {
        super.setupAnim(renderState);
    }
}