package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.Beecraft;
import net.beecraft.client.renderer.ModRenderTypes;
import net.beecraft.tag.ModItemTags;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EquipmentLayerRenderer.class)
public abstract class EquipmentLayerRendererMixin {
    @Unique
    private static final Identifier CELESTIAL = Beecraft.id("textures/entity/celestial.png");

    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;", ordinal = 0))
    private RenderType changeRenderType(Identifier location, Operation<RenderType> original, @Local(ordinal = 0, argsOnly = true) ItemStack itemStack) {
        if (itemStack.is(ModItemTags.TRANSLUCENT_ARMOR))
            return RenderTypes.armorTranslucent(location);
        else if (itemStack.is(ModItemTags.CELESTIAL_ARMOR))
            return ModRenderTypes.CELESTIAL.apply(CELESTIAL, location);
        return original.call(location);
    }
}
