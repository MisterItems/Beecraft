package net.misteritems.beecraft.client.mixin;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.Slot;
import net.misteritems.beecraft.menu.DisplacedSlot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CreativeModeInventoryScreen.SlotWrapper.class)
public abstract class SlotWrapperMixin implements DisplacedSlot {
    @Shadow
    @Final
    Slot target;

    @Override
    public ResourceLocation beecraft$getSlotIcon() {
        return target instanceof DisplacedSlot displacedSlot ? displacedSlot.beecraft$getSlotIcon() : null;
    }
}
