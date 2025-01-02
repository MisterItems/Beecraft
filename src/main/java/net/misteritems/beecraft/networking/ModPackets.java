package net.misteritems.beecraft.networking;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.networking.payload.SetParaphernaliaPayload;

public class ModPackets {
    public static final CustomPacketPayload.Type<SetParaphernaliaPayload> SET_PARAPHERNALIA = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "set_paraphernalia"));

    public static void init() {
        PayloadTypeRegistry.playS2C().register(SET_PARAPHERNALIA, CustomPacketPayload.codec(SetParaphernaliaPayload::write, SetParaphernaliaPayload::new));
    }
}
