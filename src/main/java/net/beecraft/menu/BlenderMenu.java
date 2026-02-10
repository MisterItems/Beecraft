package net.beecraft.menu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BlenderMenu extends AbstractContainerMenu {
    public final Player player;
    public final Level level;
    protected final CraftingContainer craftSlots;
    protected final ResultContainer resultSlots = new ResultContainer();
    private final ContainerLevelAccess access;

    public BlenderMenu(int i, Inventory inventory) {
        this(i, inventory, ContainerLevelAccess.NULL);
    }

    public BlenderMenu(int i, Inventory inventory, ContainerLevelAccess access) {
        super(ModMenuType.BLENDER, i);
        this.player = inventory.player;
        this.level = player.level();
        this.access = access;

        int width = 3;

        this.craftSlots = new TransientCraftingContainer(this, width, 2);

        this.addSlot(new ResultSlot(player, this.craftSlots, this.resultSlots, 0, 124, 31));

        for (int y = 0; y < 2; y++) {
            for (int x = 0; x < width; x++) {
                this.addSlot(new Slot(this.craftSlots, x + (width * y), 26 + (x * 18), 21 + (y * 18)));
            }
        }


        this.addStandardInventorySlots(player.getInventory(), 8, 75);
    }


    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            if (index == 0) {
                itemStack2.getItem().onCraftedBy(itemStack2, player);
                if (!this.moveItemStackTo(itemStack2, 7, 43, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(itemStack2, itemStack);
            } else if (index >= 7 && index < 43) {
                if (!this.moveItemStackTo(itemStack2, 1, 7, false)) {
                    if (index < 37) {
                        if (!this.moveItemStackTo(itemStack2, 34, 43, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else if (!this.moveItemStackTo(itemStack2, 7, 34, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            } else if (!this.moveItemStackTo(itemStack2, 7, 43, false)) {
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
            if (index == 0) {
                player.drop(itemStack2, false);
            }
        }

        return itemStack;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (player instanceof ServerPlayer) {
            addOrDropBound(craftSlots, player);
            addOrDropBound(resultSlots, player);
        }
    }

    public static void addOrDropBound(Container container, Player player) {
        if (player instanceof ServerPlayer) for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack itemStack = container.getItem(i);
            if (!player.addItem(itemStack)) {
                ItemEntity itemEntity = new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(), itemStack);
                itemEntity.setTarget(player.getUUID());
                itemEntity.setNoPickUpDelay();
                player.level().addFreshEntity(itemEntity);
            }
        }
    }
}
