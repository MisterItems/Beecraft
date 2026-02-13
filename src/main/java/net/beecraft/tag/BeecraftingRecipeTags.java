package net.beecraft.tag;

import net.beecraft.Beecraft;
import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.crafting.BeecraftingRecipes;
import net.minecraft.tags.TagKey;

public class BeecraftingRecipeTags {
    public static final TagKey<BeecraftingRecipe> JAMS = create("jams");
    public static final TagKey<BeecraftingRecipe> POWDERS = create("powders");

    private static TagKey<BeecraftingRecipe> create(String name) {
        return TagKey.create(BeecraftingRecipes.REGISTRY_KEY, Beecraft.id(name));
    }
}
