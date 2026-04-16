package net.beecraft.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class PlatinumWormholeMenu extends WormholeMenu {
    public PlatinumWormholeMenu(MenuType<?> menuType, int i, Inventory inventory, SimpleContainer container, int j, @Nullable ItemStack itemStack) {
        super(menuType, i, inventory, container, j, itemStack);
    }

    public PlatinumWormholeMenu(int i, Inventory inventory, SimpleContainer container, int j, @Nullable ItemStack itemStack) {
        this(ModMenuType.PLATINUM_WORMHOLE, i, inventory, container, j, itemStack);
    }

    @Override
    protected void addStandardInventorySlots(Container container, int x, int y) {
        x += 36;
        this.addInventoryExtendedSlots(container, x, y);
        this.addInventoryHotbarSlots(container, x, y + 58);
    }

    @Override
    public void addChestGrid(Container container, int i, int j) {
        for (int k = 0; k < getRowCount(); k++) {
            for (int l = 0; l < 13; l++) {
                addSlot(new WormholeMenuSlot(this, container, l + k * 13, i + l * 18, j + k * 18));
            }
        }
    }
}