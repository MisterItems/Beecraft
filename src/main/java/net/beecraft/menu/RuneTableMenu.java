package net.beecraft.menu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RuneTableMenu extends AbstractContainerMenu {
    public final Player player;
    public final Level level;
    private final ContainerLevelAccess access;
    protected final CraftingContainer craftSlots;
    protected final ResultContainer resultSlots = new ResultContainer();

    public RuneTableMenu(int i, Inventory inventory) {
        this(i, inventory, ContainerLevelAccess.NULL);
    }

    public RuneTableMenu(int i, Inventory inventory, ContainerLevelAccess access) {
        super(ModMenuType.RUNETABLE, i);
        this.player = inventory.player;
        this.level = player.level();
        this.access = access;

        this.craftSlots = new TransientCraftingContainer(this, 3, 2);

        this.addSlot(new ResultSlot(player, this.craftSlots, this.resultSlots, 0, 123, 42));

        this.addSlot(new Slot(this.craftSlots, 1, 65, 64));
        this.addSlot(new Slot(this.craftSlots, 2, 65, 19));


        this.addStandardInventorySlots(player.getInventory(), 8, 89);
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
                if (!this.moveItemStackTo(itemStack2, 10, 46, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(itemStack2, itemStack);
            } else if (index >= 10 && index < 46) {
                if (!this.moveItemStackTo(itemStack2, 1, 10, false)) {
                    if (index < 37) {
                        if (!this.moveItemStackTo(itemStack2, 37, 46, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else if (!this.moveItemStackTo(itemStack2, 10, 37, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            } else if (!this.moveItemStackTo(itemStack2, 10, 46, false)) {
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
