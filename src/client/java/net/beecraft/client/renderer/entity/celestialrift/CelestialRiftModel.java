package net.beecraft.client.renderer.entity.celestialrift;

import net.beecraft.Beecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class CelestialRiftModel extends EntityModel<CelestialRiftRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Beecraft.id("celestial_rift"), "main");

    public CelestialRiftModel(ModelPart root) {
        super(root.getChild("root"));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();
        partDefinition.addOrReplaceChild("root", CubeListBuilder.create().texOffs(0, 0).addBox(-32.0F, -32.0F, 0.0F, 64.0F, 64.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        return LayerDefinition.create(meshDefinition, 64, 64);
    }
}