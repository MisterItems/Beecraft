package net.misteritems.beecraft.client.mixin;

import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.client.mixingainsboro.ModHumanoidRenderState;
import net.misteritems.beecraft.client.renderer.layer.ParaphernaliaLayer;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidMobRenderer.class)
public abstract class HumanoidMobRendererMixin {
    @Inject(method = "extractHumanoidRenderState", at = @At("TAIL"))
    private static void extractParaphernalia(LivingEntity entity, HumanoidRenderState renderState, float partialTick, ItemModelResolver itemModelResolver, CallbackInfo ci) {
        ModHumanoidRenderState modRenderState = (ModHumanoidRenderState) renderState;
        modRenderState.beecraft$setBelt(getParaphernaliaIfRenderable(entity, ParaphernaliaSlot.BELT));
        modRenderState.beecraft$setGloves(getParaphernaliaIfRenderable(entity, ParaphernaliaSlot.GLOVES));
    }

    @Unique
    private static ItemStack getParaphernaliaIfRenderable(LivingEntity livingEntity, ParaphernaliaSlot slot) {
        if (!(livingEntity instanceof ModPlayer player)) return ItemStack.EMPTY;
        ItemStack itemStack = player.beecraft$getParaphernalia(slot);
        return ParaphernaliaLayer.shouldRender(itemStack, slot) ? itemStack.copy() : ItemStack.EMPTY;
    }
}
