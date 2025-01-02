//package net.misteritems.beecraft.menu;
//
//import net.minecraft.world.Container;
//import net.minecraft.world.SimpleContainer;
//import net.minecraft.world.entity.player.Inventory;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.inventory.AbstractContainerMenu;
//import net.minecraft.world.inventory.Slot;
//import net.minecraft.world.item.ItemStack;
//import org.jetbrains.annotations.NotNull;
//
//public class TradeMenu extends AbstractContainerMenu {
//    public TradeMenu(int i, Inventory inventory) {
//        this(i, inventory, new SimpleContainer(46));
//    }
//
//    public TradeMenu(
//            int id,
//            Inventory inventory,
//            Container container
//    ) {
//        super(ModMenuType.TRADE, id);
//        checkContainerSize(container, 46);
//        int glug = 0;
//        for (int l = 0; l < 6; l++)
//            for (int m = 0; m < 4; m++)
//                if ((l != 5 || m != 0) && (l != 5 || m != 3))
//                    addSlot(new Slot(container, glug++, 8 + m * 18, 18 + l * 18));
//        for (int l = 0; l < 6; l++)
//            for (int m = 0; m < 4; m++)
//                if ((l != 5 || m != 0) && (l != 5 || m != 3))
//                    addSlot(new Slot(container, m + (l + 6) * 4, 8 + (m + 5) * 18, 18 + l * 18));
//
//        addStandardInventorySlots(inventory);
//    }
//
//    @NotNull
//    @Override
//    public ItemStack quickMoveStack(Player player, int index) {
//        return null;
//    }
//
//    @Override
//    public boolean stillValid(Player player) {
//        return false;
//    }
//}
