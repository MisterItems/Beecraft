package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Codec;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.entity.equipment.ParaphernaliaSlotGroup;
import net.beecraft.item.component.ModComponents;
import net.beecraft.mixingainsboro.ModItemAttributes;
import net.beecraft.mixingainsboro.ModItemStack;
import net.beecraft.util.InitializedItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.level.ItemLike;
import org.apache.commons.lang3.function.TriConsumer;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements DataComponentHolder, ModItemStack {
    @Shadow
    public abstract Item getItem();

    @Shadow
    public abstract <T extends TooltipProvider> void addToTooltip(DataComponentType<T> component, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag tooltipFlag);

    @ModifyExpressionValue(method = "method_57371", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ExtraCodecs;intRange(II)Lcom/mojang/serialization/Codec;", ordinal = 0))
    private static Codec<Integer> un99ify(Codec<Integer> original) {
        return ExtraCodecs.POSITIVE_INT;
    }

    @Inject(method = "<init>(Lnet/minecraft/world/level/ItemLike;ILnet/minecraft/core/component/PatchedDataComponentMap;)V", at = @At("TAIL"))
    private void initializeIfNeeded(ItemLike item, int count, PatchedDataComponentMap components, CallbackInfo ci) {
        if (getItem() instanceof InitializedItem initializedItem) initializedItem.initializeItemStack((ItemStack) (Object) this);
    }

    @Inject(method = "addAttributeTooltips", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/entity/EquipmentSlotGroup;values()[Lnet/minecraft/world/entity/EquipmentSlotGroup;"))
    private void addParaphernaliaAttributeTooltips(Consumer<Component> tooltipAdder, TooltipDisplay tooltipDisplay, @Nullable Player player, CallbackInfo ci) {
        for (ParaphernaliaSlotGroup slotGroup : ParaphernaliaSlotGroup.values()) {
            MutableBoolean mutableBoolean = new MutableBoolean(true);
            beecraft$forEachParaphernaliaModifier(slotGroup, (holder, attributeModifier, display) -> {
                if (display != ItemAttributeModifiers.Display.hidden()) {
                    if (mutableBoolean.isTrue()) {
                        tooltipAdder.accept(CommonComponents.EMPTY);
                        tooltipAdder.accept(Component.translatable("beecraft.item.modifiers." + slotGroup.getSerializedName()).withStyle(ChatFormatting.GRAY));
                        mutableBoolean.setFalse();
                    }
                    display.apply(tooltipAdder, player, holder, attributeModifier);
                }
            });
        }
    }

    @Inject(method = "addDetailsToTooltip", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V"))
    private void addModTooltips(Item.TooltipContext context, TooltipDisplay tooltipDisplay, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> tooltipAdder, CallbackInfo ci) {
        addToTooltip(ModComponents.JELLY_BIAS, context, tooltipDisplay, tooltipAdder, tooltipFlag);
        addToTooltip(ModComponents.RUNE_ENTRY, context, tooltipDisplay, tooltipAdder, tooltipFlag);
    }

    @Override
    public void beecraft$forEachParaphernaliaModifier(ParaphernaliaSlotGroup slotGroup, TriConsumer<Holder<Attribute>, AttributeModifier, ItemAttributeModifiers.Display> action) {
        ItemAttributeModifiers itemAttributeModifiers = getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        ((ModItemAttributes) (Object) itemAttributeModifiers).beecraft$forEachParaphernalia(slotGroup, action);
//        EnchantmentHelper.forEachModifier(
//                this, slotGroup, (holder, attributeModifier) -> action.accept(holder, attributeModifier, ItemAttributeModifiers.Display.attributeModifiers())
//        );
    }

    @Override
    public void beecraft$forEachParaphernaliaModifier(ParaphernaliaSlot slot, BiConsumer<Holder<Attribute>, AttributeModifier> action) {
        ItemAttributeModifiers itemAttributeModifiers = getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        ((ModItemAttributes) (Object) itemAttributeModifiers).beecraft$forEachParaphernalia(slot, action);
//        EnchantmentHelper.forEachModifier(this, slot, action);
    }
}
