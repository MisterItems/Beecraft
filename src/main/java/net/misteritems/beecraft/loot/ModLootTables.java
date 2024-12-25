package net.misteritems.beecraft.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import net.misteritems.beecraft.Beecraft;

public class ModLootTables {
    public static final ResourceKey<LootTable> SPROUT_APPLE_BASIC = register("sprout/apple_basic");
    public static final ResourceKey<LootTable> SPROUT_APRICOT_BASIC = register("sprout/apricot_basic");

    private static ResourceKey<LootTable> register(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name));
    }
}
