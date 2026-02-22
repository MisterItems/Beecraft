package net.beecraft.block.entity.custom;

import it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.crafting.BeecraftingIngredient;
import net.beecraft.crafting.BeecraftingPattern;
import net.beecraft.crafting.BeecraftingRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.List;
import java.util.Optional;
import java.util.SortedSet;

public class BeecraftingTableBlockEntity extends BlockEntity {
    public final SortedSet<Holder<BeecraftingRecipe>> unlockedRecipes = new ObjectAVLTreeSet<>((first, second) -> {
        Optional<ResourceKey<BeecraftingRecipe>> optionalFirstKey = first.unwrapKey();
        Optional<ResourceKey<BeecraftingRecipe>> optionalSecondKey = second.unwrapKey();
        if (optionalFirstKey.isEmpty() || optionalSecondKey.isEmpty()) return 0;
        Identifier firstId = optionalFirstKey.get().identifier();
        Identifier secondId = optionalSecondKey.get().identifier();
        BeecraftingRecipe firstRecipe = first.value();
        BeecraftingRecipe secondRecipe = second.value();
        BeecraftingPattern firstPattern = firstRecipe.pattern();
        BeecraftingPattern secondPattern = secondRecipe.pattern();
        if (firstPattern.ingredientCount() != secondPattern.ingredientCount()) return firstId.compareTo(secondId);
        Optional<BeecraftingIngredient>[] firstGrid = firstPattern.ingredients();
        Optional<BeecraftingIngredient>[] secondGrid = secondPattern.ingredients();
        int highestFirstCount = 0;
        int highestSecondCount = 0;
        for (int index = 0; index < firstGrid.length; index++) {
            Optional<BeecraftingIngredient> firstIngredient = firstGrid[index];
            Optional<BeecraftingIngredient> secondIngredient = secondGrid[index];
            boolean firstPresent = firstIngredient.isPresent();
            boolean secondPresent = secondIngredient.isPresent();
            if (firstPresent != secondPresent || (firstPresent && !firstIngredient.get().values().equals(secondIngredient.get().values()))) return firstId.compareTo(secondId);
            if (firstPresent) {
                int firstCount = firstIngredient.get().count();
                if (firstCount > highestFirstCount) highestFirstCount = firstCount;
            }
            if (secondPresent) {
                int secondCount = secondIngredient.get().count();
                if (secondCount > highestSecondCount) highestSecondCount = secondCount;
            }
        }
        int comparison = Integer.compare(highestSecondCount, highestFirstCount);
        return comparison == 0 ? firstId.compareTo(secondId) : comparison;
    });

    public BeecraftingTableBlockEntity(BlockPos pos, BlockState blockState) {
        this(ModBlockEntities.BEECRAFTING_TABLE, pos, blockState);
    }

    public BeecraftingTableBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("unlocked_recipes", BeecraftingRecipe.CODEC.listOf(), List.copyOf(unlockedRecipes));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        unlockedRecipes.clear();
        input.read("unlocked_recipes", BeecraftingRecipe.CODEC.listOf()).ifPresent(unlockedRecipes::addAll);
    }
}
