package net.misteritems.beecraft.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class DescriptionItem extends Item {
    public List<String> description;

    public DescriptionItem(Properties properties, List<String> description) {
        super(properties);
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
