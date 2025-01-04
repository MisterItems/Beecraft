package net.misteritems.beecraft.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.misteritems.beecraft.menu.TradeData;
import net.misteritems.beecraft.menu.TradeMenu;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;

import java.util.Objects;
import java.util.UUID;

public class TradeCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("trade")
                        .then(
                                Commands.argument("targets", EntityArgument.player())
                                        .executes(context -> {
                                            CommandSourceStack source = context.getSource();
                                            ServerPlayer player = source.getPlayer();
                                            ServerPlayer tradeulous = EntityArgument.getPlayer(context, "targets");
                                            if (player != null && !player.equals(tradeulous)) {
                                                ModPlayer modPlayer = (ModPlayer) player;
                                                PendingTrade sentTrade = modPlayer.beecraft$getSentTrade();
                                                if (sentTrade != null) {
                                                    source.sendFailure(Component.literal("You already have a trade pending!").withStyle(ChatFormatting.RED));
                                                    return 0;
                                                }
                                                PendingTrade otherSent = ((ModPlayer) tradeulous).beecraft$getSentTrade();
                                                if (otherSent != null && otherSent.receiver.equals(player.getUUID())) {
                                                    otherSent.accept(source.getLevel());
                                                    return 1;
                                                }
                                                PendingTrade pendingTrade = new PendingTrade(player.getUUID(), tradeulous.getUUID(), (sender, receiver) -> {
                                                    ((ModPlayer) sender).beecraft$setSentTrade(null);
                                                    ((ModPlayer) receiver).beecraft$setSentTrade(null);
                                                    Container playerContainer = new SimpleContainer(22);
                                                    Container tradeulousContainer = new SimpleContainer(22);
                                                    TradeData tradeData = new TradeData(sender, receiver, playerContainer, tradeulousContainer);
                                                    sender.openMenu(new SimpleMenuProvider((i, inventory, p) -> new TradeMenu(i, p.getInventory(), tradeData, true), Component.literal("Trade with ").append(tradeulous.getDisplayName())));
                                                    receiver.openMenu(new SimpleMenuProvider((i, inventory, p) -> new TradeMenu(i, p.getInventory(), tradeData, false), Component.literal("Trade with ").append(player.getDisplayName())));
                                                    ((ModPlayer) sender).beecraft$setTickingTradeData(tradeData);
                                                });
                                                modPlayer.beecraft$setSentTrade(pendingTrade);
                                                Component displayName = player.getDisplayName();
                                                source.sendSuccess(() -> Component.literal("Sent trade request to ").append(tradeulous.getDisplayName()).withStyle(ChatFormatting.GREEN).append(Component.literal(" (expires in 30s)").withStyle(ChatFormatting.GRAY)), false);
                                                tradeulous.sendSystemMessage(displayName.copy().append(" sent you a trade request. ").append(Component.literal("[click to accept]").withStyle(
                                                        style -> style.withColor(ChatFormatting.GREEN)
                                                                .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/trade " + displayName.getString()))
                                                                .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal("accept trade")))
                                                )));
                                                return 1;
                                            }
                                            return 0;
                                        })
                        )
        );
    }

    public static class PendingTrade {
        public final UUID sender;
        public final UUID receiver;
        private final Trade trade;
        public int expireTime = 600;

        public PendingTrade(UUID sender, UUID receiver, Trade trade) {
            this.sender = sender;
            this.receiver = receiver;
            this.trade = trade;
        }

        public void accept(ServerLevel level) {
            trade.accept((ServerPlayer) level.getPlayerByUUID(sender), (ServerPlayer) level.getPlayerByUUID(receiver));
        }

        @FunctionalInterface
        public interface Trade {
            void accept(ServerPlayer sender, ServerPlayer receiver);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            PendingTrade that = (PendingTrade) o;
            return Objects.equals(sender, that.sender) && Objects.equals(receiver, that.receiver);
        }

        @Override
        public int hashCode() {
            return Objects.hash(sender, receiver);
        }
    }
}
