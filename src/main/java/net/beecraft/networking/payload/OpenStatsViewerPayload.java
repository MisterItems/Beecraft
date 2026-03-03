package net.beecraft.networking.payload;

import net.beecraft.networking.ModPackets;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class OpenStatsViewerPayload implements CustomPacketPayload {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ModPackets.OPEN_STATS_VIEWER;
    }
}
