package net.misteritems.beecraft.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.Paraphernalia;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.menu.ParaphernaliaMenuSlot;
import net.misteritems.beecraft.mixingainsboro.ModInventory;
import net.misteritems.beecraft.mixingainsboro.ModInventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin extends AbstractCraftingMenu implements ModInventoryMenu {
    public InventoryMenuMixin(MenuType<?> menuType, int i, int j, int k) {
        super(menuType, i, j, k);
    }

    @Unique
    private static final ResourceLocation EMPTY_PARAPHERNALIA_SLOT_BELT = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "container/slot/belt");
    @Unique
    private static final ResourceLocation EMPTY_PARAPHERNALIA_SLOT_GLOVES = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "container/slot/gloves");
    @Unique
    private static final ResourceLocation PARAPHERNALIA_SLOT = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "container/slot/paraphernalia");

    @Unique
    private int paraphernaliaStart;

//    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 40, ordinal = 0))
//    private int dog(int constant, @Local(ordinal = 0, argsOnly = true) Inventory grog) {
//        return ((ModInventory) grog).beecraft$getParaphernaliaStart();
//    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void init_paraphernalia(Inventory playerInventory, boolean active, Player owner, CallbackInfo ci) {
        int start = ((ModInventory) playerInventory).beecraft$getParaphernaliaStart();
        paraphernaliaStart = addSlot(new ParaphernaliaMenuSlot(playerInventory, owner, ParaphernaliaSlot.BELT, start, 77, 44, EMPTY_PARAPHERNALIA_SLOT_BELT, PARAPHERNALIA_SLOT)).index;
        addSlot(new ParaphernaliaMenuSlot(playerInventory, owner, ParaphernaliaSlot.GLOVES, start + 1, 77, 26, EMPTY_PARAPHERNALIA_SLOT_GLOVES, PARAPHERNALIA_SLOT));
    }

    @Inject(method = "quickMoveStack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getEquipmentSlotForItem(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/entity/EquipmentSlot;", ordinal = 0), cancellable = true)
    private void quickMoveParaphernalia(Player player, int index, CallbackInfoReturnable<ItemStack> cir, @Local(ordinal = 0) ItemStack itemStack, @Local(ordinal = 1) ItemStack itemStack2) {
        Paraphernalia paraphernalia = itemStack.get(ModComponents.PARAPHERNALIA);
        if (paraphernalia != null) {
            int paraphernaliaSlot = paraphernaliaStart + paraphernalia.slot().ordinal();
            if (!slots.get(paraphernaliaSlot).hasItem() && !moveItemStackTo(itemStack2, paraphernaliaSlot, paraphernaliaSlot + 1, false))
                cir.setReturnValue(ItemStack.EMPTY);
        }
    }

    @Override
    public int beecraft$getParaphernaliaStart() {
        return paraphernaliaStart;
    }
}
