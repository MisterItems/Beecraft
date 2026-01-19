package net.misteritems.beecraft.menu;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.NotImplementedException;
import org.jetbrains.annotations.NotNull;

public class MuseumTalismanMenu extends AbstractContainerMenu {
    public final ItemStack itemStack;

    public MuseumTalismanMenu(MenuType<?> menuType, int i, Inventory inventory, SimpleContainer container, int j, ItemStack itemStack) {
        super(menuType, j);
        this.itemStack = itemStack;
    }

    public MuseumTalismanMenu(int i, Inventory inventory, SimpleContainer container, int j, ItemStack itemStack) {
        this(ModMenuType.MUSEUM_TALISMAN, i, inventory, container, j, itemStack);
    }

    @NotNull
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        throw new NotImplementedException();
    }

    @Override
    public boolean stillValid(Player player) {
        throw new NotImplementedException();
    }
}