package net.beecraft.mixingainsboro;

import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.entity.equipment.ParaphernaliaSlotGroup;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.apache.commons.lang3.function.TriConsumer;

import java.util.function.BiConsumer;

public interface ModItemStack {
    void beecraft$forEachParaphernaliaModifier(ParaphernaliaSlotGroup slotGroup, TriConsumer<Holder<Attribute>, AttributeModifier, ItemAttributeModifiers.Display> action);

    void beecraft$forEachParaphernaliaModifier(ParaphernaliaSlot slot, BiConsumer<Holder<Attribute>, AttributeModifier> action);
}
