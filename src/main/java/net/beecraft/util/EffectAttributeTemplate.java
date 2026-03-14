package net.beecraft.util;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public record EffectAttributeTemplate(Holder<Attribute> attribute, Identifier id, double amount, AttributeModifier.Operation operation) {
    public AttributeModifier create(int level) {
        return new AttributeModifier(id, amount * (level + 1), operation);
    }
}