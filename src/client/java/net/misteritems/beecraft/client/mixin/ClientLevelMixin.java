package net.misteritems.beecraft.client.mixin;

import com.google.common.collect.ImmutableSet;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.item.Item;
import net.misteritems.beecraft.item.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Set;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "INVOKE", target = "Ljava/util/Set;of(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;", ordinal = 0))
    private static Set<Item> addMarker(Set<Item> original) {
        return ImmutableSet.<Item>builderWithExpectedSize(original.size() + 1).addAll(original).add(ModItems.BEE_FORCE_FIELD).build();
    }
}
