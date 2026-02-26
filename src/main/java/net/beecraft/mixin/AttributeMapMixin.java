package net.beecraft.mixin;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.mixingainsboro.ModAttributeMap;
import net.beecraft.util.TrackedInventoryItemAttributeModifier;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AttributeMap.class)
public abstract class AttributeMapMixin implements ModAttributeMap {
    @Unique
    private final Object2ObjectOpenHashMap<Identifier, TrackedInventoryItemAttributeModifier> activeInventoryModifiers = new Object2ObjectOpenHashMap<>();

    @Override
    public Object2ObjectOpenHashMap<Identifier, TrackedInventoryItemAttributeModifier> beecraft$activeInventoryModifiers() {
        return activeInventoryModifiers;
    }
}
