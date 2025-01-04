package net.misteritems.beecraft.menu;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;

public class TradeData {
    public final Player player;
    public final Player tradeulous;
    public final Container self;
    public final Container other;
    private boolean selfConfirm = false;
    private boolean otherConfirm = false;
    public boolean traded = false;
    protected final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int i) {
            if (i == 0) return tradeTime;
            if (i == 1) return 60;
            if (i == 2) return selfConfirm ? 1 : 0;
            if (i == 3) return otherConfirm ? 1 : 0;
            return -999;
        }

        @Override
        public void set(int i, int j) {
            if (i == 0) tradeTime = j;
            if (i == 2) selfConfirm = j != 0;
            if (i == 3) otherConfirm = j != 0;
        }

        @Override
        public int getCount() {
            return 4;
        }
    };
    private int tradeTime = getMaxTradeTime();

    public void setTradeTime(int tradeTime) {
        dataAccess.set(0, tradeTime);
    }

    public int getTradeTime() {
        return dataAccess.get(0);
    }

    public int getMaxTradeTime() {
        return dataAccess.get(1);
    }

    public boolean getSelfConfirm() {
        return dataAccess.get(2) != 0;
    }

    public void setSelfConfirm(boolean selfConfirm) {
        dataAccess.set(2, selfConfirm ? 1 : 0);
    }

    public boolean getOtherConfirm() {
        return dataAccess.get(3) != 0;
    }

    public void setOtherConfirm(boolean otherConfirm) {
        dataAccess.set(3, otherConfirm ? 1 : 0);
    }

    public TradeData(Player player, Player tradeulous, Container self, Container other) {
        this.player = player;
        this.tradeulous = tradeulous;
        this.self = self;
        this.other = other;
    }

    public void trade() {
        if (!traded && tradeulous instanceof ServerPlayer) {
            traded = true;
            ((ModPlayer) player).beecraft$setTickingTradeData(null);
            ((ModPlayer) tradeulous).beecraft$setTickingTradeData(null);
            Component playerName = player.getDisplayName();
            Component otherName = tradeulous.getDisplayName();
            player.displayClientMessage(Component.literal("Trade completed with ").append(otherName).withStyle(ChatFormatting.GREEN), false);
            tradeulous.displayClientMessage(Component.literal("Trade completed with ").append(playerName).withStyle(ChatFormatting.GREEN), false);
            listTrade(other, player, tradeulous);
            listTrade(self, tradeulous, player);
            TradeMenu.addOrDropBound(other, player);
            TradeMenu.addOrDropBound(self, tradeulous);
            ((ServerPlayer) player).closeContainer();
            ((ServerPlayer) tradeulous).closeContainer();
        }
    }

    private void listTrade(Container self, Player tradeulous, Player player) {
        for (int i = 0; i < self.getContainerSize(); i++) {
            ItemStack itemStack = self.getItem(i);
            if (itemStack.isEmpty()) continue;
            Component stackComponent = Component.literal(itemStack.getCount() + "x ").append(itemStack.getDisplayName());
            tradeulous.displayClientMessage(Component.literal("+ ").withStyle(ChatFormatting.GRAY).append(stackComponent), false);
            player.displayClientMessage(Component.literal("- ").withStyle(ChatFormatting.RED).append(stackComponent), false);
        }
    }
}