package net.beecraft.effect.custom;

import net.beecraft.Beecraft;
import net.beecraft.attribute.ModAttributes;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.Set;

public class UniformMobEffect extends MobEffect {
    public static final Identifier MODIFIER_ID = Beecraft.id("uniform");
    public static final Set<Holder<Attribute>> REDUCED = Set.of(
            ModAttributes.POLLEN,
            ModAttributes.DOUBLE_POLLEN_CHANCE,
            ModAttributes.HONEY_FROM_SLIME,
            ModAttributes.INSTANT_CONVERT_CHANCE,
            ModAttributes.WHITE_POLLEN,
            ModAttributes.YELLOW_POLLEN,
            ModAttributes.GREEN_POLLEN,
            ModAttributes.PINK_POLLEN,
            ModAttributes.PURPLE_POLLEN,
            ModAttributes.BLUE_POLLEN,
            ModAttributes.RED_POLLEN,
            ModAttributes.ORANGE_POLLEN
    );
    public static final Set<Holder<Attribute>> INCREASED = Set.of(
            ModAttributes.FRUIT_CHANCE,
            ModAttributes.RARE_FRUIT_CHANCE,
            ModAttributes.SEEDLING_CHANCE,
            ModAttributes.SEEDLING_BONUS,
            ModAttributes.SEEDLING_DUPE,
            ModAttributes.MULTI_TOKEN_ACTIVATE,
            ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE,
            ModAttributes.MULTI_TOOL_ACTIVATE,
            ModAttributes.REPEATER_ABILITY_BONUS,
            ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS,
            ModAttributes.BOMB_ABILITY_BONUS
    );

    public UniformMobEffect(MobEffectCategory mobEffectCategory, int i) {
        super(mobEffectCategory, i);
    }

    @Override
    public void addAttributeModifiers(AttributeMap attributeMap, int amplifier) {
        for (Holder<Attribute> attribute : REDUCED) {
            AttributeInstance attributeInstance = attributeMap.getInstance(attribute);
            if (attributeInstance != null) {
                attributeInstance.removeModifier(MODIFIER_ID);
                AttributeModifier modifier = new AttributeModifier(MODIFIER_ID, amplifier * -0.05, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                attributeInstance.addPermanentModifier(modifier);
            }
        }
        for (Holder<Attribute> attribute : INCREASED) {
            AttributeInstance attributeInstance = attributeMap.getInstance(attribute);
            if (attributeInstance != null) {
                attributeInstance.removeModifier(MODIFIER_ID);
                AttributeModifier modifier = new AttributeModifier(MODIFIER_ID, amplifier * 0.05, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                attributeInstance.addPermanentModifier(modifier);
            }
        }
    }

    @Override
    public void removeAttributeModifiers(AttributeMap attributeMap) {
        for (Holder<Attribute> attribute : REDUCED) {
            AttributeInstance attributeInstance = attributeMap.getInstance(attribute);
            if (attributeInstance != null) attributeInstance.removeModifier(MODIFIER_ID);
        }
        for (Holder<Attribute> attribute : INCREASED) {
            AttributeInstance attributeInstance = attributeMap.getInstance(attribute);
            if (attributeInstance != null) attributeInstance.removeModifier(MODIFIER_ID);
        }
    }
}