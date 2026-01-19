package net.beecraft.networking;

import net.beecraft.Beecraft;
import net.beecraft.networking.payload.SetParaphernaliaPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class ModPackets {
    public static final CustomPacketPayload.Type<SetParaphernaliaPayload> SET_PARAPHERNALIA = new CustomPacketPayload.Type<>(Beecraft.id("set_paraphernalia"));

    public static void init() {
        PayloadTypeRegistry.playS2C().register(SET_PARAPHERNALIA, CustomPacketPayload.codec(SetParaphernaliaPayload::write, SetParaphernaliaPayload::new));
    }
}
