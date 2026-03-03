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

//    public static void handleItemAttributes(LivingEntity entity, ItemStack last, ItemStack stack) {
//        InventoryItemAttributes lastAttributes = last.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
//        InventoryItemAttributes newAttributes = stack.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
//        AttributeMap attributes = entity.getAttributes();
//        Object2ObjectOpenHashMap<Identifier, TrackedInventoryItemAttributeModifierEntryMap> activeInventoryModifiers = ((ModAttributeMap) attributes).beecraft$activeInventoryModifiers();
//        if (lastAttributes != null) {
//            List<InventoryItemAttributes.Entry> modifiers = lastAttributes.modifiers();
//            Identifier identifier = lastAttributes.identifier();
//            TrackedInventoryItemAttributeModifierEntryMap entryMap = activeInventoryModifiers.getOrDefault(identifier, null);
//            if (entryMap != null) {
//                TrackedInventoryItemAttributeModifier trackedModifier = entryMap.trackedEntries.get(modifiers);
//                if (trackedModifier != null) {
//                    trackedModifier.trackedCount--;
//                    if (trackedModifier.trackedCount <= 0) {
//                        entryMap.trackedEntries.remove(modifiers);
//                        for (TrackedInventoryItemAttributeModifier.Entry entry : trackedModifier.entries) {
//                            Holder<Attribute> attribute = entry.attribute();
//                            AttributeModifier modifier = entry.modifier();
//                            AttributeInstance attributeInstance = attributes.getInstance(attribute);
//                            if (attributeInstance != null) attributeInstance.removeModifier(modifier.id());
//                        }
//                        if (!entryMap.trackedEntries.isEmpty()) {
//                            Optional<TrackedInventoryItemAttributeModifier> optional = entryMap.trackedEntries.values().stream().findFirst();
//                            TrackedInventoryItemAttributeModifier chosen = optional.get();
//                            for (TrackedInventoryItemAttributeModifier.Entry entry : chosen.entries) {
//                                Holder<Attribute> attribute = entry.attribute();
//                                AttributeModifier modifier = entry.modifier();
//                                AttributeInstance attributeInstance = attributes.getInstance(attribute);
//                                if (attributeInstance != null) attributeInstance.addOrUpdateTransientModifier(modifier);
//                            }
//                        } else activeInventoryModifiers.remove(identifier);
//                    }
//                }
//            }
//        }
//        if (newAttributes != null) {
//            Identifier identifier = newAttributes.identifier();
//            TrackedInventoryItemAttributeModifierEntryMap entryMap = activeInventoryModifiers.getOrDefault(identifier, null);
//            for (Identifier incompatible : newAttributes.incompatible())
//                if (activeInventoryModifiers.containsKey(incompatible)) return;
//            List<InventoryItemAttributes.Entry> modifiers = newAttributes.modifiers();
//            ArrayList<TrackedInventoryItemAttributeModifier.Entry> entries = new ArrayList<>(modifiers.size());
//            for (InventoryItemAttributes.Entry modifier : modifiers) {
//                RandomSource random = entity.getRandom();
//                AttributeModifier attributeModifier = new AttributeModifier(Beecraft.id(new UUID(random.nextLong(), random.nextLong()).toString()), modifier.amount(), modifier.operation());
//                entries.add(new TrackedInventoryItemAttributeModifier.Entry(modifier.attribute(), attributeModifier));
//            }
//            if (entryMap == null) {
//                entryMap = new TrackedInventoryItemAttributeModifierEntryMap();
//                entryMap.trackedEntries.put(ImmutableList.copyOf(modifiers), new TrackedInventoryItemAttributeModifier(1, entries));
//                activeInventoryModifiers.put(identifier, entryMap);
//
//                for (TrackedInventoryItemAttributeModifier.Entry entry : entries) {
//                    Holder<Attribute> attribute = entry.attribute();
//                    AttributeModifier modifier = entry.modifier();
//                    AttributeInstance attributeInstance = attributes.getInstance(attribute);
//                    if (attributeInstance != null) attributeInstance.addOrUpdateTransientModifier(modifier);
//                }
//            } else {
//                TrackedInventoryItemAttributeModifier trackedModifier = entryMap.trackedEntries.get(modifiers);
//                if (trackedModifier != null) trackedModifier.trackedCount++;
//                else entryMap.trackedEntries.put(ImmutableList.copyOf(modifiers), new TrackedInventoryItemAttributeModifier(1, entries));
//            }
//        }
//    }

//    public static void handleItemAttributes(LivingEntity entity, ItemStack last, ItemStack stack) {
//        InventoryItemAttributes lastAttributes = last.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
//        InventoryItemAttributes newAttributes = stack.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
//        AttributeMap attributes = entity.getAttributes();
//        Object2ObjectOpenHashMap<Identifier, TrackedInventoryItemAttributeModifier> activeInventoryModifiers = ((ModAttributeMap) attributes).beecraft$activeInventoryModifiers();
//        if (lastAttributes != null) {
//            Identifier identifier = lastAttributes.identifier();
//            TrackedInventoryItemAttributeModifier trackedEntry = activeInventoryModifiers.getOrDefault(identifier, null);
//            if (trackedEntry != null) {
//                trackedEntry.trackedCount--;
//                if (trackedEntry.trackedCount <= 0) {
//                    activeInventoryModifiers.remove(identifier);
//                    for (TrackedInventoryItemAttributeModifier.Entry entry : trackedEntry.entries) {
//                        Holder<Attribute> attribute = entry.attribute();
//                        AttributeModifier modifier = entry.modifier();
//                        AttributeInstance attributeInstance = attributes.getInstance(attribute);
//                        if (attributeInstance != null) attributeInstance.removeModifier(modifier.id());
//                    }
//                }
//            }
//        }
//        if (newAttributes != null) {
//            Identifier identifier = newAttributes.identifier();
//            TrackedInventoryItemAttributeModifier trackedEntry = activeInventoryModifiers.getOrDefault(identifier, null);
//            if (trackedEntry == null) {
//                for (Identifier incompatible : newAttributes.incompatible())
//                    if (activeInventoryModifiers.containsKey(incompatible)) return;
//                List<InventoryItemAttributes.Entry> modifiers = newAttributes.modifiers();
//                ArrayList<TrackedInventoryItemAttributeModifier.Entry> entries = new ArrayList<>(modifiers.size());
//                for (InventoryItemAttributes.Entry modifier : modifiers) {
//                    RandomSource random = entity.getRandom();
//                    Holder<Attribute> attribute = modifier.attribute();
//                    AttributeInstance attributeInstance = attributes.getInstance(attribute);
//                    AttributeModifier attributeModifier = new AttributeModifier(Beecraft.id(new UUID(random.nextLong(), random.nextLong()).toString()), modifier.amount(), modifier.operation());
//                    attributeInstance.addOrUpdateTransientModifier(attributeModifier);
//                    entries.add(new TrackedInventoryItemAttributeModifier.Entry(modifier.attribute(), attributeModifier));
//                }
//                trackedEntry = new TrackedInventoryItemAttributeModifier(1, entries);
//                activeInventoryModifiers.put(identifier, trackedEntry);
//            } else {
//                trackedEntry.trackedCount++;
//            }
//        }
//    }
}
