package net.beecraft.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HoneyAtmMenu extends AbstractContainerMenu {
    public final Player player;
    public final Level level;

    public HoneyAtmMenu(int i, Inventory inventory) {
        this(i, inventory.player);
    }

    public HoneyAtmMenu(int i, Player player) {
        super(ModMenuType.HONEY_ATM, i);
        this.player = player;
        this.level = player.level();
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        return ItemStack.EMPTY;
    }
}
