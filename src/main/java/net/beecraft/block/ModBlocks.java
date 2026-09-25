package net.beecraft.block;

import net.beecraft.Beecraft;
import net.beecraft.block.custom.*;
import net.minecraft.SharedConstants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class ModBlocks {
    public static final Block POLLEN_SINGLE = register("pollen_single",
            properties -> new PollenBlock(properties, 5, 1),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1F)
                    .sound(SoundType.MOSS)
                    .noCollision()
    );
    public static final Block POLLEN_DOUBLE = register("pollen_double",
            properties -> new PollenBlock(properties, 7, 2),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1F)
                    .sound(SoundType.MOSS)
                    .noCollision()
    );
    public static final Block POLLEN_TRIPLE = register("pollen_triple",
            properties -> new PollenBlock(properties, 10, 3),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1F)
                    .sound(SoundType.MOSS)
                    .noCollision()
    );
    public static final Block POLLEN_QUADRUPLE = register("pollen_quadruple",
            properties -> new PollenBlock(properties, 13, 4),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1F)
                    .sound(SoundType.MOSS)
                    .noCollision()
    );
    public static final Block POLLEN_QUINTUPLE = register("pollen_quintuple",
            properties -> new PollenBlock(properties, 16, 5),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1F)
                    .sound(SoundType.MOSS)
                    .noCollision()
    );

    public static final Block SLIME_LAYER = register("slime_layer",
            SlimeLayerBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .instabreak()
                    .sound(SoundType.SLIME_BLOCK)
                    .noCollision()
    );

    public static final Block REDSTONE_LAYER = register("redstone_layer",
            RedstoneLayerBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.STONE)
                    .noCollision()
    );

    public static final Block TOKEN = register("token",
            TokenBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .sound(SoundType.STONE)
                    .noCollision()
                    .noTerrainParticles()
    );

    public static final Block BEE_FORCE_FIELD = register("bee_force_field",
            BeeForceFieldBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noLootTable()
                    .isSuffocating(Blocks::never)
    );

    public static final Block TOOL_FORCE_FIELD = register("tool_force_field",
            ToolForceFieldBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .noLootTable()
                    .isSuffocating(Blocks::never)
    );

    public static final Block ATOMIC_LAYER = register("atomic_layer",
            AtomicLayerBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .sound(SoundType.STONE)
                    .noCollision()
                    .noTerrainParticles()
    );

    public static final Block SEEDLING = register("seedling",
            SeedlingBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(1.5F)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .sound(SoundType.MOSS)
                    .noCollision()
    );

    public static final Block HONEY_CONVERTER = register("honey_converter",
            HoneyConverterBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(-1.0F, SharedConstants.MAXIMUM_BLOCK_EXPLOSION_RESISTANCE)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
    );

    public static final Block HONEY_ATM = register("honey_atm",
            HoneyATMBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(-1.0F, SharedConstants.MAXIMUM_BLOCK_EXPLOSION_RESISTANCE)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
    );

    public static final Block BEECRAFTING_TABLE = register(
            "beecrafting_table",
            BeecraftingTableBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(-1.0F, SharedConstants.MAXIMUM_BLOCK_EXPLOSION_RESISTANCE)
                    .sound(SoundType.WOOD)
    );

    public static final Block BEECRAFTING_RECIPE_BOOK = register(
            "beecrafting_recipe_book",
            BeecraftingRecipeBookBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(-1.0F, SharedConstants.MAXIMUM_BLOCK_EXPLOSION_RESISTANCE)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
    );

    public static final Block RUNE_TABLE = register(
            "rune_table",
            RuneTableBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(-1.0F, SharedConstants.MAXIMUM_BLOCK_EXPLOSION_RESISTANCE)
                    .sound(SoundType.WOOD)
    );

    public static final Block BLENDER = register("blender",
            BlenderBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(-1.0F, SharedConstants.MAXIMUM_BLOCK_EXPLOSION_RESISTANCE)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
    );

    public static final Block MOLEHILL = register("molehill",
            MolehillBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(0.5F)
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.ROOTED_DIRT)
                    .noOcclusion()
    );

    public static final Block DENSE_SLIME = register("dense_slime",
            DenseSlimeBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(0.25F)
                    .mapColor(MapColor.COLOR_ORANGE)
                    .sound(SoundType.CORAL_BLOCK)
                    .noCollision()
    );

    public static final Block WEATHER_FORECAST = register("weather_forecast",
            WeatherForecastBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(0.25F)
                    .mapColor(MapColor.COLOR_ORANGE)
                    .sound(SoundType.CORAL_BLOCK)
    );

    /// ////////////////////////////////////////////
    public static Block register(ResourceKey<Block> resourceKey, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties) {
        Block block = function.apply(properties.setId(resourceKey));
        return Registry.register(BuiltInRegistries.BLOCK, resourceKey, block);
    }

    public static Block register(ResourceKey<Block> resourceKey, BlockBehaviour.Properties properties) {
        return register(resourceKey, Block::new, properties);
    }

    private static ResourceKey<Block> blockID(String name) {
        return ResourceKey.create(Registries.BLOCK, Beecraft.id(name));
    }

    private static Block register(String string, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties) {
        return register(blockID(string), function, properties);
    }

    private static Block register(String string, BlockBehaviour.Properties properties) {
        return register(string, Block::new, properties);
    }

    public static void init() {
    }
}
