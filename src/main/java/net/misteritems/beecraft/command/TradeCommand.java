package net.misteritems.beecraft.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.misteritems.beecraft.menu.TradeData;
import net.misteritems.beecraft.menu.TradeMenu;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;

public class TradeCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("trade")
                        .requires(commandSourceStack -> commandSourceStack.hasPermission(2))
                        .then(
                                Commands.argument("targets", EntityArgument.player())
                                        .executes(context -> {
                                            ServerPlayer tradeulous = EntityArgument.getPlayer(context, "targets");
                                            ServerPlayer player = context.getSource().getPlayer();
                                            if (player != null && !player.equals(tradeulous)) {
                                                Container playerContainer = new SimpleContainer(22);
                                                Container tradeulousContainer = new SimpleContainer(22);
                                                TradeData tradeData = new TradeData(player, tradeulous, playerContainer, tradeulousContainer);
                                                player.openMenu(new SimpleMenuProvider((i, inventory, p) -> new TradeMenu(i, p.getInventory(), tradeData, true), Component.literal("Trade with ").append(tradeulous.getDisplayName())));
                                                tradeulous.openMenu(new SimpleMenuProvider((i, inventory, p) -> new TradeMenu(i, p.getInventory(), tradeData, false), Component.literal("Trade with ").append(player.getDisplayName())));
                                                ((ModPlayer) player).beecraft$setTickingTradeData(tradeData);
                                            }
                                            return 1;
                                        })
                        )
        );
    }


}
