package net.misteritems.beecraft.item;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public interface ModEquipmentAssets {
    ResourceKey<EquipmentAsset> POLLEN = createId("pollen");
    ResourceKey<EquipmentAsset> GOLDEN_HONEY = createId("golden_honey");
    ResourceKey<EquipmentAsset> PLATINUM_HONEY = createId("platinum_honey");


    static ResourceKey<EquipmentAsset> createId(String string) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.withDefaultNamespace(string));
    }
}