package net.beecraft.client.mixingainsboro;

import net.beecraft.weather.Weather;
import org.jspecify.annotations.Nullable;

public interface ModClientLevelData {
    @Nullable Weather beecraft$currentWeather();

    void beecraft$currentWeather(@Nullable Weather weather);
}
