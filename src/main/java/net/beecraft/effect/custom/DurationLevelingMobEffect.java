package net.beecraft.effect.custom;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public class DurationLevelingMobEffect extends MobEffect {
    public final int durationRequiredForLevelUp;

    public DurationLevelingMobEffect(MobEffectCategory mobEffectCategory, int color, int durationRequiredForLevelUp) {
        super(mobEffectCategory, color);
        this.durationRequiredForLevelUp = durationRequiredForLevelUp;
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        Holder<MobEffect> holder = BuiltInRegistries.MOB_EFFECT.wrapAsHolder(this);
        MobEffectInstance instance = entity.getEffect(holder);
        int duration = instance.getDuration();
        if (duration >= durationRequiredForLevelUp)
            entity.addEffect(new MobEffectInstance(holder, (duration - durationRequiredForLevelUp + 10), amplifier + 1, instance.isAmbient(), instance.isVisible(), instance.showIcon()));
        else if (duration <= 1 && amplifier > 0) {
            entity.removeEffect(holder);
            entity.addEffect(new MobEffectInstance(holder, 20, amplifier - 1, instance.isAmbient(), instance.isVisible(), instance.showIcon()), null);
        }
        return super.applyEffectTick(level, entity, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}