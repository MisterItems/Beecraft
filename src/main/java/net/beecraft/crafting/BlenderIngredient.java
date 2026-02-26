package net.beecraft.crafting;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;

public record BlenderIngredient(Holder<Item> value, int count) {
}
