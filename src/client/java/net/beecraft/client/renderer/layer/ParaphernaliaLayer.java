package net.beecraft.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.client.mixingainsboro.ModHumanoidRenderState;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.Paraphernalia;
import net.beecraft.item.component.ModComponents;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.world.item.ItemStack;

@Environment(EnvType.CLIENT)
public class ParaphernaliaLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>, A extends HumanoidModel<S>> extends RenderLayer<S, M> {
    private final ParaphernaliaModelSet<A> modelSet;
    private final EquipmentLayerRenderer equipmentRenderer;

    public ParaphernaliaLayer(RenderLayerParent<S, M> renderer, ParaphernaliaModelSet<A> modelSet, EquipmentLayerRenderer equipmentRenderer) {
        super(renderer);
        this.modelSet = modelSet;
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
    public void submit(PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, S renderState, float yRot, float xRot) {
        renderParaphernalia(poseStack, nodeCollector, ((ModHumanoidRenderState) renderState).beecraft$getBelt(), ParaphernaliaSlot.BELT, packedLight, renderState);
        renderParaphernalia(poseStack, nodeCollector, ((ModHumanoidRenderState) renderState).beecraft$getGloves(), ParaphernaliaSlot.GLOVES, packedLight, renderState);
    }

    private void renderParaphernalia(PoseStack poseStack, SubmitNodeCollector nodeCollector, ItemStack item, ParaphernaliaSlot slot, int packedLight, S renderState) {
        Paraphernalia paraphernalia = item.get(ModComponents.PARAPHERNALIA);
        if (paraphernalia != null && shouldRender(paraphernalia, slot)) {
            A humanoidModel = getArmorModel(renderState, slot);
            EquipmentClientInfo.LayerType layerType = EquipmentClientInfo.LayerType.HUMANOID;
            equipmentRenderer
                    .renderLayers(
                            layerType,
                            paraphernalia.assetId().orElseThrow(),
                            humanoidModel,
                            renderState,
                            item,
                            poseStack,
                            nodeCollector,
                            packedLight,
                            renderState.outlineColor
                    );
        }
    }

    private A getArmorModel(S renderState, ParaphernaliaSlot slot) {
        return modelSet.get(slot);
    }
}
