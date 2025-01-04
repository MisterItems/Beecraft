package net.misteritems.beecraft.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Shadow
    public abstract void setTarget(@Nullable UUID target);

    @Inject(method = "setThrower", at = @At("TAIL"))
    private void alwaysSetTarget(Entity thrower, CallbackInfo ci) {
        if (thrower instanceof Player) setTarget(thrower.getUUID());
    }
}
