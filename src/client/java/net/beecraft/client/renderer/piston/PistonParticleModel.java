package net.beecraft.client.renderer.piston;

import net.beecraft.client.particle.type.group.PistonParticleGroup;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class PistonParticleModel extends Model<PistonParticleGroup.PistonParticleRenderState> {
    private final ModelPart base;
    private final ModelPart head;

    public PistonParticleModel(ModelPart root) {
        super(root.getChild("root"), RenderTypes::entityCutoutNoCull);
        this.base = this.root.getChild("base");
        this.head = this.root.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -16.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 25).addBox(-1.0F, -15.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(PistonParticleGroup.PistonParticleRenderState renderState) {
        super.setupAnim(renderState);
        float fraction = Math.min(1.0F, (1.0F - renderState.lifetime() / renderState.maxLifetime()) * 8.0F);
        head.y = fraction * 7.0F;
    }
}