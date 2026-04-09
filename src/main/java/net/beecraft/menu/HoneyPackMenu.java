package net.beecraft.menu;

import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class HoneyPackMenu extends AbstractContainerMenu {
    private final SimpleContainer container;
    public final Player player;

    public boolean mayPlace(ItemStack itemStack, int i) {
        if (!((ModPlayer) player).beecraft$getSlots()[i])
            return false;
        return switch (i) {
            case 0, 1, 2 ->
                    itemStack.is(ModItems.ROYAL_JELLY) || itemStack.is(ModItems.MAJESTIC_JELLY) || itemStack.is(ModItems.SACRILEGIOUS_JELLY) || itemStack.is(ModItems.BLASPHEMOUS_JELLY) || itemStack.is(ModItems.EVOLVED_JELLY) || itemStack.is(ModItems.MUTATED_JELLY) || itemStack.is(ModItems.TRANSMOGRIFIED_JELLY) || itemStack.is(ModItems.PHANTASMAGORIC_JELLY);
            case 3, 4, 5 ->
                    itemStack.is(ModItems.MAJESTIC_JELLY) || itemStack.is(ModItems.SACRILEGIOUS_JELLY) || itemStack.is(ModItems.BLASPHEMOUS_JELLY) || itemStack.is(ModItems.MUTATED_JELLY) || itemStack.is(ModItems.TRANSMOGRIFIED_JELLY) || itemStack.is(ModItems.PHANTASMAGORIC_JELLY);
            case 6, 7, 8 -> itemStack.is(ModItems.SACRILEGIOUS_JELLY) || itemStack.is(ModItems.BLASPHEMOUS_JELLY) || itemStack.is(ModItems.TRANSMOGRIFIED_JELLY) || itemStack.is(ModItems.PHANTASMAGORIC_JELLY);
            case 9, 10, 11 -> itemStack.is(ModItems.BLASPHEMOUS_JELLY) || itemStack.is(ModItems.PHANTASMAGORIC_JELLY);
            default -> itemStack.is(ModItems.EVENTS_JELLY);
        };
    }

    public HoneyPackMenu(int i, Inventory inventory) {
        this(i, inventory, new SimpleContainer(13));
    }

    public HoneyPackMenu(int i, Inventory inventory, SimpleContainer container) {
        super(ModMenuType.HONEY_PACK, i);
        this.player = inventory.player;
        checkContainerSize(container, 13);
        this.container = container;
        container.startOpen(inventory.player);
        this.addGridSlots(container, 18, 37);
        this.addStandardInventorySlots(inventory, 54, 103);
    }

    protected void addGridSlots(Container container, int i, int j) {
        for (int xDirection = 0; xDirection < 4; xDirection++) {
            for (int yDirection = 0; yDirection < 3; yDirection++) {
                int beeSlot = xDirection + yDirection * 4;
                this.addSlot(new HoneyPackMenuSlot(this, container, beeSlot, i + xDirection * 54, j + yDirection * 18, beeSlot));
            }
        }
        this.addSlot(new HoneyPackMenuSlot(this, container, 12, 234, 73, 12));
    }

    @Override
    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(i);
        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            if (i < 13) {
                if (!this.moveItemStackTo(itemStack2, 13, 45, true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemStack2, 0, 13, false)) {
                return ItemStack.EMPTY;
            }

            if (itemStack2.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (itemStack2.getCount() == itemStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemStack2);
        }

        return itemStack;
    }

    @Override
    public boolean clickMenuButton(Player player, int i) {
        container.setItem(i, ItemStack.EMPTY);
        ((ModPlayer) player).beecraft$setBees(container);
        ((ModPlayer) player).beecraft$respawnBees();
        return super.clickMenuButton(player, i);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }
}
