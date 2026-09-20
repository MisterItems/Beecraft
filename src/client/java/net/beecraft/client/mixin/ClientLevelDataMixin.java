package net.beecraft.client.mixin;

import net.beecraft.client.mixingainsboro.ModClientLevelData;
import net.beecraft.weather.Weather;
import net.minecraft.client.multiplayer.ClientLevel;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ClientLevel.ClientLevelData.class)
public abstract class ClientLevelDataMixin implements ModClientLevelData {
    @Unique
    private @Nullable Weather currentWeather = null;

    @Override
    public @Nullable Weather beecraft$currentWeather() {
        return currentWeather;
    }

    @Override
    public void beecraft$currentWeather(@Nullable Weather weather) {
        currentWeather = weather;
    }
}
