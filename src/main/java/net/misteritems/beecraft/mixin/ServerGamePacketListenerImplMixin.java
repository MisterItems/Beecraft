package net.misteritems.beecraft.mixin;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerGamePacketListenerImplMixin {
    @ModifyConstant(method = "handleSetCreativeModeSlot", constant = @Constant(intValue = 45, ordinal = 0),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isItemEnabled(Lnet/minecraft/world/flag/FeatureFlagSet;)Z", ordinal = 0)
            )
    )
    private int modifyInventorySize(int constant) {
        return constant + ParaphernaliaSlot.values().length;
    }
}
