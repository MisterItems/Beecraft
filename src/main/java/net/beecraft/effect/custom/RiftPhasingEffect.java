package net.beecraft.effect.custom;

import net.beecraft.attribute.ModAttributes;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;

public class RiftPhasingEffect extends MobEffect {
    public final int durationRequiredForLevelUp;

    public RiftPhasingEffect(MobEffectCategory mobEffectCategory, int color, int durationRequiredForLevelUp) {
        super(mobEffectCategory, color);
        this.durationRequiredForLevelUp = durationRequiredForLevelUp;
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        AttributeMap attributes = entity.getAttributes();
        AttributeInstance tierInstance = attributes.getInstance(ModAttributes.CELESTIAL_TIER);
        if (tierInstance != null) {
            int tier = (int) tierInstance.getValue();
            Holder<MobEffect> holder = BuiltInRegistries.MOB_EFFECT.wrapAsHolder(this);
            MobEffectInstance instance = entity.getEffect(holder);
            int duration = instance.getDuration();
            int maxAmplifier = switch (tier) {
                case 1 -> 10;
                case 2 -> 25;
                case 3 -> 35;
                case 4 -> 50;
                default -> 0;
            };
            if (amplifier < maxAmplifier && duration >= durationRequiredForLevelUp)
                entity.addEffect(new MobEffectInstance(holder, (duration - durationRequiredForLevelUp + 10), amplifier + 1, instance.isAmbient(), instance.isVisible(), instance.showIcon()));
            else if (duration <= 1 && amplifier > 0) {
                entity.removeEffect(holder);
                entity.addEffect(new MobEffectInstance(holder, 20, amplifier - 1, instance.isAmbient(), instance.isVisible(), instance.showIcon()), null);
            }
        }
        return super.applyEffectTick(level, entity, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}