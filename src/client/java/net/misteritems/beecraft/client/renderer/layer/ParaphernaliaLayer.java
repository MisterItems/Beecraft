package net.misteritems.beecraft.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.client.mixingainsboro.ModHumanoidRenderState;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.Paraphernalia;
import net.misteritems.beecraft.item.component.ModComponents;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public class ParaphernaliaLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>, A extends HumanoidModel<S>> extends RenderLayer<S, M> {
    private final A model;
    private final EquipmentLayerRenderer equipmentRenderer;

    public ParaphernaliaLayer(RenderLayerParent<S, M> renderLayerParent, A model, EquipmentLayerRenderer equipmentRenderer) {
        super(renderLayerParent);
        this.model = model;
        this.equipmentRenderer = equipmentRenderer;
    }

    public static boolean shouldRender(ItemStack itemStack, ParaphernaliaSlot slot) {
        Paraphernalia paraphernalia = itemStack.get(ModComponents.PARAPHERNALIA);
        return paraphernalia != null && shouldRender(paraphernalia, slot);
    }

    private static boolean shouldRender(Paraphernalia paraphernalia, ParaphernaliaSlot slot) {
        return paraphernalia.assetId().isPresent() && paraphernalia.slot() == slot;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, S humanoidRenderState, float yRot, float xRot) {
        renderParaphernalia(
                poseStack, multiBufferSource, ((ModHumanoidRenderState) humanoidRenderState).beecraft$getBelt(), ParaphernaliaSlot.BELT, packedLight, model
        );
        renderParaphernalia(
                poseStack, multiBufferSource, ((ModHumanoidRenderState) humanoidRenderState).beecraft$getGloves(), ParaphernaliaSlot.GLOVES, packedLight, model
        );
    }

    private void renderParaphernalia(PoseStack poseStack, MultiBufferSource multiBufferSource, ItemStack itemStack, ParaphernaliaSlot slot, int i, A humanoidModel) {
        Paraphernalia paraphernalia = itemStack.get(ModComponents.PARAPHERNALIA);
        if (paraphernalia != null && shouldRender(paraphernalia, slot)) {
            getParentModel().copyPropertiesTo(humanoidModel);
            humanoidModel.body.offsetScale(new Vector3f(0.1F));
            setPartVisibility(humanoidModel, slot);
            equipmentRenderer.renderLayers(EquipmentClientInfo.LayerType.HUMANOID, paraphernalia.assetId().orElseThrow(), humanoidModel, itemStack, poseStack, multiBufferSource, i);
        }
    }

    protected void setPartVisibility(A model, ParaphernaliaSlot slot) {
        model.setAllVisible(false);
        switch (slot) {
            case BELT:
                model.body.visible = true;
                model.leftLeg.visible = true;
                model.rightLeg.visible = true;
                break;
            case GLOVES:
                model.rightArm.visible = true;
                model.leftArm.visible = true;
                break;
        }
    }
}
