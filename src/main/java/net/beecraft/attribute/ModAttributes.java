package net.beecraft.attribute;

import net.beecraft.Beecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;

public class ModAttributes {
    public static final Holder<Attribute> POLLEN = attribute("pollen");
    public static final Holder<Attribute> DOUBLE_POLLEN_CHANCE = attribute("double_pollen_chance");
    public static final Holder<Attribute> WHITE_POLLEN = attribute("white_pollen");
    public static final Holder<Attribute> YELLOW_POLLEN = attribute("yellow_pollen");
    public static final Holder<Attribute> GREEN_POLLEN = attribute("green_pollen");
    public static final Holder<Attribute> PINK_POLLEN = attribute("pink_pollen");
    public static final Holder<Attribute> PURPLE_POLLEN = attribute("purple_pollen");
    public static final Holder<Attribute> BLUE_POLLEN = attribute("blue_pollen");
    public static final Holder<Attribute> RED_POLLEN = attribute("red_pollen");
    public static final Holder<Attribute> ORANGE_POLLEN = attribute("orange_pollen");

    public static final Holder<Attribute> INSTANT_CONVERT_CHANCE = attribute("instant_convert_chance");
    public static final Holder<Attribute> HONEY_FROM_SLIME = attribute("honey_from_slime");
    public static final Holder<Attribute> FRUIT_CHANCE = attribute("fruit_chance");
    public static final Holder<Attribute> RARE_FRUIT_CHANCE = attribute("rare_fruit_chance");
    public static final Holder<Attribute> SEEDLING_CHANCE = attribute("seedling_chance");
    public static final Holder<Attribute> SEEDLING_BONUS = attribute("seedling_bonus");
    public static final Holder<Attribute> SEEDLING_DUPE = attribute("seedling_dupe");

    public static final Holder<Attribute> MULTI_TOKEN_ACTIVATE = attribute("multi_token_activate");
    public static final Holder<Attribute> REDSTONE_MULTI_TOKEN_ACTIVATE = attribute("redstone_multi_token_activate");
    public static final Holder<Attribute> MULTI_TOOL_ACTIVATE = attribute("multi_tool_activate");

    public static final Holder<Attribute> REPEATER_ABILITY_BONUS = attribute("repeater_ability_bonus");
    public static final Holder<Attribute> REDSTONE_LAYER_EFFECTIVE_BONUS = attribute("redstone_layer_effective_bonus");
    public static final Holder<Attribute> BOMB_ABILITY_BONUS = attribute("bomb_ability_bonus", 1.0);

    public static final Holder<Attribute> CELESTIAL_TIER = attribute("celestial_tier");

    private static Holder<Attribute> attribute(String name, double defaultValue) {
        return register(name, new Attribute("attribute.beecraft.name." + name, defaultValue).setSyncable(true));
    }

    private static Holder<Attribute> attribute(String name) {
        return attribute(name, 0.0);
    }

    private static Holder<Attribute> register(String name, Attribute attribute) {
        return Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, Beecraft.id(name), attribute);
    }

    public static void init() {
    }
}
