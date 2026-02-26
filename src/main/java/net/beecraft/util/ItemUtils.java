package net.beecraft.util;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.Beecraft;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.component.custom.InventoryItemAttributes;
import net.beecraft.mixingainsboro.ModAttributeMap;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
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

    public static void handleItemAttributes(LivingEntity entity, ItemStack last, ItemStack stack) {
        InventoryItemAttributes lastAttributes = last.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
        InventoryItemAttributes newAttributes = stack.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
        AttributeMap attributes = entity.getAttributes();
        Object2ObjectOpenHashMap<Identifier, TrackedInventoryItemAttributeModifier> activeInventoryModifiers = ((ModAttributeMap) attributes).beecraft$activeInventoryModifiers();
        if (lastAttributes != null) {
            Identifier identifier = lastAttributes.identifier();
            TrackedInventoryItemAttributeModifier trackedEntry = activeInventoryModifiers.getOrDefault(identifier, null);
            if (trackedEntry != null) {
                trackedEntry.trackedCount--;
                if (trackedEntry.trackedCount <= 0) {
                    activeInventoryModifiers.remove(identifier);
                    for (TrackedInventoryItemAttributeModifier.Entry entry : trackedEntry.entries) {
                        Holder<Attribute> attribute = entry.attribute();
                        AttributeModifier modifier = entry.modifier();
                        AttributeInstance attributeInstance = attributes.getInstance(attribute);
                        if (attributeInstance != null) attributeInstance.removeModifier(modifier.id());
                    }
                }
            }
        }
        if (newAttributes != null) {
            Identifier identifier = newAttributes.identifier();
            TrackedInventoryItemAttributeModifier trackedEntry = activeInventoryModifiers.getOrDefault(identifier, null);
            if (trackedEntry == null) {
                for (Identifier incompatible : newAttributes.incompatible())
                    if (activeInventoryModifiers.containsKey(incompatible)) return;
                List<InventoryItemAttributes.Entry> modifiers = newAttributes.modifiers();
                ArrayList<TrackedInventoryItemAttributeModifier.Entry> entries = new ArrayList<>(modifiers.size());
                for (InventoryItemAttributes.Entry modifier : modifiers) {
                    RandomSource random = entity.getRandom();
                    Holder<Attribute> attribute = modifier.attribute();
                    AttributeInstance attributeInstance = attributes.getInstance(attribute);
                    AttributeModifier attributeModifier = new AttributeModifier(Beecraft.id(new UUID(random.nextLong(), random.nextLong()).toString()), modifier.amount(), modifier.operation());
                    attributeInstance.addOrUpdateTransientModifier(attributeModifier);
                    entries.add(new TrackedInventoryItemAttributeModifier.Entry(modifier.attribute(), attributeModifier));
                }
                trackedEntry = new TrackedInventoryItemAttributeModifier(1, entries);
                activeInventoryModifiers.put(identifier, trackedEntry);
            } else {
                trackedEntry.trackedCount++;
            }
        }
    }
}
