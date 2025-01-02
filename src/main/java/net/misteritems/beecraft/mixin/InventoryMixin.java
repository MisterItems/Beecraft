package net.misteritems.beecraft.mixin;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.mixingainsboro.ModInventory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Inventory.class)
public abstract class InventoryMixin implements ModInventory {
    @Shadow
    @Final
    public Player player;
    @Unique
    public final NonNullList<ItemStack> paraphernalia = NonNullList.withSize(ParaphernaliaSlot.values().length, ItemStack.EMPTY);

    @Unique
    public int paraphernaliaStart;

    @ModifyExpressionValue(method = "<init>", at = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableList;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;", ordinal = 0, remap = false))
    private ImmutableList<NonNullList<ItemStack>> addParaphernalia(ImmutableList<NonNullList<ItemStack>> original) {
        paraphernaliaStart = 0;
        for (NonNullList<ItemStack> list : original) paraphernaliaStart += list.size();
        return ImmutableList.<NonNullList<ItemStack>>builderWithExpectedSize(original.size() + 1).addAll(original).add(paraphernalia).build();
    }

    @Inject(method = "save", at = @At("TAIL"))
    private void saveParaphernalia(ListTag listTag, CallbackInfoReturnable<ListTag> cir) {
        for (byte ixx = 0; ixx < paraphernalia.size(); ixx++) {
            if (!paraphernalia.get(ixx).isEmpty()) {
                CompoundTag compoundTag = new CompoundTag();
                compoundTag.putByte("Slot", (byte) (160 + ixx));
                listTag.add(paraphernalia.get(ixx).save(player.registryAccess(), compoundTag));
            }
        }
    }

    @Inject(method = "load", at = @At(value = "HEAD"))
    private void clearParaphernaliaOnLoad(ListTag listTag, CallbackInfo ci) {
        paraphernalia.clear();
    }

    @Inject(method = "load", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/NonNullList;size()I", ordinal = 0))
    private void loadParaphernalia(ListTag listTag, CallbackInfo ci, @Local(ordinal = 1) int j, @Local(ordinal = 0) ItemStack itemStack) {
        if (j >= 160 && j < paraphernalia.size() + 160) paraphernalia.set(j - 160, itemStack);
    }

    @ModifyReturnValue(method = "getContainerSize", at = @At("RETURN"))
    private int addParaphernaliaSize(int original) {
        return original + paraphernalia.size();
    }

    @Inject(method = "isEmpty", at = @At("TAIL"), cancellable = true)
    private void isParaphernaliaEmpty(CallbackInfoReturnable<Boolean> cir) {
        for (ItemStack itemStackxx : paraphernalia)
            if (!itemStackxx.isEmpty()) {
                cir.setReturnValue(false);
                return;
            }
    }

    @Override
    public NonNullList<ItemStack> beecraft$getParaphernalia() {
        return paraphernalia;
    }

    @Override
    public int beecraft$getParaphernaliaStart() {
        return paraphernaliaStart;
    }
}
