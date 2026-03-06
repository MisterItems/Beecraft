package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.beecraft.Beecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.function.Consumer;

@Mixin(ItemAttributeModifiers.Display.Default.class)
public abstract class ItemAttributeModifiersDisplayDefaultMixin {
    @WrapMethod(method = "apply")
    private void wrap_apply(Consumer<Component> output, @Nullable Player player, Holder<Attribute> attribute, AttributeModifier modifier, Operation<Void> original) {
        if (!Beecraft.MOD_ID.equals(attribute.unwrapKey().get().identifier().getNamespace()))
            original.call(output, player, attribute, modifier);
    }
}
