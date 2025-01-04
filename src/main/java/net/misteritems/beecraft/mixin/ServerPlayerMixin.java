package net.misteritems.beecraft.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import net.misteritems.beecraft.tag.ModItemTags;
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

    @WrapOperation(method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"))
    private boolean undroppable(Level instance, Entity entity, Operation<Boolean> original, ItemStack droppedItem, boolean dropAround, boolean includeThrowerName) {
        ItemEntity itemEntity = (ItemEntity) entity;
        if (droppedItem.is(ModItemTags.UNDROPPABLE)) {
            ItemStack cur = getItemInHand(InteractionHand.MAIN_HAND);
            if (!includeThrowerName || cur.getCount() != 0) {
                if (includeThrowerName && cur.equals(itemEntity.getItem()) && cur.getCount() < cur.getMaxStackSize() && itemEntity.getItem().getCount() == 1) {
                    cur.setCount(cur.getCount() + 1);
                    setItemInHand(InteractionHand.MAIN_HAND, cur);
                } else if (!getInventory().add(itemEntity.getItem())) return original.call(instance, entity);
            } else setItemInHand(InteractionHand.MAIN_HAND, itemEntity.getItem());
            return false;
        }
        return original.call(instance, entity);
    }

    @WrapMethod(method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;")
    private ItemEntity attributeDrop(ItemStack droppedItem, boolean dropAround, boolean includeThrowerName, Operation<ItemEntity> original) {
        return original.call(droppedItem, dropAround, true);
    }
}
