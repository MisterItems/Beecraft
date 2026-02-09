package net.beecraft.crafting;

import net.minecraft.core.HolderSet;
import net.minecraft.world.item.Item;

public record BeecraftingIngredient(HolderSet<Item> values, int count) {
    public static final BeecraftingIngredient EMPTY = new BeecraftingIngredient(HolderSet.empty(), 0);
}
