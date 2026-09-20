package net.beecraft.weather;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.util.ModCodecs;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record WeatherInstance(Weather weather, Map<Holder<Attribute>, List<AttributeModifier>> modifiers) {
    public static final Codec<WeatherInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Weather.CODEC.fieldOf("weather").forGetter(WeatherInstance::weather),
            ModCodecs.ATTRIBUTE_MODIFIER_ENTRY_CODEC.listOf().fieldOf("modifiers").forGetter(weatherInstance -> List.copyOf(weatherInstance.modifiers.entrySet()))
    ).apply(instance, (weather, entries) -> new WeatherInstance(weather, entries.stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)))));

    public void begin(ServerLevel level) {
        weather.begin.accept(level);
        for (ServerPlayer player : level.players())
            applyModifiers(player);
    }

    public void applyModifiers(Player player) {
        AttributeMap attributes = player.getAttributes();
        for (Map.Entry<Holder<Attribute>, List<AttributeModifier>> entry : modifiers.entrySet()) {
            AttributeInstance instance = attributes.getInstance(entry.getKey());
            if (instance != null) for (AttributeModifier modifier : entry.getValue())
                instance.addOrUpdateTransientModifier(modifier);
        }
    }

    public void end(ServerLevel level) {
        weather.end.accept(level);
        for (ServerPlayer player : level.players())
            removeModifiers(player);
    }

    public void removeModifiers(Player player) {
        AttributeMap attributes = player.getAttributes();
        for (Map.Entry<Holder<Attribute>, List<AttributeModifier>> entry : modifiers.entrySet()) {
            AttributeInstance instance = attributes.getInstance(entry.getKey());
            if (instance != null) for (AttributeModifier modifier : entry.getValue())
                instance.removeModifier(modifier.id());
        }
    }
}
