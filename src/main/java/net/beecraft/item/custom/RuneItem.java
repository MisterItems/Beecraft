package net.beecraft.item.custom;

import net.beecraft.item.RuneEntry;
import net.beecraft.item.component.ModComponents;
import net.beecraft.util.RomanNumber;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class RuneItem extends DescriptionItem {
    public RuneItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @Override
    public Component getName(ItemStack stack) {
        RuneEntry entry = stack.get(ModComponents.RUNE_ENTRY);
        if (entry != null)
            return Component.literal("Rune of ")
                    .append(Component.translatable("runetype.beecraft." + entry.type().getSerializedName() + ".name"))
                    .append(Component.literal(" " + RomanNumber.toRoman(entry.tier()))
                    );

        return super.getName(stack);
    }
}
