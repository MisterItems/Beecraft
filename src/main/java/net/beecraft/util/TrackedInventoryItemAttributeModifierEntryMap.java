package net.beecraft.util;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.item.component.custom.InventoryItemAttributes;

import java.util.List;

public class TrackedInventoryItemAttributeModifierEntryMap {
    public final Object2ObjectOpenHashMap<List<InventoryItemAttributes.Entry>, TrackedInventoryItemAttributeModifier> trackedEntries;

    public TrackedInventoryItemAttributeModifierEntryMap() {
        this.trackedEntries = new Object2ObjectOpenHashMap<>();
    }
}
