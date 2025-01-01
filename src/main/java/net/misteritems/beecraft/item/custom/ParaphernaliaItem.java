package net.misteritems.beecraft.item.custom;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.Paraphernalia;
import net.misteritems.beecraft.item.component.ModComponents;

import java.util.List;

public class ParaphernaliaItem extends DescriptionItem {
    public ParaphernaliaItem(ParaphernaliaSlot slot, Holder<SoundEvent> equipSound, ResourceKey<EquipmentAsset> assetId, Item.Properties properties, List<String> description) {
        super(properties.component(ModComponents.PARAPHERNALIA, Paraphernalia.builder(slot).setEquipSound(equipSound).setAsset(assetId).build()), description);
    }
}
