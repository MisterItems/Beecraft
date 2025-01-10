package net.misteritems.beecraft.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.misteritems.beecraft.Beecraft;

public class ModItemTags {
    public static final TagKey<Item> UNDROPPABLE = create("undroppable");
    public static final TagKey<Item> SOULBOUND = create("soulbound");
    public static final TagKey<Item> TELEKINETIC = create("telekinetic");
    public static final TagKey<Item> AUTO_COMPACTING = create("auto_compacting");

    private static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name));
    }
}
