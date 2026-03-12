package net.beecraft.crafting;

import net.minecraft.core.HolderSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Predicate;

public record BeecraftingIngredient(HolderSet<Item> values, int count, @Nullable Predicate<ItemStack> predicate, @Nullable ItemStack recipeBookExample) {
    public static boolean testOptional(Optional<BeecraftingIngredient> optionalIngredient, ItemStack itemStack) {
        if (optionalIngredient.isEmpty()) return itemStack.isEmpty();
        BeecraftingIngredient ingredient = optionalIngredient.get();
        return itemStack.is(ingredient.values) && itemStack.getCount() >= ingredient.count() && (ingredient.predicate == null || ingredient.predicate.test(itemStack));
    }
}
