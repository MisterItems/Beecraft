package net.beecraft.weather;

import io.netty.buffer.ByteBuf;
import net.beecraft.Beecraft;
import net.beecraft.mixingainsboro.ModServerLevel;
import net.beecraft.util.WeightHolder;
import net.minecraft.core.Holder;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

public enum Weather implements StringRepresentable, WeightHolder {
    BLOSSOMING("blossoming", 100,
            random -> Map.of()
    ),
    POLLEN_CLOUD("pollen_cloud", 100,
            random -> Map.of()
    ),
    SLIME_SMOG("slime_smog", 80,
            random -> Map.of()
    ),
    TORNADO_TWISTER("tornado_twister", 20, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Util.make(new HashMap<>(), map -> {
                Identifier id = Beecraft.id("tornado_twister");
                map.put(Attributes.GRAVITY, List.of(new AttributeModifier(id, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)));
            })
    ),
    MONSOON("monsoon", 50, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Map.of()
    ),
    HEATWAVE("heatwave", 80,
            random -> Map.of()
    ),
    CHARGED_CURRENTS("charged_currents", 80,
            random -> Map.of()
    ),
    RAIN("rain", 100, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Map.of()
    ),
    BREEZE("breeze", 100,
            random -> Map.of()
    ),
    ;

    public static final EnumCodec<Weather> CODEC = StringRepresentable.fromEnum(Weather::values);
    public static final StreamCodec<ByteBuf, Weather> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);
    public final String name;
    public final int weight;
    public final Consumer<ServerLevel> begin;
    public final Consumer<ServerLevel> end;
    public final Function<RandomSource, Map<Holder<Attribute>, List<AttributeModifier>>> modifiers;

    Weather(String name, int weight, Consumer<ServerLevel> begin, Consumer<ServerLevel> end, Function<RandomSource, Map<Holder<Attribute>, List<AttributeModifier>>> modifiers) {
        this.name = name;
        this.weight = weight;
        this.begin = begin;
        this.end = end;
        this.modifiers = modifiers;
    }

    Weather(String name, int weight, Function<RandomSource, Map<Holder<Attribute>, List<AttributeModifier>>> modifiers) {
        this(name, weight, level -> {
        }, level -> {
        }, modifiers);
    }

    @Override
    public int weight() {
        return weight;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public WeatherInstance newInstance(RandomSource random) {
        return new WeatherInstance(this, modifiers.apply(random));
    }
}
