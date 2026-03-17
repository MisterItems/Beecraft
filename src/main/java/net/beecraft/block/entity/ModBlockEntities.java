package net.beecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.beecraft.Beecraft;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Util;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.slf4j.Logger;

import java.util.Set;

public class ModBlockEntities {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final BlockEntityType<TokenBlockEntity> TOKEN = register("token", TokenBlockEntity::new, ModBlocks.TOKEN);
    public static final BlockEntityType<SeedlingBlockEntity> SEEDLING = register("seedling", SeedlingBlockEntity::new, ModBlocks.SEEDLING);
    public static final BlockEntityType<ToolForceFieldBlockEntity> TOOL_FORCE_FIELD = register("tool_force_field", ToolForceFieldBlockEntity::new, ModBlocks.TOOL_FORCE_FIELD);
    public static final BlockEntityType<HoneyConverterBlockEntity> HONEY_CONVERTER = register("honey_converter", HoneyConverterBlockEntity::new, ModBlocks.HONEY_CONVERTER);
    public static final BlockEntityType<BeecraftingTableBlockEntity> BEECRAFTING_TABLE = register("beecrafting_table", BeecraftingTableBlockEntity::new, ModBlocks.BEECRAFTING_TABLE);
    public static final BlockEntityType<BeecraftingRecipeBookBlockEntity> BEECRAFTING_RECIPE_BOOK = register("beecrafting_recipe_book", BeecraftingRecipeBookBlockEntity::new, ModBlocks.BEECRAFTING_RECIPE_BOOK);
    public static final BlockEntityType<DenseSlimeBlockEntity> DENSE_SLIME = register("dense_slime", DenseSlimeBlockEntity::new, ModBlocks.DENSE_SLIME);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name, BlockEntityType.BlockEntitySupplier<? extends T> blockEntitySupplier, Block... blocks
    ) {
        if (blocks.length == 0) {
            LOGGER.warn("Block entity type {} requires at least one valid block to be defined!", name);
        }

        Util.fetchChoiceType(References.BLOCK_ENTITY, name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Beecraft.id(name), new BlockEntityType<>(blockEntitySupplier, Set.of(blocks)));
    }

    public static void init() {
    }
}
