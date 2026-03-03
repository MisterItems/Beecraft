package net.beecraft.crafting;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public record BlenderIngredient(Holder<Item> value, int count, @Nullable Predicate<ItemStack> predicate) {
    public BlenderIngredient(Holder<Item> value, int count) {
        this(value, count, null);
    }
}
