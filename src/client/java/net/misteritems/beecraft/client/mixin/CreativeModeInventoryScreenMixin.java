package net.misteritems.beecraft.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.CreativeModeTab;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.mixingainsboro.ModInventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin {
    @Inject(method = "selectTab", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/NonNullList;get(I)Ljava/lang/Object;", ordinal = 0))
    private void moveParaphernalia(CreativeModeTab tab, CallbackInfo ci, @Local(ordinal = 0) AbstractContainerMenu inventoryMenu, @Local(ordinal = 0) int index, @Local(ordinal = 1) LocalIntRef x, @Local(ordinal = 2) LocalIntRef y) {
        int paraphernaliaStart = ((ModInventoryMenu) inventoryMenu).beecraft$getParaphernaliaStart();
        if (index >= paraphernaliaStart && index < paraphernaliaStart + ParaphernaliaSlot.values().length) {
            x.set(127 + Mth.floorDiv((index - paraphernaliaStart), 2) * 19);
            y.set(33 - ((index - paraphernaliaStart) % 2) * 27);
        }
    }
}
