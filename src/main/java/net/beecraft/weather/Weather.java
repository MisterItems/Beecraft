package net.beecraft.weather;

import com.mojang.datafixers.util.Pair;
import io.netty.buffer.ByteBuf;
import net.beecraft.Beecraft;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.mixingainsboro.ModServerLevel;
import net.beecraft.util.WeightHolder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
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
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("blossoming");
                pollenSlimeModifiers(list, id, 0.1, 0.1);

                list.add(new WeatherAttributeModifier(ModAttributes.FRUIT_CHANCE, List.of(new AttributeModifier(id, 0.5, AttributeModifier.Operation.ADD_VALUE))));
                list.add(new WeatherAttributeModifier(ModAttributes.RARE_FRUIT_CHANCE, List.of(new AttributeModifier(id, 0.35, AttributeModifier.Operation.ADD_VALUE))));
            }), List.of(
                    "x1.1 pollen",
                    "x1.1 honey from slime",
                    "50% fruit chance",
                    "35% rare fruit chance"
            ))
    ),
    // mild
    POLLEN_CLOUD("pollen_cloud", 100,
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("pollen_cloud");
                list.add(new WeatherAttributeModifier(ModAttributes.POLLEN, List.of(
                        new AttributeModifier(id, 2.5, AttributeModifier.Operation.ADD_VALUE),
                        new AttributeModifier(id, 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                )));
                list.add(new WeatherAttributeModifier(ModAttributes.HONEY_FROM_SLIME, List.of(new AttributeModifier(id, 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));

                list.add(new WeatherAttributeModifier(ModAttributes.INSTANT_CONVERT_CHANCE, List.of(new AttributeModifier(id, 0.25, AttributeModifier.Operation.ADD_VALUE))));
            }), List.of(
                    "x1.1 pollen",
                    "250% pollen",
                    "x1.1 honey from slime"
            ))
    ),
    // medium
    SLIME_SMOG("slime_smog", 80,
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("slime_smog");
                list.add(new WeatherAttributeModifier(ModAttributes.POLLEN, List.of(new AttributeModifier(id, 0.05, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));
                list.add(new WeatherAttributeModifier(ModAttributes.HONEY_FROM_SLIME, List.of(
                        new AttributeModifier(id, 4.0, AttributeModifier.Operation.ADD_VALUE),
                        new AttributeModifier(id, 0.35, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                )));
            }), List.of(
                    "x1.05 pollen",
                    "x1.35 honey from slime",
                    "400% honey from slime"
            ))
    ),
    // MEGA
    TORNADO_TWISTER("tornado_twister", 20, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("tornado_twister");
                list.add(new WeatherAttributeModifier(Attributes.GRAVITY, List.of(new AttributeModifier(id, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));

                pollenSlimeModifiers(list, id, 0.5, 0.5);

                list.add(new WeatherAttributeModifier(ModAttributes.MULTI_TOKEN_ACTIVATE, List.of(new AttributeModifier(id, 0.3, AttributeModifier.Operation.ADD_VALUE))));
                list.add(new WeatherAttributeModifier(ModAttributes.MULTI_TOOL_ACTIVATE, List.of(new AttributeModifier(id, 1.0, AttributeModifier.Operation.ADD_VALUE))));
            }), List.of(
                    "x0.5 gravity",
                    "x1.5 pollen",
                    "x1.5 honey from slime",
                    "30% token retrigger chance",
                    "100% tool retrigger chance",
                    "§8§o\"Tornado twister\" - MisterItems"
            ))
    ),
    // big
    MONSOON("monsoon", 50, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("monsoon");
                pollenSlimeModifiers(list, id, 0.15, 0.15);
            }), List.of(
                    "x1.15 pollen",
                    "x1.15 honey from slime",
                    "x2.0 pollen regrowth"
            ))
    ),
    // medium
    HEATWAVE("heatwave", 80,
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("heatwave");
                pollenSlimeModifiers(list, id, 0.35, 0.05);

                list.add(new WeatherAttributeModifier(ModAttributes.BOMB_ABILITY_BONUS, List.of(new AttributeModifier(id, 0.25, AttributeModifier.Operation.ADD_VALUE))));
            }), List.of(
                    "x1.35 pollen",
                    "x1.05 honey from slime",
                    "x1.25 pollen from bomb abilities"
            ))
    ),
    // medium
    CHARGED_CURRENTS("charged_currents", 80,
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("charged_currents");
                pollenSlimeModifiers(list, id, 0.35, 0.05);

                list.add(new WeatherAttributeModifier(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, List.of(new AttributeModifier(id, 1.0, AttributeModifier.Operation.ADD_VALUE))));
                list.add(new WeatherAttributeModifier(ModAttributes.REPEATER_ABILITY_BONUS, List.of(new AttributeModifier(id, 0.5, AttributeModifier.Operation.ADD_VALUE))));
            }), List.of(
                    "x1.35 pollen",
                    "x1.05 honey from slime",
                    "x2.0 redstone layer effectiveness",
                    "x1.5 pollen from repeater abilities"
            ))
    ),
    // mild
    RAIN("rain", 100, level -> level.setWeatherParameters(0, (int) (ModServerLevel.WEATHER_DURATION_SECONDS * 20), true, false), level -> level.setWeatherParameters(Integer.MAX_VALUE, 0, false, false),
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("rain");
                pollenSlimeModifiers(list, id, 0.05, 0.05);

                // regrowth description
            }), List.of(
                    "x1.05 pollen",
                    "x1.05 honey from slime",
                    "x1.5 pollen regrowth"
            ))
    ),
    // mild
    BREEZE("breeze", 100,
            random -> Pair.of(Util.make(new ArrayList<>(), list -> {
                Identifier id = Beecraft.id("breeze");
                pollenSlimeModifiers(list, id, 0.1, 0.1);

                list.add(new WeatherAttributeModifier(ModAttributes.MULTI_TOKEN_ACTIVATE, List.of(new AttributeModifier(id, 0.1, AttributeModifier.Operation.ADD_VALUE))));
                list.add(new WeatherAttributeModifier(ModAttributes.MULTI_TOOL_ACTIVATE, List.of(new AttributeModifier(id, 0.4, AttributeModifier.Operation.ADD_VALUE))));
            }), List.of(
                    "x1.1 pollen",
                    "x1.1 honey from slime",
                    "10% token retrigger chance",
                    "40% tool retrigger chance"
            ))
    ),
    ;

    private static void pollenSlimeModifiers(ArrayList<WeatherAttributeModifier> list, Identifier id, double pollen, double slime) {
        list.add(new WeatherAttributeModifier(ModAttributes.POLLEN, List.of(new AttributeModifier(id, pollen, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));
        list.add(new WeatherAttributeModifier(ModAttributes.HONEY_FROM_SLIME, List.of(new AttributeModifier(id, slime, AttributeModifier.Operation.ADD_MULTIPLIED_BASE))));
    }

    public static final EnumCodec<Weather> CODEC = StringRepresentable.fromEnum(Weather::values);
    public static final StreamCodec<ByteBuf, Weather> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);
    public final String name;
    public final int weight;
    public final Consumer<ServerLevel> begin;
    public final Consumer<ServerLevel> end;
    public final Function<RandomSource, Pair<List<WeatherAttributeModifier>, List<String>>> modifiers;

    Weather(String name, int weight, Consumer<ServerLevel> begin, Consumer<ServerLevel> end, Function<RandomSource, Pair<List<WeatherAttributeModifier>, List<String>>> modifiers) {
        this.name = name;
        this.weight = weight;
        this.begin = begin;
        this.end = end;
        this.modifiers = modifiers;
    }

    Weather(String name, int weight, Function<RandomSource, Pair<List<WeatherAttributeModifier>, List<String>>> modifiers) {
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
        Pair<List<WeatherAttributeModifier>, List<String>> pair = modifiers.apply(random);
        return new WeatherInstance(this, pair.getFirst(), pair.getSecond().stream().map(string -> {
            MutableComponent component = Component.literal(string);
            Style style = component.getStyle();
            return (Component) component.withStyle(style.withItalic(false).withColor(ChatFormatting.GRAY));
        }).toList());
    }
}
