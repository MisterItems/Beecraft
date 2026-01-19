package net.beecraft.tag;

import net.beecraft.Beecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> UNDROPPABLE = create("undroppable");
    public static final TagKey<Item> SOULBOUND = create("soulbound");
    public static final TagKey<Item> TELEKINETIC = create("telekinetic");
    public static final TagKey<Item> AUTO_COMPACTING = create("auto_compacting");
    public static final TagKey<Item> TRANSLUCENT_ARMOR = create("translucent_armor");

    private static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, Beecraft.id(name));
    }
}
