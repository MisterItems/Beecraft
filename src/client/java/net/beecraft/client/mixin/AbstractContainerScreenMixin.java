package net.beecraft.client.mixin;

import net.beecraft.menu.DisplacedSlot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin extends Screen {
    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

//    @Inject(method = "mouseReleased", at = @At("HEAD"))
//    private void fixWidgetMouseReleased(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
//        if (((Object) this) instanceof HoneyPackScreen) super.mouseReleased(mouseX, mouseY, button);
//    }

    @Inject(method = "renderSlot", slice = @Slice(
            from = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;recalculateQuickCraftRemaining()V", ordinal = 0),
            to = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V", ordinal = 0)
    ), at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z", ordinal = 0))
    private void renderDisplacedSlot(GuiGraphics guiGraphics, Slot slot, int i, int j, CallbackInfo ci) {
        if (slot.isActive() && slot instanceof DisplacedSlot displacedSlot) {
            Identifier resourceLocation = displacedSlot.beecraft$getSlotIcon();
            if (resourceLocation != null) guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, resourceLocation, slot.x - 1, slot.y - 1, 18, 18);
        }
    }
}
