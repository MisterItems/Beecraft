package net.beecraft.block.entity.custom;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.util.ModCodecs;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BeecraftingRecipeBookBlockEntity extends BlockEntity {
    public static final Codec<List<Map.Entry<EntityReference<Player>, Integer>>> PAGES_CODEC = ModCodecs.entryCodec(EntityReference.<Player>codec(), Codec.INT).listOf();
    public final List<Holder<BeecraftingRecipe>> recipes = new ArrayList<>();
    public final Object2IntMap<EntityReference<Player>> pages = new Object2IntOpenHashMap<>();

    public BeecraftingRecipeBookBlockEntity(BlockPos pos, BlockState blockState) {
        this(ModBlockEntities.BEECRAFTING_RECIPE_BOOK, pos, blockState);
    }

    public BeecraftingRecipeBookBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("recipes", BeecraftingRecipe.CODEC.listOf(), List.copyOf(recipes));
        output.store("pages", PAGES_CODEC, pages.entrySet().stream().filter(entry -> entry.getValue() != 0).toList());
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        recipes.clear();
        input.read("recipes", BeecraftingRecipe.CODEC.listOf()).ifPresent(recipes::addAll);
        pages.clear();
        input.read("pages", PAGES_CODEC).ifPresent(value -> {
            for (Map.Entry<EntityReference<Player>, Integer> entry : value)
                pages.put(entry.getKey(), (int) entry.getValue());
        });
    }
}
