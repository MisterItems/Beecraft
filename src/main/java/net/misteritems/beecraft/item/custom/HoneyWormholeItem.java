package net.misteritems.beecraft.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.menu.WormholeMenu;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class HoneyWormholeItem extends DescriptionItem {
    public HoneyWormholeItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @NotNull
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        if (!level.isClientSide) {
            ItemStack item = player.getItemInHand(interactionHand);
            SimpleContainer container = item.get(ModComponents.CONTAINER);
            player.openMenu(new SimpleMenuProvider((i, inventory, p) -> new WormholeMenu(MenuType.GENERIC_9x6, i, inventory, new SimpleContainer(container.items.toArray(new ItemStack[0])), 6, item), Component.literal("Honey Wormhole")));
        }
        return super.use(level, player, interactionHand);
    }
}