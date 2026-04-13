package net.beecraft.networking.payload;

import net.beecraft.networking.ModPackets;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record AtmLiquifyPayload(long amount) implements CustomPacketPayload {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ModPackets.ATM_LIQUIFY;
    }

    public AtmLiquifyPayload(RegistryFriendlyByteBuf buffer) {
        this(buffer.readVarLong());
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        buffer.writeVarLong(amount);
    }
}
