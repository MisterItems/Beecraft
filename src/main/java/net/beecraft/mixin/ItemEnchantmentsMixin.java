package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.Beecraft;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(ItemEnchantments.class)
public abstract class ItemEnchantmentsMixin {
    @ModifyExpressionValue(method = "addToTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/Enchantment;getFullname(Lnet/minecraft/core/Holder;I)Lnet/minecraft/network/chat/Component;"))
    private Component modifyEnchantName(Component original, @Local(ordinal = 0) Holder<Enchantment> holder) {
        Optional<ResourceKey<Enchantment>> optional = holder.unwrapKey();
        if (optional.isPresent() && optional.get().identifier().getNamespace().equals(Beecraft.MOD_ID))
            return original.copy().withStyle(ChatFormatting.AQUA);
        return original;
    }
}
