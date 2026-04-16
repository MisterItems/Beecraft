package net.beecraft.item.custom;

import net.beecraft.menu.PlatinumWormholeMenu;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;

import java.util.List;

public class PlatinumWormholeItem extends DescriptionItem {
    public PlatinumWormholeItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        if (!level.isClientSide()) {
            ItemStack item = player.getItemInHand(interactionHand);
            ItemContainerContents contents = item.get(DataComponents.CONTAINER);
            SimpleContainer container = new SimpleContainer(78);
            contents.copyInto(container.items);
            player.openMenu(new SimpleMenuProvider((i, inventory, p) -> new PlatinumWormholeMenu(i, inventory, container, 6, item), Component.literal("Platinum Wormhole")));
        }
        return super.use(level, player, interactionHand);
    }
}