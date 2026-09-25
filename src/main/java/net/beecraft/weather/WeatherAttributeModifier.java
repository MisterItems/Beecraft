package net.beecraft.weather;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public record WeatherAttributeModifier(Holder<Attribute> attribute, List<AttributeModifier> modifiers) {
    public static final Codec<WeatherAttributeModifier> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Attribute.CODEC.fieldOf("attribute").forGetter(WeatherAttributeModifier::attribute),
            AttributeModifier.CODEC.listOf().fieldOf("modifiers").forGetter(WeatherAttributeModifier::modifiers)
    ).apply(instance, WeatherAttributeModifier::new));
}
