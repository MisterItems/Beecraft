package net.beecraft.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Util;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.EnumMap;

public interface ModArmorMaterials {
    ArmorMaterial POLLEN = new ArmorMaterial(5, Util.make(new EnumMap<>(ArmorType.class), enumMap -> {
        enumMap.put(ArmorType.BOOTS, 1);
        enumMap.put(ArmorType.LEGGINGS, 1);
        enumMap.put(ArmorType.CHESTPLATE, 2);
        enumMap.put(ArmorType.HELMET, 1);
        enumMap.put(ArmorType.BODY, 1);
    }), 10, SoundEvents.ARMOR_EQUIP_WOLF, 0.0F, 0.0F, ItemTags.STAIRS, ModEquipmentAssets.POLLEN);

    ArmorMaterial GOLDEN_HONEY = new ArmorMaterial(5, Util.make(new EnumMap<>(ArmorType.class), enumMap -> {
        enumMap.put(ArmorType.BOOTS, 2);
        enumMap.put(ArmorType.LEGGINGS, 2);
        enumMap.put(ArmorType.CHESTPLATE, 3);
        enumMap.put(ArmorType.HELMET, 2);
        enumMap.put(ArmorType.BODY, 2);
    }), 10, SoundEvents.ARMOR_EQUIP_WOLF, 0.0F, 0.0F, ItemTags.STAIRS, ModEquipmentAssets.GOLDEN_HONEY);

    ArmorMaterial PLATINUM_HONEY = new ArmorMaterial(5, Util.make(new EnumMap<>(ArmorType.class), enumMap -> {
        enumMap.put(ArmorType.BOOTS, 3);
        enumMap.put(ArmorType.LEGGINGS, 3);
        enumMap.put(ArmorType.CHESTPLATE, 4);
        enumMap.put(ArmorType.HELMET, 7);
        enumMap.put(ArmorType.BODY, 3);
    }), 10, SoundEvents.ARMOR_EQUIP_WOLF, 0.0F, 0.0F, ItemTags.STAIRS, ModEquipmentAssets.PLATINUM_HONEY);

    ArmorMaterial PRISMATIC_WAX = new ArmorMaterial(5, Util.make(new EnumMap<>(ArmorType.class), enumMap -> {
        enumMap.put(ArmorType.BOOTS, 4);
        enumMap.put(ArmorType.LEGGINGS, 5);
        enumMap.put(ArmorType.CHESTPLATE, 6);
        enumMap.put(ArmorType.HELMET, 12);
        enumMap.put(ArmorType.BODY, 4);
    }), 10, SoundEvents.ARMOR_EQUIP_WOLF, 0.0F, 0.0F, ItemTags.STAIRS, ModEquipmentAssets.PRISMATIC_WAX);

    ArmorMaterial CELESTIAL_NECTARINE = new ArmorMaterial(5, Util.make(new EnumMap<>(ArmorType.class), enumMap -> {
        enumMap.put(ArmorType.BOOTS, 5);
        enumMap.put(ArmorType.LEGGINGS, 6);
        enumMap.put(ArmorType.CHESTPLATE, 7);
        enumMap.put(ArmorType.HELMET, 13);
        enumMap.put(ArmorType.BODY, 5);
    }), 10, SoundEvents.ARMOR_EQUIP_WOLF, 0.0F, 0.0F, ItemTags.STAIRS, ModEquipmentAssets.CELESTIAL_NECTARINE);

}
