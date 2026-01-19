package net.beecraft.mixin;

import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends PlayerMixin {
    protected ServerPlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "restoreFrom", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;getEntityData()Lnet/minecraft/network/syncher/SynchedEntityData;", ordinal = 0))
    private void keepPersistentEntityData(ServerPlayer that, boolean keepEverything, CallbackInfo ci) {
        ((ModPlayer) that).beecraft$removeBees();
        for (EntityDataAccessor<?> data : beecraft$getPersistentEntityData()) copyData(data, that);
        beecraft$respawnBees();
    }

    @Unique
    public <T> void copyData(EntityDataAccessor<T> key, ServerPlayer other) {
        getEntityData().set(key, other.getEntityData().get(key));
    }

//    @WrapMethod(method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;")
//    private ItemEntity attributeDrop(ItemStack droppedItem, boolean dropAround, boolean includeThrowerName, Operation<ItemEntity> original) {
//        return original.call(droppedItem, dropAround, true);
//    }
}
