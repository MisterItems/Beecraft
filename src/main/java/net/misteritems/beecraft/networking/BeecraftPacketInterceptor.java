package net.misteritems.beecraft.networking;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelPromise;
import net.minecraft.network.protocol.BundlePacket;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;

public final class BeecraftPacketInterceptor extends ChannelDuplexHandler {
    public final ServerPlayer player;

    public BeecraftPacketInterceptor(ServerPlayer player) {
        this.player = player;
    }

    @Override
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        if (!(msg instanceof Packet<?> packet)) return;
        ArrayList<Packet<?>> packets = new ArrayList<>();
        handleMsg(packet, ctx, promise, packets);
        writePackets(packets, ctx, msg, promise);
    }

    private void writePackets(Collection<Packet<?>> packets, ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        boolean first = true;
        for (Packet<?> p : packets)
            if (first) {
                super.write(ctx, msg, promise);
                first = false;
            } else super.write(ctx, p, new DefaultChannelPromise(ctx.channel()));
    }

    public static Field PACKETS = BundlePacket.class.getDeclaredFields()[0];

    static {
        PACKETS.setAccessible(true);
    }

    private void handleMsg(Packet<?> packet, ChannelHandlerContext ctx, ChannelPromise promise, ArrayList<Packet<?>> packets) throws IllegalAccessException {
        if (packet instanceof ClientboundBundlePacket bundlePacket) {
            ArrayList<Packet<?>> subPackets = new ArrayList<>();
            for (Packet<? super ClientGamePacketListener> subPacket : bundlePacket.subPackets())
                handleMsg(subPacket, ctx, promise, subPackets);
            PACKETS.set(bundlePacket, subPackets);
            packets.add(packet);
        } else if (packet instanceof ClientboundAddEntityPacket addEntityPacket) {
            int entityID = addEntityPacket.getId();
            Entity entity = player.serverLevel().entityManager.getEntityGetter().get(entityID);
            if (entity instanceof ItemEntity itemEntity) {
                Entity target = player.serverLevel().entityManager.getEntityGetter().get(itemEntity.target);
                if (target == null || target.equals(player)) packets.add(packet);
            } else packets.add(packet);
        } else packets.add(packet);
    }
}
