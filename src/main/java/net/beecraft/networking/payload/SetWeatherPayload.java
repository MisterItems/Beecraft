package net.beecraft.networking.payload;

import net.beecraft.networking.ModPackets;
import net.beecraft.weather.Weather;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public record SetWeatherPayload(@Nullable Weather weather) implements CustomPacketPayload {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ModPackets.SET_WEATHER;
    }

    public SetWeatherPayload(RegistryFriendlyByteBuf buffer) {
        this(ByteBufCodecs.optional(Weather.STREAM_CODEC).decode(buffer).orElse(null));
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        ByteBufCodecs.optional(Weather.STREAM_CODEC).encode(buffer, Optional.ofNullable(weather));
    }
}
