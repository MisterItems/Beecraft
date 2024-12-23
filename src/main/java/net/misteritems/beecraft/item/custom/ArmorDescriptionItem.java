package net.misteritems.beecraft.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.List;

public class ArmorDescriptionItem extends ArmorItem {
    public List<String> description;

    public ArmorDescriptionItem(ArmorMaterial armorMaterial, ArmorType armorType, Properties properties, List<String> description) {
        super(armorMaterial, armorType, properties);
        this.description = description;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, tooltipContext, list, tooltipFlag);
        for (String line : description) {
            list.add(Component.literal(line));
        }
    }
}
