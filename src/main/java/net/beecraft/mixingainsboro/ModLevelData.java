package net.beecraft.mixingainsboro;

import net.beecraft.ability.BeecraftAbility;
import net.beecraft.util.MoleType;
import net.beecraft.weather.Weather;
import net.beecraft.weather.WeatherInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.Deque;
import java.util.List;
import java.util.Map;

public interface ModLevelData {
    Map<BlockPos, MoleType> beecraft$molehillPositions();

    Map<ResourceKey<Level>, List<BeecraftAbility>> beecraft$tickingAbilities();

    Map<Weather, Integer> beecraft$sinceLastWeather();

    Deque<WeatherInstance> beecraft$nextWeathers();

    long beecraft$nextWeather();

    long beecraft$nextWeatherEnd();

    @Nullable WeatherInstance beecraft$currentWeather();

    void beecraft$nextWeather(long nextWeather);

    void beecraft$nextWeatherEnd(long nextWeatherEnd);

    void beecraft$currentWeather(@Nullable WeatherInstance weather);
}
