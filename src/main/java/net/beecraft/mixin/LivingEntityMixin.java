package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.tag.ModItemTags;
import net.beecraft.util.ItemUtils;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    public LivingEntityMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Shadow
    public abstract ItemStack getItemInHand(InteractionHand hand);

    @Shadow
    public abstract void setItemInHand(InteractionHand hand, ItemStack stack);

    @WrapOperation(method = "drop", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"))
    private boolean drop(Level instance, Entity entity, Operation<Boolean> original, @Local(ordinal = 0, argsOnly = true) ItemStack droppedItem) {
        ItemEntity itemEntity = (ItemEntity) entity;
        if (droppedItem.is(ModItemTags.UNDROPPABLE)) {
            ItemStack cur = getItemInHand(InteractionHand.MAIN_HAND);
            if ((Object) this instanceof Player player)
                if (cur.getCount() != 0) {
                    if (cur.equals(itemEntity.getItem()) && cur.getCount() < cur.getMaxStackSize() && itemEntity.getItem().getCount() == 1) {
                        cur.setCount(cur.getCount() + 1);
                        setItemInHand(InteractionHand.MAIN_HAND, cur);
                    } else if (!player.getInventory().add(itemEntity.getItem()))
                        return original.call(instance, entity);
                } else if (!player.getInventory().add(itemEntity.getItem())) {
                    if (player.containerMenu != null)
                        player.containerMenu.setCarried(itemEntity.getItem());
                    else return original.call(instance, entity);
                }
            return false;
        }
        return original.call(instance, entity);
    }

    @WrapMethod(method = "createItemStackToDrop")
    private ItemEntity attributeDrop(ItemStack droppedItem, boolean dropAround, boolean includeThrowerName, Operation<ItemEntity> original) {
        return original.call(droppedItem, dropAround, true);
    }

    @Inject(method = "onEquipItem", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/item/ItemStack;isSameItemSameComponents(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z"))
    private void updateInventoryModifiers(EquipmentSlot slot, ItemStack oldItem, ItemStack newItem, CallbackInfo ci) {
        ItemUtils.handleItemAttributes(((LivingEntity) (Object) this), oldItem, newItem);
    }
}
