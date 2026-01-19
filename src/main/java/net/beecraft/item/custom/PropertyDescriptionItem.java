package net.beecraft.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.function.Consumer;

public class PropertyDescriptionItem<T extends Comparable<T>> extends BlockItem {
    public final Property<T> blockStateProperty;

    public PropertyDescriptionItem(Block block, Properties properties, Property<T> blockStateProperty) {
        super(block, properties);
        this.blockStateProperty = blockStateProperty;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        BlockItemStateProperties state = stack.get(DataComponents.BLOCK_STATE);
        T value = state != null ? state.get(blockStateProperty) : getBlock().defaultBlockState().getValue(blockStateProperty);
        if (value != null) tooltipAdder.accept(Component.literal("§7" + blockStateProperty.getName(value)));
    }
}
