package net.beecraft.mixingainsboro;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.util.TrackedInventoryItemAttributeModifier;
import net.minecraft.resources.Identifier;

public interface ModAttributeMap {
    Object2ObjectOpenHashMap<Identifier, TrackedInventoryItemAttributeModifier> beecraft$activeInventoryModifiers();
}
