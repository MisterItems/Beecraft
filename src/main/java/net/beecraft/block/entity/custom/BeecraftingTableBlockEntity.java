package net.beecraft.block.entity.custom;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.crafting.BeecraftingRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.List;
import java.util.Set;

public class BeecraftingTableBlockEntity extends BlockEntity {
    public final Set<Holder<BeecraftingRecipe>> unlockedRecipes = new ObjectOpenHashSet<>();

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
