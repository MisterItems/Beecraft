package net.misteritems.beecraft.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.tag.ModItemTags;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin extends Entity {
    public ItemEntityMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Shadow
    public abstract void setTarget(@Nullable UUID target);

    @Shadow
    @Nullable
    public UUID target = null;

    @Shadow
    public abstract ItemStack getItem();

    @Inject(method = "setThrower", at = @At("TAIL"))
    private void alwaysSetTarget(Entity thrower, CallbackInfo ci) {
        if (thrower instanceof Player) setTarget(thrower.getUUID());
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/item/ItemEntity;getX()D", ordinal = 0))
    private void tick(CallbackInfo ci) {
        if (target != null && !level().isClientSide && getItem().is(ModItemTags.TELEKINETIC)) {
            Player player = level().getPlayerByUUID(target);
            if (player != null) moveTo(player.position());
        }
    }
}
