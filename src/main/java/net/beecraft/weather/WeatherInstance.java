package net.beecraft.weather;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public record WeatherInstance(Weather weather, List<WeatherAttributeModifier> modifiers, List<Component> description) {
    public static final Codec<WeatherInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Weather.CODEC.fieldOf("weather").forGetter(WeatherInstance::weather),
            WeatherAttributeModifier.CODEC.listOf().fieldOf("modifiers").forGetter(WeatherInstance::modifiers),
            ComponentSerialization.CODEC.listOf().fieldOf("description").forGetter(WeatherInstance::description)
    ).apply(instance, WeatherInstance::new));

    public void begin(ServerLevel level) {
        weather.begin.accept(level);
        for (ServerPlayer player : level.players())
            applyModifiers(player);
    }

    public void applyModifiers(Player player) {
        AttributeMap attributes = player.getAttributes();
        for (WeatherAttributeModifier entry : modifiers) {
            AttributeInstance instance = attributes.getInstance(entry.attribute());
            if (instance != null) for (AttributeModifier modifier : entry.modifiers())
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
        for (WeatherAttributeModifier entry : modifiers) {
            AttributeInstance instance = attributes.getInstance(entry.attribute());
            if (instance != null) for (AttributeModifier modifier : entry.modifiers())
                instance.removeModifier(modifier.id());
        }
    }
}
