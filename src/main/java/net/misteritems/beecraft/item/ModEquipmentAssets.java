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
    ResourceKey<EquipmentAsset> PRISMATIC_WAX = createId("prismatic_wax");

    ResourceKey<EquipmentAsset> POLLEN_BELT = createId("pollen_belt");
    ResourceKey<EquipmentAsset> POLLEN_GLOVES = createId("pollen_gloves");

    ResourceKey<EquipmentAsset> GOLDEN_HONEY_BELT = createId("golden_honey_belt");
    ResourceKey<EquipmentAsset> GOLDEN_HONEY_GLOVES = createId("golden_honey_gloves");

    ResourceKey<EquipmentAsset> PLATINUM_HONEY_BELT = createId("platinum_honey_belt");
    ResourceKey<EquipmentAsset> PLATINUM_HONEY_GLOVES = createId("platinum_honey_gloves");

    ResourceKey<EquipmentAsset> PRISMATIC_WAX_BELT = createId("prismatic_wax_belt");
    ResourceKey<EquipmentAsset> PRISMATIC_WAX_GLOVES = createId("prismatic_wax_gloves");

    static ResourceKey<EquipmentAsset> createId(String string) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, string));
    }
}
