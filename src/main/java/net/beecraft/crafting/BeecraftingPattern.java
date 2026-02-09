package net.beecraft.crafting;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import java.util.Map;

public record BeecraftingPattern(BeecraftingIngredient[] pattern, Map<Character, BeecraftingIngredient> definitions) {
    public static BeecraftingPattern readPattern(Map<Character, BeecraftingIngredient> definitions, String... pattern) {
        BeecraftingIngredient[] positions = new BeecraftingIngredient[pattern[0].length() * pattern.length];
        for (int z = 0; z < pattern.length; z++) {
            String zSlice = pattern[z];
            int width = zSlice.length();
            for (int x = 0; x < width; x++) {
                char c = zSlice.charAt(x);
                BeecraftingIngredient ingredient;
                if (c != ' ') ingredient = definitions.get(c);
                else ingredient = BeecraftingIngredient.EMPTY;
                positions[x + width * z] = ingredient;
            }
        }
        return new BeecraftingPattern(positions, definitions);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private int patternIndex = 0;
        private final String[] pattern = new String[3];
        private final Map<Character, BeecraftingIngredient> definitions = new Object2ObjectOpenHashMap<>();

        public Builder pattern(String line) {
            if (patternIndex >= 3 || line.length() != 3) throwWrongBmi();
            pattern[patternIndex++] = line;
            return this;
        }

        public Builder define(char c, HolderSet<Item> values, int count) {
            definitions.put(c, new BeecraftingIngredient(values, count));
            return this;
        }

        public Builder define(char c, Holder<Item> holder, int count) {
            return define(c, HolderSet.direct(holder), count);
        }

        public Builder define(char c, ItemLike item, int count) {
            return define(c, item.asItem().builtInRegistryHolder(), count);
        }

        public BeecraftingPattern build() {
            if (patternIndex < 3) throwWrongBmi();
            return readPattern(definitions, pattern);
        }

        private static void throwWrongBmi() {
            throw new IllegalStateException("Beecrafting pattern has wrong bmi!");
        }
    }
}
