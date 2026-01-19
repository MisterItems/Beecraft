package net.beecraft.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.item.Paraphernalia;
import net.beecraft.item.component.ModComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Inject(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;", ordinal = 1), cancellable = true)
    private void equipParaphernalia(Level level, Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir, @Local(ordinal = 0) ItemStack itemStack) {
        Paraphernalia paraphernalia = itemStack.get(ModComponents.PARAPHERNALIA);
        if (paraphernalia != null) cir.setReturnValue(paraphernalia.swappable() ? paraphernalia.swapWithEquipmentSlot(itemStack, player) : InteractionResult.PASS);
    }
}
