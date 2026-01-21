package net.beecraft.networking.payload;

import net.beecraft.networking.ModPackets;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record AtmCondensePayload(int amount) implements CustomPacketPayload {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ModPackets.ATM_CONDENSE;
    }

    public AtmCondensePayload(RegistryFriendlyByteBuf buffer) {
        this(buffer.readVarInt());
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        buffer.writeVarInt(amount);
    }
}
