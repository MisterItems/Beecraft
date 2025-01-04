package net.misteritems.beecraft.menu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.tag.ModItemTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TradeMenu extends AbstractContainerMenu {
    private final boolean isSelf;
    @Nullable
    public final TradeData tradeData;
    public final ContainerData containerData;

    public TradeMenu(int i, Inventory inventory) {
        this(i, inventory, null, true);
    }

    public TradeMenu(
            int id,
            Inventory inventory,
            @Nullable TradeData tradeData,
            boolean isSelf
    ) {
        super(ModMenuType.TRADE, id);
        this.tradeData = tradeData;
        this.isSelf = isSelf;
        Container self;
        Container other;
        if (tradeData == null) {
            containerData = new SimpleContainerData(5);
            self = new SimpleContainer(22);
            other = new SimpleContainer(22);
        } else {
            containerData = new ContainerData() {
                @Override
                public int get(int index) {
                    if (index == 4) return TradeMenu.this.isSelf ? 1 : 0;
                    else return tradeData.dataAccess.get(index);
                }

                @Override
                public void set(int index, int value) {
                    tradeData.dataAccess.set(index, value);
                }

                @Override
                public int getCount() {
                    return 5;
                }
            };
            if (isSelf) {
                self = tradeData.self;
                other = tradeData.other;
            } else {
                self = tradeData.other;
                other = tradeData.self;
            }
        }
        checkContainerSize(self, 22);
        checkContainerSize(other, 22);
        checkContainerDataCount(containerData, 4);
        int glug1 = 0;
        for (int l = 0; l < 6; l++)
            for (int m = 0; m < 4; m++)
                if ((l != 5 || m != 0) && (l != 5 || m != 3))
                    addSlot(new Slot(self, glug1++, 8 + m * 18, 18 + l * 18) {
                        @Override
                        public void set(ItemStack stack) {
                            super.set(stack);
                            resetTradeTimer();
                        }

                        @Override
                        public boolean mayPlace(ItemStack stack) {
                            return !stack.is(ModItemTags.SOULBOUND);
                        }
                    });
        int glug2 = 0;
        for (int l = 0; l < 6; l++)
            for (int m = 0; m < 4; m++)
                if ((l != 5 || m != 0) && (l != 5 || m != 3))
                    addSlot(new NonInteractiveResultSlot(other, glug2++, 8 + (m + 5) * 18, 18 + l * 18));
        addStandardInventorySlots(inventory, 8, 140);
        addDataSlots(containerData);
    }

    public void resetTradeTimer() {
        if (tradeData != null) {
            tradeData.setSelfConfirm(false);
            tradeData.setOtherConfirm(false);
            tradeData.setTradeTime(tradeData.getMaxTradeTime());
        }
    }

    public int tradeTime() {
        return containerData.get(0);
    }

    public int maxTradeTime() {
        return containerData.get(1);
    }

    public boolean selfConfirm() {
        return containerData.get(2) != 0;
    }

    public boolean otherConfirm() {
        return containerData.get(3) != 0;
    }

    public boolean isSelf() {
        return containerData.get(4) != 0;
    }

    @Override
    public boolean clickMenuButton(Player player, int i) {
        if (i == 0) {
            if (tradeData != null) {
                if (isSelf) tradeData.setSelfConfirm(true);
                else tradeData.setOtherConfirm(true);
//                if (tradeData.selfConfirm && tradeData.otherConfirm && tradeData.tradeTime >= tradeData.maxTradeTime()) tradeData.trade();
            }
            return true;
        }
        return super.clickMenuButton(player, i);
    }

    @NotNull
    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = slots.get(i);
        if (slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            if (i < 22) {
                if (!moveItemStackTo(itemStack2, 44, slots.size(), true)) return ItemStack.EMPTY;
            } else if (i >= 44) {
                if (!moveItemStackTo(itemStack2, 0, 22, false)) {
                    if (i < slots.size() - 9) {
                        if (!moveItemStackTo(itemStack2, slots.size() - 9, slots.size(), false))
                            return ItemStack.EMPTY;
                    } else {
                        if (!moveItemStackTo(itemStack2, 22, slots.size() - 9, false))
                            return ItemStack.EMPTY;
                    }
                }
            }
            if (itemStack2.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
            else slot.setChanged();
            slot.onTake(player, itemStack2);
        }
        return itemStack;
    }

    @Override
    public boolean stillValid(Player p) {
        Player tradeulous = getTradeulous();
        Player player = getPlayer();
        if (tradeulous == null) return true;
        if (player.distanceToSqr(tradeulous) <= 25 && tradeulous.containerMenu instanceof TradeMenu tradeMenu) {
            Player otherTradeulous = tradeMenu.getTradeulous();
            if (otherTradeulous != null) return otherTradeulous.equals(player);
        }
        return false;
    }

    private Player getTradeulous() {
        return tradeData == null ? null : isSelf ? tradeData.tradeulous : tradeData.player;
    }

    private Player getPlayer() {
        return tradeData == null ? null : isSelf ? tradeData.player : tradeData.tradeulous;
    }

    @Override
    public void removed(Player player) {
        if (tradeData != null && !tradeData.traded && player instanceof ServerPlayer) addOrDropBound(isSelf ? tradeData.self : tradeData.other, player);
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
