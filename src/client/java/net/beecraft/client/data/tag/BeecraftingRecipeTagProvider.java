package net.beecraft.client.data.tag;

import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.crafting.BeecraftingRecipes;
import net.beecraft.tag.BeecraftingRecipeTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.TagAppender;

import java.util.concurrent.CompletableFuture;

public class BeecraftingRecipeTagProvider extends FabricTagProvider.FabricValueLookupTagProvider<BeecraftingRecipe> {
    public BeecraftingRecipeTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, BeecraftingRecipes.REGISTRY_KEY, registriesFuture, recipe -> BeecraftingRecipes.REGISTRY.wrapAsHolder(recipe).unwrapKey().orElseThrow());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        TagAppender<BeecraftingRecipe, BeecraftingRecipe> jamBuilder = valueLookupBuilder(BeecraftingRecipeTags.JAMS);
        for (Holder<BeecraftingRecipe> jam : BeecraftingRecipes.JAMS) jamBuilder.add(jam.value());
        TagAppender<BeecraftingRecipe, BeecraftingRecipe> powderBuilder = valueLookupBuilder(BeecraftingRecipeTags.POWDERS);
        for (Holder<BeecraftingRecipe> powder : BeecraftingRecipes.POWDERS) powderBuilder.add(powder.value());
        TagAppender<BeecraftingRecipe, BeecraftingRecipe> jellyInfusionBuilder = valueLookupBuilder(BeecraftingRecipeTags.JELLY_INFUSIONS);
        for (Holder<BeecraftingRecipe> jellyInfusion : BeecraftingRecipes.JELLY_INFUSIONS) jellyInfusionBuilder.add(jellyInfusion.value());
    }
}
