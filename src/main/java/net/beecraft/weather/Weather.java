package net.beecraft.weather;

import io.netty.buffer.ByteBuf;
import net.beecraft.Beecraft;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.mixingainsboro.ModServerLevel;
import net.beecraft.util.WeightHolder;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public enum Weather implements StringRepresentable, WeightHolder {
    // mild
    BLOSSOMING("blossoming", 100,
            random -> List.of()
    ),
    // mild
    POLLEN_CLOUD("pollen_cloud", 100,
            random -> List.of()
    ),
    // medium
    SLIME_SMOG("slime_smog", 80,
            random -> List.of()
    ),
    // MEGA
    TORNADO_TWISTER("tornado_twister", 20, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("tornado_twister");
                list.add(new WeatherAttributeModifier(Attributes.GRAVITY, List.of(new AttributeModifier(id, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL))));
            })
    ),
    // big
    MONSOON("monsoon", 50, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> List.of()
    ),
    // medium
    HEATWAVE("heatwave", 80,
            random -> List.of()
    ),
    // medium
    CHARGED_CURRENTS("charged_currents", 80,
            random -> List.of()
    ),
    // mild
    RAIN("rain", 100, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> List.of()
    ),
    // mild
    BREEZE("breeze", 100,
            random -> List.of()
    ),
    ;

    private static void pollenSlimeModifiers(ArrayList<WeatherAttributeModifier> list, Identifier id, float base1, float base2, RandomSource random) {
        if (random.nextBoolean()) {
            float temp = base1;
            base1 = base2;
            base2 = temp;
        }

        list.add(new WeatherAttributeModifier(ModAttributes.POLLEN, List.of(new AttributeModifier(id, base1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));
        list.add(new WeatherAttributeModifier(ModAttributes.HONEY_FROM_SLIME, List.of(new AttributeModifier(id, base2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));
    }

    public static final EnumCodec<Weather> CODEC = StringRepresentable.fromEnum(Weather::values);
    public static final StreamCodec<ByteBuf, Weather> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);
    public final String name;
    public final int weight;
    public final Consumer<ServerLevel> begin;
    public final Consumer<ServerLevel> end;
    public final Function<RandomSource, List<WeatherAttributeModifier>> modifiers;

    Weather(String name, int weight, Consumer<ServerLevel> begin, Consumer<ServerLevel> end, Function<RandomSource, List<WeatherAttributeModifier>> modifiers) {
        this.name = name;
        this.weight = weight;
        this.begin = begin;
        this.end = end;
        this.modifiers = modifiers;
    }

    Weather(String name, int weight, Function<RandomSource, List<WeatherAttributeModifier>> modifiers) {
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
