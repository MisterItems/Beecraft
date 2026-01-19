package net.beecraft.item.custom;

import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.Paraphernalia;
import net.beecraft.item.component.ModComponents;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.List;

public class ParaphernaliaItem extends DescriptionItem {
    public ParaphernaliaItem(ParaphernaliaSlot slot, Holder<SoundEvent> equipSound, ResourceKey<EquipmentAsset> assetId, Item.Properties properties, List<String> description) {
        super(properties.component(ModComponents.PARAPHERNALIA, Paraphernalia.builder(slot).setEquipSound(equipSound).setAsset(assetId).build()).stacksTo(1), description);
    }
}
