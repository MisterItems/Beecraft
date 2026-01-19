package net.beecraft.item.custom;

import net.beecraft.menu.HoneyPackMenu;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.List;

public class HoneyPackItem extends DescriptionItem {
    public HoneyPackItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        if (!level.isClientSide()) {
            player.openMenu(new SimpleMenuProvider((i, inventory, p) -> new HoneyPackMenu(i, inventory, ((ModPlayer) p).beecraft$getBees()), Component.literal("Honey Pack")));
        }
        return super.use(level, player, interactionHand);
    }
}
