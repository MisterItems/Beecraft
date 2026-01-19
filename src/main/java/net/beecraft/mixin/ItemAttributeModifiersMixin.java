package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.entity.equipment.ParaphernaliaSlotGroup;
import net.beecraft.mixingainsboro.ModItemAttributeEntry;
import net.beecraft.mixingainsboro.ModItemAttributes;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.apache.commons.lang3.function.TriConsumer;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.function.BiConsumer;

@Mixin(ItemAttributeModifiers.class)
public abstract class ItemAttributeModifiersMixin implements ModItemAttributes {
    @Shadow
    @Final
    private List<ItemAttributeModifiers.Entry> modifiers;

    @WrapOperation(method = "forEach(Lnet/minecraft/world/entity/EquipmentSlotGroup;Lorg/apache/commons/lang3/function/TriConsumer;)V", at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/world/entity/EquipmentSlotGroup;equals(Ljava/lang/Object;)Z"))
    private boolean nullCheckEquals1(@Nullable EquipmentSlotGroup instance, Object o, Operation<Boolean> original) {
        return instance != null && original.call(instance, o);
    }

    @WrapOperation(method = "forEach(Lnet/minecraft/world/entity/EquipmentSlotGroup;Ljava/util/function/BiConsumer;)V", at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/world/entity/EquipmentSlotGroup;equals(Ljava/lang/Object;)Z"))
    private boolean nullCheckEquals2(@Nullable EquipmentSlotGroup instance, Object o, Operation<Boolean> original) {
        return instance != null && original.call(instance, o);
    }

    @WrapOperation(method = "forEach(Lnet/minecraft/world/entity/EquipmentSlot;Ljava/util/function/BiConsumer;)V", at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/world/entity/EquipmentSlotGroup;test(Lnet/minecraft/world/entity/EquipmentSlot;)Z"))
    private boolean nullCheckTest1(@Nullable EquipmentSlotGroup instance, EquipmentSlot slot, Operation<Boolean> original) {
        return instance != null && original.call(instance, slot);
    }

    @Override
    public void beecraft$forEachParaphernalia(ParaphernaliaSlotGroup slotGroup, TriConsumer<Holder<Attribute>, AttributeModifier, ItemAttributeModifiers.Display> action) {
        for (ItemAttributeModifiers.Entry entry : modifiers)
            if (((ModItemAttributeEntry) (Object) entry).beecraft$getParaphernaliaSlot() == slotGroup)
                action.accept(entry.attribute(), entry.modifier(), entry.display());
    }

    @Override
    public void beecraft$forEachParaphernalia(ParaphernaliaSlotGroup slotGroup, BiConsumer<Holder<Attribute>, AttributeModifier> action) {
        for (ItemAttributeModifiers.Entry entry : modifiers)
            if (((ModItemAttributeEntry) (Object) entry).beecraft$getParaphernaliaSlot() == slotGroup)
                action.accept(entry.attribute(), entry.modifier());
    }

    @Override
    public void beecraft$forEachParaphernalia(ParaphernaliaSlot slot, BiConsumer<Holder<Attribute>, AttributeModifier> action) {
        for (ItemAttributeModifiers.Entry entry : modifiers) {
            ParaphernaliaSlotGroup group = ((ModItemAttributeEntry) (Object) entry).beecraft$getParaphernaliaSlot();
            if (group != null && group.test(slot)) action.accept(entry.attribute(), entry.modifier());
        }
    }
}
