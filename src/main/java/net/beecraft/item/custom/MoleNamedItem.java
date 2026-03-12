package net.beecraft.item.custom;

import net.beecraft.item.component.ModComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class MoleNamedItem extends DescriptionItem {
    public MoleNamedItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @Override
    public Component getName(ItemStack stack) {
        return stack.get(ModComponents.MOLE_TYPE).createNameComponent().append(" ").append(super.getName(stack));
    }
}
