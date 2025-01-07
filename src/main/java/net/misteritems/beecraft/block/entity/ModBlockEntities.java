package net.misteritems.beecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.entity.custom.SeedlingBlockEntity;
import net.misteritems.beecraft.block.entity.custom.TokenBlockEntity;
import org.slf4j.Logger;

import java.util.Set;

public class ModBlockEntities {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final BlockEntityType<TokenBlockEntity> TOKEN = register("token", TokenBlockEntity::new, ModBlocks.TOKEN);
    public static final BlockEntityType<SeedlingBlockEntity> SEEDLING = register("seedling", SeedlingBlockEntity::new, ModBlocks.SEEDLING);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name, BlockEntityType.BlockEntitySupplier<? extends T> blockEntitySupplier, Block... blocks
    ) {
        if (blocks.length == 0) {
            LOGGER.warn("Block entity type {} requires at least one valid block to be defined!", name);
        }

        Util.fetchChoiceType(References.BLOCK_ENTITY, name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), new BlockEntityType<>(blockEntitySupplier, Set.of(blocks)));
    }

    public static void init() {
    }
}
