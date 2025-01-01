package net.misteritems.beecraft.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.client.screen.HoneyPackScreen;
import net.misteritems.beecraft.menu.DisplacedSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin extends Screen {
    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"))
    private void fixWidgetMouseReleased(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        if (((Object) this) instanceof HoneyPackScreen) super.mouseReleased(mouseX, mouseY, button);
    }

    @Inject(method = "renderSlot", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0))
    private void renderDisplacedSlot(GuiGraphics guiGraphics, Slot slot, CallbackInfo ci, @Local(ordinal = 0) ItemStack itemStack) {
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0.0F, 0.0F, 90.0F);
        if (slot.isActive() && slot instanceof DisplacedSlot displacedSlot) {
            ResourceLocation resourceLocation = displacedSlot.beecraft$getSlotIcon();
            if (resourceLocation != null) guiGraphics.blitSprite(RenderType::guiTextured, resourceLocation, slot.x - 1, slot.y - 1, 18, 18);
        }
        guiGraphics.pose().popPose();
    }
}
