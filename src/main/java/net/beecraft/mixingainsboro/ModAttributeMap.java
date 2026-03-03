package net.beecraft.mixingainsboro;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.util.TrackedInventoryItemAttributeModifier;
import net.minecraft.resources.Identifier;

import java.util.List;

public interface ModAttributeMap {
    Object2ObjectOpenHashMap<Identifier, List<TrackedInventoryItemAttributeModifier.Entry>> beecraft$activeInventoryModifiers();
}
