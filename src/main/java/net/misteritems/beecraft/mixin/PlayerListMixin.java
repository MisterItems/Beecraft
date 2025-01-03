package net.misteritems.beecraft.mixin;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import net.minecraft.network.Connection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import net.misteritems.beecraft.networking.BeecraftPacketInterceptor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Inject(method = "remove", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;removePlayerImmediately(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/entity/Entity$RemovalReason;)V", ordinal = 0))
    private void removeBees(ServerPlayer player, CallbackInfo ci) {
        ((ModPlayer) player).beecraft$removeBees();
    }

    @Inject(method = "placeNewPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;teleport(DDDFF)V", ordinal = 0))
    private void injectPacketInterceptor(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
        inject(player);
    }

    @Inject(method = "remove", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/PlayerList;save(Lnet/minecraft/server/level/ServerPlayer;)V", ordinal = 0))
    private void uninjectPacketInterceptor(ServerPlayer player, CallbackInfo ci) {
        uninject(player);
    }

    @Unique
    private static void inject(ServerPlayer player) {
        Channel channel = player.connection.connection.channel;
        ChannelPipeline pipeline = channel.pipeline();
        if (pipeline.get("packet_interceptor") != null) return;
        if (pipeline.context("packet_handler") == null) return;
        pipeline.addBefore("packet_handler", "packet_interceptor", new BeecraftPacketInterceptor(player));
    }

    @Unique
    private static void uninject(ServerPlayer player) {
        Channel channel = player.connection.connection.channel;
        ChannelPipeline pipeline = channel.pipeline();
        if (pipeline.get("packet_interceptor") == null) return;
        pipeline.remove("packet_interceptor");
    }
}
