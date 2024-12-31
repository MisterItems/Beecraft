package net.misteritems.beecraft.effect.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.misteritems.beecraft.mixingainsboro.ModDamageSources;

public class HyphaeJamMobEffect extends MobEffect {
    public HyphaeJamMobEffect(MobEffectCategory mobEffectCategory, int i) {
        super(mobEffectCategory, i);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity livingEntity, int i) {
        livingEntity.hurtServer(serverLevel, ((ModDamageSources) livingEntity.damageSources()).beecraft$reallyDrankIt(), (i + 1) * 4);
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}