package net.beecraft.networking;

import net.beecraft.Beecraft;
import net.beecraft.networking.payload.AtmCondensePayload;
import net.beecraft.networking.payload.AtmLiquifyPayload;
import net.beecraft.networking.payload.OpenStatsViewerPayload;
import net.beecraft.networking.payload.SetParaphernaliaPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class ModPackets {
    public static final CustomPacketPayload.Type<SetParaphernaliaPayload> SET_PARAPHERNALIA = new CustomPacketPayload.Type<>(Beecraft.id("set_paraphernalia"));
    public static final CustomPacketPayload.Type<AtmCondensePayload> ATM_CONDENSE = new CustomPacketPayload.Type<>(Beecraft.id("atm_condense"));
    public static final CustomPacketPayload.Type<AtmLiquifyPayload> ATM_LIQUIFY = new CustomPacketPayload.Type<>(Beecraft.id("atm_liquify"));
    public static final CustomPacketPayload.Type<OpenStatsViewerPayload> OPEN_STATS_VIEWER = new CustomPacketPayload.Type<>(Beecraft.id("open_stats_viewer"));

    public static void init() {
        PayloadTypeRegistry.playS2C().register(SET_PARAPHERNALIA, CustomPacketPayload.codec(SetParaphernaliaPayload::write, SetParaphernaliaPayload::new));
        PayloadTypeRegistry.playS2C().register(OPEN_STATS_VIEWER, CustomPacketPayload.codec((payload, buf) -> {
        }, buf -> new OpenStatsViewerPayload()));


        PayloadTypeRegistry.playC2S().register(ATM_CONDENSE, CustomPacketPayload.codec(AtmCondensePayload::write, AtmCondensePayload::new));
        PayloadTypeRegistry.playC2S().register(ATM_LIQUIFY, CustomPacketPayload.codec(AtmLiquifyPayload::write, AtmLiquifyPayload::new));
    }
}
