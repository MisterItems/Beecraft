package net.beecraft.util;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class TrackedInventoryItemAttributeEntry {
    public int trackedCount;
    public final Entry entry;

    public TrackedInventoryItemAttributeEntry(int trackedCount, Entry entry) {
        this.trackedCount = trackedCount;
        this.entry = entry;
    }

    public record Entry(Holder<Attribute> attribute, AttributeModifier modifier) {
    }
}
