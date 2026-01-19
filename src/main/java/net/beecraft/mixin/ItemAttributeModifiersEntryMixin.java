package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.datafixers.Products;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Function4;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.entity.equipment.ParaphernaliaSlotGroup;
import net.beecraft.mixingainsboro.ModItemAttributeEntry;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;
import java.util.function.Function;

@Mixin(ItemAttributeModifiers.Entry.class)
public abstract class ItemAttributeModifiersEntryMixin implements ModItemAttributeEntry {
    @Unique
    private @Nullable ParaphernaliaSlotGroup paraphernaliaSlot = null;

    @Override
    public void beecraft$setParaphernaliaSlot(@Nullable ParaphernaliaSlotGroup slot) {
        paraphernaliaSlot = slot;
    }

    @Override
    public @Nullable ParaphernaliaSlotGroup beecraft$getParaphernaliaSlot() {
        return paraphernaliaSlot;
    }

    @WrapOperation(method = "method_57488", remap = false, at = @At(value = "INVOKE:FIRST", target = "Lcom/mojang/datafixers/Products$P4;apply(Lcom/mojang/datafixers/kinds/Applicative;Lcom/mojang/datafixers/util/Function4;)Lcom/mojang/datafixers/kinds/App;"))
    private static App<RecordCodecBuilder.Mu<ItemAttributeModifiers.Entry>, ItemAttributeModifiers.Entry> addParaphernaliaToCodec(Products.P4<RecordCodecBuilder.Mu<ItemAttributeModifiers.Entry>, Holder<Attribute>, AttributeModifier, EquipmentSlotGroup, ItemAttributeModifiers.Display> group, Applicative<RecordCodecBuilder.Mu<ItemAttributeModifiers.Entry>, ?> instance, Function4<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup, ItemAttributeModifiers.Display, ItemAttributeModifiers.Entry> function, Operation<App<RecordCodecBuilder.Mu<ItemAttributeModifiers.Entry>, ItemAttributeModifiers.Entry>> original) {
        return group.and(ExtraCodecs.optionalEmptyMap(ParaphernaliaSlotGroup.CODEC).optionalFieldOf("beecraft_paraphernalia_slot", Optional.empty()).forGetter(entry -> Optional.ofNullable(((ModItemAttributeEntry) (Object) entry).beecraft$getParaphernaliaSlot()))).apply(instance, (attribute, modifier, slotGroup, display, paraphernaliaSlot) -> {
            ItemAttributeModifiers.Entry entry = function.apply(attribute, modifier, slotGroup, display);
            paraphernaliaSlot.ifPresent(value -> ((ModItemAttributeEntry) (Object) entry).beecraft$setParaphernaliaSlot(value));
            return entry;
        });
    }

    @WrapOperation(method = "<clinit>", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/network/codec/StreamCodec;composite(Lnet/minecraft/network/codec/StreamCodec;Ljava/util/function/Function;Lnet/minecraft/network/codec/StreamCodec;Ljava/util/function/Function;Lnet/minecraft/network/codec/StreamCodec;Ljava/util/function/Function;Lnet/minecraft/network/codec/StreamCodec;Ljava/util/function/Function;Lcom/mojang/datafixers/util/Function4;)Lnet/minecraft/network/codec/StreamCodec;"))
    private static StreamCodec<RegistryFriendlyByteBuf, ItemAttributeModifiers.Entry> addParaphernaliaToStreamCodec(StreamCodec<? super RegistryFriendlyByteBuf, Holder<Attribute>> codec1, Function<ItemAttributeModifiers.Entry, Holder<Attribute>> getter1, StreamCodec<? super RegistryFriendlyByteBuf, AttributeModifier> codec2, Function<ItemAttributeModifiers.Entry, AttributeModifier> getter2, StreamCodec<? super RegistryFriendlyByteBuf, EquipmentSlotGroup> codec3, Function<ItemAttributeModifiers.Entry, EquipmentSlotGroup> getter3, StreamCodec<? super RegistryFriendlyByteBuf, ItemAttributeModifiers.Display> codec4, Function<ItemAttributeModifiers.Entry, ItemAttributeModifiers.Display> getter4, Function4<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup, ItemAttributeModifiers.Display, ItemAttributeModifiers.Entry> factory, Operation<StreamCodec<RegistryFriendlyByteBuf, ItemAttributeModifiers.Entry>> original) {
        StreamCodec<RegistryFriendlyByteBuf, ItemAttributeModifiers.Entry> streamCodec = original.call(codec1, getter1, codec2, getter2, codec3, getter3, codec4, getter4, factory);
        return StreamCodec.composite(
                streamCodec, entry -> entry,
                ParaphernaliaSlotGroup.STREAM_CODEC, entry -> ((ModItemAttributeEntry) (Object) entry).beecraft$getParaphernaliaSlot(),
                (entry, paraphernaliaSlotGroup) -> {
                    ((ModItemAttributeEntry) (Object) entry).beecraft$setParaphernaliaSlot(paraphernaliaSlotGroup);
                    return entry;
                }
        );
    }
}
