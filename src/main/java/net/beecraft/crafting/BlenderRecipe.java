package net.beecraft.crafting;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.Hash;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;

public record BlenderRecipe(Collection<BlenderIngredient> ingredients, Supplier<ItemStack> result) {
    public static final Codec<Holder<BlenderRecipe>> CODEC = BlenderRecipes.REGISTRY.holderByNameCodec();

    public static Builder builder(Supplier<ItemStack> result) {
        return new Builder(result);
    }

    public static class Builder {
        private final Supplier<ItemStack> result;
        private final Set<BlenderIngredient> ingredients;

        public Builder(Supplier<ItemStack> result) {
            this.result = result;
            this.ingredients = new ObjectOpenCustomHashSet<>(new Hash.Strategy<>() {
                @Override
                public int hashCode(BlenderIngredient o) {
                    return Objects.hashCode(o == null ? null : o.value());
                }

                @Override
                public boolean equals(BlenderIngredient a, BlenderIngredient b) {
                    return Objects.equals(a == null ? null : a.value(), b == null ? null : b.value());
                }
            });
        }

        public Builder add(Holder<Item> value, int count, @Nullable Predicate<ItemStack> predicate) {
            BlenderIngredient ingredient = new BlenderIngredient(value, count, predicate);
            if (ingredients.contains(ingredient))
                throw new IllegalStateException("Duplicate ingredient in blender recipe");
            ingredients.add(ingredient);
            return this;
        }

        public Builder add(ItemLike item, int count, @Nullable Predicate<ItemStack> predicate) {
            return add(item.asItem().builtInRegistryHolder(), count, predicate);
        }

        public Builder add(ItemLike item, int count) {
            return add(item, count, null);
        }

        public BlenderRecipe build() {
            return new BlenderRecipe(ingredients, result);
        }
    }
}
