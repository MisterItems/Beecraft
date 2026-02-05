package net.beecraft.util;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public class TrackedInventoryItemAttributeModifier {
    public int trackedCount;
    public final List<Entry> entries;

    public TrackedInventoryItemAttributeModifier(int trackedCount, List<Entry> entry) {
        this.trackedCount = trackedCount;
        this.entries = entry;
    }

    public record Entry(Holder<Attribute> attribute, AttributeModifier modifier) {
    }
}
