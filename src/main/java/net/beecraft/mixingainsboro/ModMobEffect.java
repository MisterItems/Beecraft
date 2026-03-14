package net.beecraft.mixingainsboro;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public interface ModMobEffect {
    ModMobEffect beecraft$addAttributeModifier(Holder<Attribute> holder, Identifier identifier, double amount, AttributeModifier.Operation operation);
}
