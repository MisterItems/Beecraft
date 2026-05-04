package net.beecraft.item.component;

import net.beecraft.effect.ModMobEffects;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModConsumables {
    public static final Consumable WHITE_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.WHITE_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable YELLOW_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.YELLOW_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable GREEN_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.GREEN_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable PINK_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.PINK_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable PURPLE_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.PURPLE_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable BLUE_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.BLUE_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable RED_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.RED_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable ORANGE_POWDER = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.ORANGE_POWDER, 12000, 0), 1F))
            .build();
    public static final Consumable RAINBOW_SMOOTHIE = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.RAINBOW_SMOOTHIE, 18000, 0), 1F))
            .build();
    public static final Consumable EVIL_MIX = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.EVIL_MIX, 12000, 0), 1F))
            .build();
    public static final Consumable SUPER_EVIL_MIX = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.SUPER_EVIL_MIX, 18000, 0), 1F))
            .build();
    public static final Consumable DASTARDLY_DAIQUIRI = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.DASTARDLY_DAIQUIRI, 12000, 0), 1F))
            .build();
    public static final Consumable FIZZY_DRINK = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.FIZZY_DRINK, 6000, 0), 1F))
            .build();
    public static final Consumable ASWEKK_BREW = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.ASWEKK_BREW, 6000, 0), 1F))
            .build();
    public static final Consumable UNSTABLE_SLIME = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.UNSTABLE_SLIME, 12000, 0), 1F))
            .build();
    public static final Consumable MULTI_HYPHAE_JAM = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.REALLY_DRANK_IT, 600, 0), 1F))
            .build();
    public static final Consumable ZENITH_MIX = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.ZENITH_MIX, 30000, 0), 1F))
            .build();
    public static final Consumable TREACHEROUS_TONIC = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.TREACHEROUS_TONIC, 18000, 0), 1F))
            .build();
    public static final Consumable SALSA = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.SALSA, 18000, 0), 1F))
            .build();
    public static final Consumable JOLO_MIX = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.JOLO_MIX, 12000, 0), 1F))
            .build();
    public static final Consumable TRUE_MIX = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.TRUE_MIX, 12000, 0), 1F))
            .build();
    public static final Consumable TRUE_MIX_NEO = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.TRUE_MIX_NEO, 12000, 0), 1F))
            .build();
    public static final Consumable WIGABOO_MIX = defaultDrink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModMobEffects.WIGABOO_MIX, 12000, 0), 1F))
            .build();

    public static Consumable.Builder defaultFood() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.EAT).sound(SoundEvents.GENERIC_EAT).hasConsumeParticles(true);
    }

    public static Consumable.Builder defaultDrink() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.DRINK).sound(SoundEvents.GENERIC_DRINK).hasConsumeParticles(false);
    }
}
