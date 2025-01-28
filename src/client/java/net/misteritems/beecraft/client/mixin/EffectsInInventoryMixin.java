package net.misteritems.beecraft.client.mixin;

import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(EffectsInInventory.class)
public abstract class EffectsInInventoryMixin {
    @ModifyConstant(method = "getEffectName", constant = @Constant(intValue = 9))
    private int modifyMaxTranslatedLevel(int constant) {
        return 99;
    }
}
