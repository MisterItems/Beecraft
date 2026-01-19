package net.beecraft.client.mixin;

import net.beecraft.menu.DisplacedSlot;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CreativeModeInventoryScreen.SlotWrapper.class)
public abstract class SlotWrapperMixin implements DisplacedSlot {
    @Shadow
    @Final
    Slot target;

    @Nullable
    @Override
    public Identifier beecraft$getSlotIcon() {
        return target instanceof DisplacedSlot displacedSlot ? displacedSlot.beecraft$getSlotIcon() : null;
    }
}
