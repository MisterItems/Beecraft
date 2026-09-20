package net.beecraft.mixin;

import net.beecraft.ability.BeecraftAbility;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.util.MoleType;
import net.beecraft.weather.Weather;
import net.beecraft.weather.WeatherInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.DerivedLevelData;
import net.minecraft.world.level.storage.ServerLevelData;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Deque;
import java.util.List;
import java.util.Map;

@Mixin(DerivedLevelData.class)
public abstract class DerivedLevelDataMixin implements ModLevelData {
    @Shadow
    @Final
    private ServerLevelData wrapped;

    @Override
    public Map<BlockPos, MoleType> beecraft$molehillPositions() {
        return ((ModLevelData) wrapped).beecraft$molehillPositions();
    }

    @Override
    public Map<ResourceKey<Level>, List<BeecraftAbility>> beecraft$tickingAbilities() {
        return ((ModLevelData) wrapped).beecraft$tickingAbilities();
    }

    @Override
    public Map<Weather, Integer> beecraft$sinceLastWeather() {
        return ((ModLevelData) wrapped).beecraft$sinceLastWeather();
    }

    @Override
    public Deque<WeatherInstance> beecraft$nextWeathers() {
        return ((ModLevelData) wrapped).beecraft$nextWeathers();
    }

    @Override
    public long beecraft$nextWeather() {
        return ((ModLevelData) wrapped).beecraft$nextWeather();
    }

    @Override
    public void beecraft$nextWeather(long nextWeather) {
        ((ModLevelData) wrapped).beecraft$nextWeather(nextWeather);
    }

    @Override
    public long beecraft$nextWeatherEnd() {
        return ((ModLevelData) wrapped).beecraft$nextWeatherEnd();
    }

    @Override
    public void beecraft$nextWeatherEnd(long nextWeatherEnd) {
        ((ModLevelData) wrapped).beecraft$nextWeatherEnd(nextWeatherEnd);
    }

    @Override
    public @Nullable WeatherInstance beecraft$currentWeather() {
        return ((ModLevelData) wrapped).beecraft$currentWeather();
    }

    @Override
    public void beecraft$currentWeather(@Nullable WeatherInstance weather) {
        ((ModLevelData) wrapped).beecraft$currentWeather(weather);
    }
}
