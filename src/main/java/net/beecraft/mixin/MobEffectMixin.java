package net.beecraft.mixin;

import net.beecraft.mixingainsboro.ModMobEffect;
import net.beecraft.util.EffectAttributeTemplate;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

@Mixin(MobEffect.class)
public abstract class MobEffectMixin implements ModMobEffect {
    @Unique
    private final List<EffectAttributeTemplate> attributeModifiers = new ArrayList<>();

    @Override
    public ModMobEffect beecraft$addAttributeModifier(Holder<Attribute> holder, Identifier identifier, double amount, AttributeModifier.Operation operation) {
        attributeModifiers.add(new EffectAttributeTemplate(holder, identifier, amount, operation));
        return this;
    }

    @Inject(method = "createModifiers", at = @At("TAIL"))
    public void createModifiers(int amplifier, BiConsumer<Holder<Attribute>, AttributeModifier> output, CallbackInfo ci) {
        for (EffectAttributeTemplate entry : attributeModifiers) output.accept(entry.attribute(), entry.create(amplifier));
    }

    @Inject(method = "removeAttributeModifiers", at = @At("TAIL"))
    public void removeAttributeModifiers(AttributeMap attributeMap, CallbackInfo ci) {
        for (EffectAttributeTemplate entry : attributeModifiers) {
            AttributeInstance attributeInstance = attributeMap.getInstance(entry.attribute());
            if (attributeInstance != null) attributeInstance.removeModifier(entry.id());
        }
    }

    @Inject(method = "addAttributeModifiers", at = @At("TAIL"))
    public void addAttributeModifiers(AttributeMap attributeMap, int amplifier, CallbackInfo ci) {
        for (EffectAttributeTemplate entry : attributeModifiers) {
            AttributeInstance attributeInstance = attributeMap.getInstance(entry.attribute());
            if (attributeInstance != null) {
                attributeInstance.removeModifier(entry.id());
                attributeInstance.addPermanentModifier(entry.create(amplifier));
            }
        }
    }
}
