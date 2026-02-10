package net.beecraft.tag;

import net.beecraft.Beecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    public static final TagKey<Block> POLLEN_BLOCK = create("pollen_block");

    private static TagKey<Block> create(String name) {
        return TagKey.create(Registries.BLOCK, Beecraft.id(name));
    }
}
