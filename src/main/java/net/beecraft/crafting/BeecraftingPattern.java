package net.beecraft.crafting;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public record BeecraftingPattern(int width, int height, Optional<BeecraftingIngredient>[] ingredients, Map<Character, BeecraftingIngredient> definitions, int ingredientCount) {
    public boolean matches(CraftingInput input) {
        if (input.ingredientCount() == ingredientCount) {
            if (input.width() == width && input.height() == height) {
                for (int x = 0; x < width; x++) {
                    for (int y = 0; y < height; y++) {
                        int index = x + width * y;
                        ItemStack inputItem = input.getItem(index);
                        Optional<BeecraftingIngredient> ingredient = ingredients[index];
                        if (!BeecraftingIngredient.testOptional(ingredient, inputItem)) return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static BeecraftingPattern readPattern(Map<Character, BeecraftingIngredient> definitions, String... pattern) {
        int height = pattern.length;
        int width = pattern[0].length();
        @SuppressWarnings("unchecked")
        Optional<BeecraftingIngredient>[] positions = new Optional[width * height];
        for (int z = 0; z < height; z++) {
            String zSlice = pattern[z];
            for (int x = 0; x < width; x++) {
                char c = zSlice.charAt(x);
                Optional<BeecraftingIngredient> ingredient;
                if (c != ' ') ingredient = Optional.of(definitions.get(c));
                else ingredient = Optional.empty();
                positions[x + width * z] = ingredient;
            }
        }
        int ingredientCount = 0;
        for (Optional<BeecraftingIngredient> ingredient : positions) if (ingredient.isPresent()) ingredientCount++;
        return new BeecraftingPattern(width, height, positions, definitions, ingredientCount);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final ArrayList<String> pattern = new ArrayList<>(3);
        private final Map<Character, BeecraftingIngredient> definitions = new Object2ObjectOpenHashMap<>();

        public Builder pattern(String line) {
            if (pattern.size() >= 3 || line.length() > 3) throwWrongBmi();
            pattern.add(line);
            return this;
        }

        public Builder define(char c, HolderSet<Item> values, int count, @Nullable Predicate<ItemStack> predicate, @Nullable ItemStack recipeBookExample) {
            definitions.put(c, new BeecraftingIngredient(values, count, predicate, recipeBookExample));
            return this;
        }

        public Builder define(char c, Holder<Item> holder, int count, @Nullable Predicate<ItemStack> predicate, @Nullable ItemStack recipeBookExample) {
            return define(c, HolderSet.direct(holder), count, predicate, recipeBookExample);
        }

        public Builder define(char c, ItemLike item, int count, @Nullable Predicate<ItemStack> predicate, @Nullable ItemStack recipeBookExample) {
            return define(c, item.asItem().builtInRegistryHolder(), count, predicate, recipeBookExample);
        }

        public BeecraftingPattern build() {
            return readPattern(definitions, pattern.toArray(String[]::new));
        }

        private static void throwWrongBmi() {
            throw new IllegalStateException(Util.getRandom(new String[]{
                    "Beecrafting pattern has wrong bmi!",
                    "Beecrafting pattern tastes weird!",
                    "Beecrafting pattern is too blue!",
                    "Beecrafting pattern really drank it!",
                    "Beecrafting pattern is not wet it is slimy!",
            }, RandomSource.create()));
        }
    }
}
