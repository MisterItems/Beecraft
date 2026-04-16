package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.beecraft.item.component.ModComponents;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

import java.util.Optional;

@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {
    @WrapMethod(method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V")
    private void itemSkin(LivingEntity entity, Level level, ItemStack stack, int x, int y, int seed, Operation<Void> original) {
        Optional<ItemStack> skin = stack.get(ModComponents.ITEM_SKIN);
        if (skin != null && skin.isPresent()) stack = skin.get();
        original.call(entity, level, stack, x, y, seed);
    }
}
