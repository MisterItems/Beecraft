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
//            int i,
//            Inventory inventory,
//            Container container
//    ) {
//        super(ModMenuType.TRADE, i);
//        checkContainerSize(container, 48);
//        checkContainerDataCount(containerData, 1);
//        this.container = container;
//        this.data = containerData;
//        this.level = inventory.player.level();
//
//        for (int l = 0; l < 6; l++)
//            for (int m = 0; m < 4; m++)
//                addSlot(new Slot(container, m + l * 4, 8 + m * 18, 18 + l * 18));
//        for (int l = 0; l < 6; l++)
//            for (int m = 0; m < 4; m++)
//                addSlot(new SoulConverterResultSlot(inventory.player, container, m + (l + 6) * 4, 8 + (m + 5) * 18, 18 + l * 18));
//
//        for (int l = 0; l < 3; l++)
//            for (int m = 0; m < 9; m++)
//                addSlot(new Slot(inventory, m + l * 9 + 9, 8 + m * 18, 140 + l * 18));
//        for (int l = 0; l < 9; l++)
//            addSlot(new Slot(inventory, l, 8 + l * 18, 198));
//
//        addDataSlots(containerData);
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
