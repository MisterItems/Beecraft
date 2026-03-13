package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.beecraft.entity.EntityParaphernalia;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.mixingainsboro.ModInventory;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.tag.ModItemTags;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(Inventory.class)
public abstract class InventoryMixin implements ModInventory {
    @Shadow
    @Final
    public Player player;

    @Shadow
    @Final
    public static Int2ObjectMap<EquipmentSlot> EQUIPMENT_SLOT_MAPPING;
    @Shadow
    @Final
    public static int INVENTORY_SIZE;

    @Shadow
    public abstract ItemStack getItem(int slot);

    @Shadow
    public abstract void setChanged();

    @Shadow
    @Final
    private NonNullList<ItemStack> items;
    @Shadow
    private int selected;
    @Unique
    private static final Int2ObjectMap<ParaphernaliaSlot> PARAPHERNALIA_SLOT_MAPPING;
    @Unique
    private static final int PARAPHERNALIA_START;
    @Unique
    private EntityParaphernalia paraphernalia;

    static {
        int highest = INVENTORY_SIZE - 1;
        for (int i : EQUIPMENT_SLOT_MAPPING.keySet()) if (i > highest) highest = i;
        PARAPHERNALIA_START = highest + 1;
        PARAPHERNALIA_SLOT_MAPPING = new Int2ObjectArrayMap<>(
                Map.of(
                        ++highest,
                        ParaphernaliaSlot.BELT,
                        ++highest,
                        ParaphernaliaSlot.GLOVES
                )
        );
    }

//    @Inject(method = "setItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/NonNullList;set(ILjava/lang/Object;)Ljava/lang/Object;"))
//    private void updateInventoryModifiers(int slot, ItemStack stack, CallbackInfo ci) {
//        if (!player.level().isClientSide()) {
//            ItemStack last = getItem(slot);
//            ItemUtils.handleItemAttributes(player, last, stack);
//        }
//    }

    @Inject(method = "addResource(ILnet/minecraft/world/item/ItemStack;)I", at = @At(value = "TAIL"))
    private void setChangedOnSet(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        setChanged();
    }

    @Inject(method = "removeItem(II)Lnet/minecraft/world/item/ItemStack;", at = @At(value = "TAIL"))
    private void setChangedOnRemove(int slot, int amount, CallbackInfoReturnable<ItemStack> cir) {
        setChanged();
    }

    @Inject(method = "<init>", at = @At(value = "TAIL"))
    private void initParaphernalia(Player player, EntityEquipment equipment, CallbackInfo ci) {
        paraphernalia = ((ModPlayer) player).beecraft$getParaphernalia();
    }

    @Inject(method = "removeItem(II)Lnet/minecraft/world/item/ItemStack;", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/player/Inventory;EQUIPMENT_SLOT_MAPPING:Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", ordinal = 0), cancellable = true)
    private void inject_removeItem(int slot, int amount, CallbackInfoReturnable<ItemStack> cir) {
        ParaphernaliaSlot paraphernaliaSlot = PARAPHERNALIA_SLOT_MAPPING.get(slot);
        if (paraphernaliaSlot != null) {
            ItemStack itemStack = paraphernalia.get(paraphernaliaSlot);
            if (!itemStack.isEmpty()) cir.setReturnValue(itemStack.split(amount));
        }
    }

    @Inject(method = "removeItem(Lnet/minecraft/world/item/ItemStack;)V", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/player/Inventory;EQUIPMENT_SLOT_MAPPING:Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", ordinal = 0), cancellable = true)
    private void inject_removeItem(ItemStack stack, CallbackInfo ci) {
        for (ParaphernaliaSlot paraphernaliaSlot : PARAPHERNALIA_SLOT_MAPPING.values()) {
            ItemStack itemStack = paraphernalia.get(paraphernaliaSlot);
            if (itemStack == stack) {
                paraphernalia.set(paraphernaliaSlot, ItemStack.EMPTY);
                ci.cancel();
                return;
            }
        }
    }

    @Inject(method = "removeItemNoUpdate", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/player/Inventory;EQUIPMENT_SLOT_MAPPING:Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", ordinal = 0), cancellable = true)
    private void inject_removeItemNoUpdate(int slot, CallbackInfoReturnable<ItemStack> cir) {
        ParaphernaliaSlot paraphernaliaSlot = PARAPHERNALIA_SLOT_MAPPING.get(slot);
        cir.setReturnValue(paraphernaliaSlot != null ? paraphernalia.set(paraphernaliaSlot, ItemStack.EMPTY) : ItemStack.EMPTY);
    }

    @Inject(method = "setItem", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/player/Inventory;EQUIPMENT_SLOT_MAPPING:Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", ordinal = 0), cancellable = true)
    private void inject_setItem(int slot, ItemStack stack, CallbackInfo ci) {
        ParaphernaliaSlot paraphernaliaSlot = PARAPHERNALIA_SLOT_MAPPING.get(slot);
        if (paraphernaliaSlot != null) paraphernalia.set(paraphernaliaSlot, stack);
    }

    @Inject(method = "isEmpty", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/player/Inventory;EQUIPMENT_SLOT_MAPPING:Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", ordinal = 0), cancellable = true)
    private void inject_isEmpty(CallbackInfoReturnable<Boolean> cir) {
        for (ParaphernaliaSlot paraphernaliaSlot : PARAPHERNALIA_SLOT_MAPPING.values())
            if (!paraphernalia.get(paraphernaliaSlot).isEmpty()) {
                cir.setReturnValue(false);
                return;
            }
    }

    @Inject(method = "getItem", at = @At(value = "FIELD", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/world/entity/player/Inventory;EQUIPMENT_SLOT_MAPPING:Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;", ordinal = 0), cancellable = true)
    private void inject_getItem(int slot, CallbackInfoReturnable<ItemStack> cir) {
        ParaphernaliaSlot paraphernaliaSlot = PARAPHERNALIA_SLOT_MAPPING.get(slot);
        if (paraphernaliaSlot != null) cir.setReturnValue(paraphernalia.get(paraphernaliaSlot));
    }

    @Inject(method = "clearContent", at = @At(value = "TAIL"))
    private void inject_clearContent(CallbackInfo ci) {
        paraphernalia.clear();
    }

    @Inject(method = "dropAll", at = @At(value = "TAIL"))
    private void inject_dropAll(CallbackInfo ci) {
        paraphernalia.dropAll(player);
    }

    @ModifyReturnValue(method = "getContainerSize", at = @At("RETURN"))
    private int addParaphernaliaSize(int original) {
        return original + PARAPHERNALIA_SLOT_MAPPING.size();
    }

    @WrapOperation(method = "addResource(Lnet/minecraft/world/item/ItemStack;)I", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/entity/player/Inventory;getFreeSlot()I"))
    private int unclogHand(Inventory instance, Operation<Integer> original, @Local(ordinal = 0, argsOnly = true) ItemStack itemStack) {
        if (itemStack.is(ModItemTags.TELEKINETIC)) {
            for (int i = 0; i < items.size(); i++) if (i != selected && items.get(i).isEmpty()) return i;
            return -1;
        }
        return original.call(instance);
    }

//    @Inject(method = "save", at = @At("TAIL"))
//    private void saveParaphernalia(ValueOutput.TypedOutputList<ItemStackWithSlot> output, CallbackInfo ci) {
//        for (byte ixx = 0; ixx < paraphernalia.size(); ixx++) {
//            if (!paraphernalia.get(ixx).isEmpty()) {
//                CompoundTag compoundTag = new CompoundTag();
//                compoundTag.putByte("Slot", (byte) (160 + ixx));
//                output.add(new ItemStackWithSlot(ixx, paraphernalia.get(ixx)));
//            }
//        }
//    }

    //    @Inject(method = "load", at = @At(value = "HEAD"))
//    private void clearParaphernaliaOnLoad(ValueInput.TypedInputList<ItemStackWithSlot> input, CallbackInfo ci) {
//        paraphernalia.clear();
//    }
//
//    @Inject(method = "load", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/NonNullList;size()I", ordinal = 0))
//    private void loadParaphernalia(ValueInput.TypedInputList<ItemStackWithSlot> input, CallbackInfo ci, @Local(ordinal = 0) ItemStackWithSlot pair) {
//        int slot = pair.slot();
//        if (slot >= 160 && slot < paraphernalia.size() + 160) paraphernalia.set(slot - 160, pair.stack());
//    }
//
//
//    @Inject(method = "isEmpty", at = @At("TAIL"), cancellable = true)
//    private void isParaphernaliaEmpty(CallbackInfoReturnable<Boolean> cir) {
//        for (ItemStack itemStackxx : paraphernalia)
//            if (!itemStackxx.isEmpty()) {
//                cir.setReturnValue(false);
//                return;
//            }
//    }
//
//    @NotNull
//    @Override
//    public NonNullList<ItemStack> beecraft$getParaphernalia() {
//        return paraphernalia;
//    }

    @Override
    public int beecraft$getParaphernaliaStart() {
        return PARAPHERNALIA_START;
    }
}
