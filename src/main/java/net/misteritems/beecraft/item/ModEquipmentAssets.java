package net.misteritems.beecraft.item;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.misteritems.beecraft.Beecraft;

public interface ModEquipmentAssets {
    ResourceKey<EquipmentAsset> POLLEN = createId("pollen");
    ResourceKey<EquipmentAsset> GOLDEN_HONEY = createId("golden_honey");
    ResourceKey<EquipmentAsset> PLATINUM_HONEY = createId("platinum_honey");

    ResourceKey<EquipmentAsset> FUNNY_BOINGLER = createId("funny_boingler");
    ResourceKey<EquipmentAsset> GLEEBY_GLORBLER = createId("bleeby_glorbler");

    static ResourceKey<EquipmentAsset> createId(String string) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, string));
    }
}