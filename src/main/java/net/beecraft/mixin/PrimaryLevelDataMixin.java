package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.ability.BeecraftAbility;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.util.ModCodecs;
import net.beecraft.util.MoleType;
import net.beecraft.weather.Weather;
import net.beecraft.weather.WeatherInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.PrimaryLevelData;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.*;

@Mixin(PrimaryLevelData.class)
public abstract class PrimaryLevelDataMixin implements ModLevelData {
    @Unique
    private static final Codec<Map.Entry<BlockPos, MoleType>> MOLEHILL_CODEC = ModCodecs.entryCodec(BlockPos.CODEC, MoleType.CODEC);
    @Unique
    private static final Codec<Map.Entry<ResourceKey<Level>, List<BeecraftAbility>>> ABILITIES_CODEC = ModCodecs.entryCodec(ResourceKey.codec(Registries.DIMENSION), BeecraftAbility.CODEC.codec().listOf());
    @Unique
    private static final Codec<Map.Entry<Weather, Integer>> WEATHER_INT_ENTRY_CODEC = ModCodecs.entryCodec(Weather.CODEC, Codec.INT);
    @Unique
    private final Map<BlockPos, MoleType> molehillPositions = new Object2ObjectOpenHashMap<>();
    @Unique
    private final Map<ResourceKey<Level>, List<BeecraftAbility>> tickingAbilities = new HashMap<>();
    @Unique
    private final Map<Weather, Integer> sinceLastWeather = new EnumMap<>(Weather.class);
    @Unique
    private final Deque<WeatherInstance> nextWeathers = new ArrayDeque<>();

    @Unique
    private long nextWeather = Long.MIN_VALUE;
    @Unique
    private long nextWeatherEnd = Long.MIN_VALUE;
    @Unique
    private @Nullable WeatherInstance currentWeather = null;

    @Inject(method = "setTagData", at = @At("TAIL"))
    private void setMcgTagData(RegistryAccess registryAccess, CompoundTag tag, @Nullable CompoundTag localPlayerTag, CallbackInfo ci) {
        tag.store("beecraft$molehill_positions", MOLEHILL_CODEC.listOf(), List.copyOf(molehillPositions.entrySet()));
        tag.store("beecraft$ticking_abilities", ABILITIES_CODEC.listOf(), List.copyOf(tickingAbilities.entrySet()));
        tag.store("beecraft$since_last_weather", WEATHER_INT_ENTRY_CODEC.listOf(), List.copyOf(sinceLastWeather.entrySet()));
        tag.store("beecraft$next_weathers", WeatherInstance.CODEC.listOf(), List.copyOf(nextWeathers));

        tag.putLong("beecraft$next_weather", nextWeather);
        tag.putLong("beecraft$next_weather_end", nextWeatherEnd);
        tag.storeNullable("beecraft$current_weather", WeatherInstance.CODEC, currentWeather);
    }

    @ModifyReturnValue(method = "parse", at = @At("RETURN"))
    private static <T> PrimaryLevelData parseMcg(PrimaryLevelData original, @Local(ordinal = 0, argsOnly = true) Dynamic<T> dynamic) {
        DataResult<List<Map.Entry<BlockPos, MoleType>>> positionsResult = dynamic.get("beecraft$molehill_positions").read(MOLEHILL_CODEC.listOf());
        ModLevelData modOriginal = (ModLevelData) original;
        if (positionsResult.isSuccess()) {
            Map<BlockPos, MoleType> molehillPositions = modOriginal.beecraft$molehillPositions();
            molehillPositions.clear();
            for (Map.Entry<BlockPos, MoleType> entry : positionsResult.getOrThrow())
                molehillPositions.put(entry.getKey(), entry.getValue());
        }
        DataResult<List<Map.Entry<ResourceKey<Level>, List<BeecraftAbility>>>> abilitiesResult = dynamic.get("beecraft$ticking_abilities").read(ABILITIES_CODEC.listOf());
        if (abilitiesResult.isSuccess()) {
            Map<ResourceKey<Level>, List<BeecraftAbility>> tickingAbilities = modOriginal.beecraft$tickingAbilities();
            tickingAbilities.clear();
            for (Map.Entry<ResourceKey<Level>, List<BeecraftAbility>> entry : abilitiesResult.getOrThrow())
                tickingAbilities.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        DataResult<List<Map.Entry<Weather, Integer>>> sinceLastWeatherResult = dynamic.get("beecraft$since_last_weather").read(WEATHER_INT_ENTRY_CODEC.listOf());
        if (sinceLastWeatherResult.isSuccess()) {
            Map<Weather, Integer> sinceLastWeather = modOriginal.beecraft$sinceLastWeather();
            sinceLastWeather.clear();
            for (Map.Entry<Weather, Integer> entry : sinceLastWeatherResult.getOrThrow())
                sinceLastWeather.put(entry.getKey(), entry.getValue());
        }
        DataResult<List<WeatherInstance>> nextWeathersResult = dynamic.get("beecraft$next_weathers").read(WeatherInstance.CODEC.listOf());
        if (nextWeathersResult.isSuccess()) {
            Deque<WeatherInstance> nextWeathers = modOriginal.beecraft$nextWeathers();
            nextWeathers.clear();
            nextWeathers.addAll(nextWeathersResult.getOrThrow());
        }

        modOriginal.beecraft$nextWeather(dynamic.get("beecraft$next_weather").asLong(Long.MIN_VALUE));
        modOriginal.beecraft$nextWeatherEnd(dynamic.get("beecraft$next_weather_end").asLong(Long.MIN_VALUE));
        DataResult<WeatherInstance> weatherResult = dynamic.get("beecraft$current_weather").read(WeatherInstance.CODEC);
        if (weatherResult.isSuccess()) modOriginal.beecraft$currentWeather(weatherResult.getOrThrow());

        return original;
    }

    @Override
    public Map<BlockPos, MoleType> beecraft$molehillPositions() {
        return molehillPositions;
    }

    @Override
    public Map<ResourceKey<Level>, List<BeecraftAbility>> beecraft$tickingAbilities() {
        return tickingAbilities;
    }

    @Override
    public Map<Weather, Integer> beecraft$sinceLastWeather() {
        return sinceLastWeather;
    }

    @Override
    public Deque<WeatherInstance> beecraft$nextWeathers() {
        return nextWeathers;
    }

    @Override
    public long beecraft$nextWeather() {
        return nextWeather;
    }

    @Override
    public void beecraft$nextWeather(long nextWeather) {
        this.nextWeather = nextWeather;
    }

    @Override
    public long beecraft$nextWeatherEnd() {
        return nextWeatherEnd;
    }

    @Override
    public void beecraft$nextWeatherEnd(long nextWeatherEnd) {
        this.nextWeatherEnd = nextWeatherEnd;
    }

    @Override
    public @Nullable WeatherInstance beecraft$currentWeather() {
        return currentWeather;
    }

    @Override
    public void beecraft$currentWeather(@Nullable WeatherInstance weather) {
        currentWeather = weather;
    }
}
