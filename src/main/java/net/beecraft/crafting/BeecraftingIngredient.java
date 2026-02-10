package net.beecraft.crafting;

import net.minecraft.core.HolderSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public record BeecraftingIngredient(HolderSet<Item> values, int count) {
    public static boolean testOptional(Optional<BeecraftingIngredient> optionalIngredient, ItemStack itemStack) {
        if (optionalIngredient.isEmpty()) return itemStack.isEmpty();
        BeecraftingIngredient ingredient = optionalIngredient.get();
        return itemStack.is(ingredient.values) && itemStack.getCount() >= ingredient.count();
    }
}
