package net.beecraft.menu;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class WormholeMenuSlot extends Slot {
    private final WormholeMenu menu;

    public WormholeMenuSlot(WormholeMenu menu, Container container, int i, int j, int k) {
        super(container, i, j, k);
        this.menu = menu;
    }

    @Override
    public void set(ItemStack stack) {
        super.set(stack);
        menu.saveWormhole();
    }

    @Override
    public boolean mayPlace(ItemStack itemStack) {
        return this.menu.mayPlace(itemStack);
    }
}
