package net.misteritems.beecraft.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.effect.custom.BombChainEffect;
import net.misteritems.beecraft.effect.custom.HyphaeJamMobEffect;

public class ModMobEffects {
    public static final Holder<MobEffect> INSTANT_CONVERSION = register("instant_conversion", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> LESSER_INSTANT_CONVERSION = register("lesser_instant_conversion", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> POLLEN_BOOST = register("pollen_boost", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> POLLEN_BOOST_PLUS = register("pollen_boost_plus", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> BOMB_BOOST = register("bomb_boost", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> COMPARING = register("comparing", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> OVERCLOCKED = register("overclocked", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> EXPLOSIVE = register("explosive", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> GUNPOWDERFUL = register("gunpowderful", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> CRIT_CHANCE = register("crit", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> BOMB_CHAIN = register("bomb_chain", new BombChainEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> OPTIMISATION = register("optimisation", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> OOZED = register("oozed", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(
                    Attributes.MOVEMENT_SPEED, ResourceLocation.withDefaultNamespace("effect.slowness"), -0.05F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            )
    );
    public static final Holder<MobEffect> POLLEN_HOUR = register("pollen_hour", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> BOMB_STACK = register("bomb_stack", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> HONEY_DAY = register("honey_day", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> WHITE_POWDER = register("white_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> YELLOW_POWDER = register("yellow_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> GREEN_POWDER = register("green_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> PINK_POWDER = register("pink_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> PURPLE_POWDER = register("purple_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> BLUE_POWDER = register("blue_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> RAINBOW_SMOOTHIE = register("rainbow_smoothie", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> EVIL_MIX = register("evil_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> SUPER_EVIL_MIX = register("super_evil_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> DASTARDLY_DAIQUIRI = register("dastardly_daiquiri", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> FIZZY_DRINK = register("fizzy_drink", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> UNSTABLE_SLIME = register("unstable_slime", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> REALLY_DRANK_IT = register("really_drank_it", new HyphaeJamMobEffect(MobEffectCategory.HARMFUL, 0x888888));
    public static final Holder<MobEffect> ZENITH_MIX = register("zenith_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    private static Holder<MobEffect> register(String string, MobEffect mobEffect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, string), mobEffect);
    }

    public static void init() {
    }
}
