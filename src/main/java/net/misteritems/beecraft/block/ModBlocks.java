package net.misteritems.beecraft.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.block.custom.*;

import java.util.function.Function;

public class ModBlocks {
    public static final Block POLLEN = register("pollen",
            PollenBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1F)
                    .sound(SoundType.MOSS)
                    .noCollission()
    );

    public static final Block SLIME_LAYER = register("slime_layer",
            SlimeLayerBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .instabreak()
                    .sound(SoundType.SLIME_BLOCK)
                    .noCollission()
    );

    public static final Block REDSTONE_LAYER = register("redstone_layer",
            RedstoneLayerBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .sound(SoundType.STONE)
                    .noCollission()
    );

    public static final Block TOKEN = register("token",
            TokenBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .sound(SoundType.STONE)
                    .noCollission()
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

    public static final Block ATOMIC_LAYER = register("atomic_layer",
            AtomicLayerBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .sound(SoundType.STONE)
                    .noCollission()
                    .noTerrainParticles()
    );

    public static final Block SEEDLING = register("seedling",
            SeedlingBlock::new,
            BlockBehaviour.Properties.of()
                    .strength(1.5F)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .sound(SoundType.MOSS)
                    .noCollission()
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
        return ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name));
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
