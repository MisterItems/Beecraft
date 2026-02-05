package net.beecraft.util;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.List;
import java.util.function.Consumer;

public class ItemUtils {
    public static Item.Properties addAttributes(Item.Properties properties, List<ItemAttributeModifiers.Entry> list) {
        DataComponentMap.Builder components = properties.components;
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        if (components.contains(DataComponents.ATTRIBUTE_MODIFIERS)) {
            ItemAttributeModifiers attributes = components.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
            for (ItemAttributeModifiers.Entry modifier : attributes.modifiers())
                builder.add(modifier.attribute(), modifier.modifier(), modifier.slot(), modifier.display());
        }
        for (ItemAttributeModifiers.Entry entry : list)
            builder.add(entry.attribute(), entry.modifier(), entry.slot(), entry.display());
        properties.attributes(builder.build());
        return properties;
    }

    public static Item.Properties apply(Item.Properties properties, Consumer<Item.Properties> consumer) {
        consumer.accept(properties);
        return properties;
    }
}
