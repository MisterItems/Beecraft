package net.beecraft.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.REDSTONE, Blocks.CRAFTER)
                        .define('#', Items.IRON_INGOT)
                        .define('C', Items.CRAFTING_TABLE)
                        .define('R', Items.REDSTONE)
                        .define('D', Items.DROPPER)
                        .pattern("###")
                        .pattern("#C#")
                        .pattern("RDR")
                        .unlockedBy("has_dropper", this.has(Items.DROPPER))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Recipe Provider";
    }
}