package net.beecraft.menu;

import net.beecraft.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import org.jetbrains.annotations.Nullable;

public class WormholeMenu extends ChestMenu {
    @Nullable
    public final ItemStack itemStack;

    public WormholeMenu(MenuType<?> menuType, int i, Inventory inventory, SimpleContainer container, int j, @Nullable ItemStack itemStack) {
        super(menuType, i, inventory, container, j);
        this.itemStack = itemStack;
    }

    public WormholeMenu(int i, Inventory inventory, SimpleContainer container, int j, @Nullable ItemStack itemStack) {
        this(ModMenuType.WORMHOLE, i, inventory, container, j, itemStack);
    }

    @Override
    public void addChestGrid(Container container, int i, int j) {
        for (int k = 0; k < getRowCount(); k++) {
            for (int l = 0; l < 9; l++) {
                addSlot(new WormholeMenuSlot(this, container, l + k * 9, i + l * 18, j + k * 18));
            }
        }
    }

    @Override
    protected boolean moveItemStackTo(ItemStack itemStack, int i, int j, boolean bl) {
        if (mayPlace(itemStack))
            return super.moveItemStackTo(itemStack, i, j, bl);
        return false;
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (itemStack != null && slotId >= 0 && itemStack.equals(slots.get(slotId).getItem())) return;
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        saveWormhole();
    }

    public void saveWormhole() {
        if (itemStack != null) itemStack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(((SimpleContainer) getContainer()).items));
    }

    public boolean mayPlace(ItemStack itemStack) {
        return !itemStack.is(ModItems.HONEY_WORMHOLE) && !itemStack.is(ModItems.PLATINUM_WORMHOLE) && !itemStack.is(ModItems.POLLEN) && !itemStack.is(ModItems.COMPRESSED_POLLEN) && !itemStack.is(ModItems.SUPER_COMPRESSED_POLLEN) && !itemStack.is(ModItems.SUPER_DUPER_COMPRESSED_POLLEN) && !itemStack.is(ModItems.GOD_POLLEN) && !itemStack.is(ModItems.PLATINUM_GOD_POLLEN);
    }
}