package net.beecraft.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.List;
import java.util.function.Consumer;

public class DescriptionItem extends Item {
    public List<Component> description;

    public DescriptionItem(Properties properties, List<String> description) {
        super(properties);
        this.description = description.stream().map(string -> (Component) Component.literal(string)).toList();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        for (Component line : description) tooltipAdder.accept(line);
    }
}
