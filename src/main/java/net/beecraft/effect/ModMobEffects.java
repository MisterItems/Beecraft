package net.beecraft.effect;

import net.beecraft.Beecraft;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.effect.custom.BombChainEffect;
import net.beecraft.effect.custom.HyphaeJamMobEffect;
import net.beecraft.effect.custom.RiftPhasingEffect;
import net.beecraft.effect.custom.UniformMobEffect;
import net.beecraft.mixingainsboro.ModMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ModMobEffects {
    public static final Holder<MobEffect> INSTANT_CONVERSION = register("instant_conversion", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));
    public static final Holder<MobEffect> LESSER_INSTANT_CONVERSION = register("lesser_instant_conversion", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.INSTANT_CONVERT_CHANCE, Beecraft.id("effect.lesser_instant_conversion"), 0.1, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> POLLEN_BOOST = register("pollen_boost", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.pollen_boost"), 0.15, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> POLLEN_BOOST_PLUS = register("pollen_boost_plus", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.pollen_boost_plus"), 0.15, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> BOMB_BOOST = register("bomb_boost", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> COMPARING = register("comparing", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.comparing"), 0.05, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> OVERCLOCKED = register("overclocked", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.overclocked"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> EXPLOSIVE = register("explosive", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> GUNPOWDERFUL = register("gunpowderful", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> COMBUSTIBLE = register("combustible", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> SCULK = register("sculk", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> CRIT_CHANCE = register("crit", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> BOMB_CHAIN = register("bomb_chain", new BombChainEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> OPTIMISATION = register("optimisation", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.optomisation"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.optomisation_slime"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> QUANTAMETHASIZING = register("quantamethasizing", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.quantamethasizing"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.quantamethasizing_slime"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> OOZED = register("oozed", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(Attributes.MOVEMENT_SPEED, Identifier.withDefaultNamespace("effect.slowness"), -0.05, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.oozed"), 0.35, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> POLLEN_HOUR = register("pollen_hour", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.pollen_hour"), 2, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> BOMB_STACK = register("bomb_stack", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.BOMB_ABILITY_BONUS, Beecraft.id("effect.bomb_stack"), 0.0025, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> BLOSSOMING = register("blossoming", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.FRUIT_CHANCE, Beecraft.id("effect.blossoming"), 0.04, AttributeModifier.Operation.ADD_VALUE));
    public static final Holder<MobEffect> FATIGUE_EMPOWERMENT = register("fatigue_empowerment", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.fatigue_empowerment"), 0.01, AttributeModifier.Operation.ADD_VALUE));
    public static final Holder<MobEffect> COINFLIP_HEADS = register("coinflip_heads", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.coinflip_heads_pollen"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.coinflip_heads_slime"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    public static final Holder<MobEffect> COINFLIP_TAILS = register("coinflip_tails", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.coinflip_tails_pollen"), -0.1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.coinflip_tails_slime"), -0.1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> HONEY_DAY = register("honey_day", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.honey_day"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.honey_day_slime"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.FRUIT_CHANCE, Beecraft.id("effect.honey_day_fruit_chance"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.RARE_FRUIT_CHANCE, Beecraft.id("effect.honey_day_rare_fruit_chance"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> WHITE_POWDER = register("white_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.WHITE_POLLEN, Beecraft.id("effect.white_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> YELLOW_POWDER = register("yellow_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.YELLOW_POLLEN, Beecraft.id("effect.yellow_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> GREEN_POWDER = register("green_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.GREEN_POLLEN, Beecraft.id("effect.green_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> PINK_POWDER = register("pink_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.PINK_POLLEN, Beecraft.id("effect.pink_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> PURPLE_POWDER = register("purple_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.PURPLE_POLLEN, Beecraft.id("effect.purple_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> BLUE_POWDER = register("blue_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.BLUE_POLLEN, Beecraft.id("effect.blue_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> RED_POWDER = register("red_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.RED_POLLEN, Beecraft.id("effect.red_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> ORANGE_POWDER = register("orange_powder", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.ORANGE_POLLEN, Beecraft.id("effect.orange_powder"), 1.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> RAINBOW_SMOOTHIE = register("rainbow_smoothie", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.rainbow_smoothie"), 1.5, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> EVIL_MIX = register("evil_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.evil_mix"), 0.07, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.evil_mix_slime"), 0.25, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.evil_mix_multi_token"), 0.1, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> SUPER_EVIL_MIX = register("super_evil_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.evil_mix"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.evil_mix_slime"), 0.55, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.evil_mix_multi_token"), 0.2, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> DASTARDLY_DAIQUIRI = register("dastardly_daiquiri", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.FRUIT_CHANCE, Beecraft.id("effect.treacherous_tonic_fruit_chance"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.SEEDLING_CHANCE, Beecraft.id("effect.treacherous_tonic_seedling_chance"), 1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.SEEDLING_BONUS, Beecraft.id("effect.treacherous_tonic_seedling_bonus"), 6.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> FIZZY_DRINK = register("fizzy_drink", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.INSTANT_CONVERT_CHANCE, Beecraft.id("effect.fizzy_drink"), 0.25, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.fizzy_drink_slime"), 0.3, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> ASWEKK_BREW = register("aswekk_brew", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.INSTANT_CONVERT_CHANCE, Beecraft.id("effect.aswekk_brew_neginstconv"), -0.8, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.aswekk_brew_pollen"), 2.5, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> UNSTABLE_SLIME = register("unstable_slime", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.unstable_slime"), 0.35, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> REALLY_DRANK_IT = register("really_drank_it", new HyphaeJamMobEffect(MobEffectCategory.HARMFUL, 0x888888));

    public static final Holder<MobEffect> ZENITH_MIX = register("zenith_mix", (MobEffect) ((ModMobEffect) new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42))
            .beecraft$addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.zenith_mix_add"), 5.0, AttributeModifier.Operation.ADD_VALUE)
            .beecraft$addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.zenith_mix_mul"), 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> TREACHEROUS_TONIC = register("treacherous_tonic", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.FRUIT_CHANCE, Beecraft.id("effect.treacherous_tonic_fruit_chance"), 0.65, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.RARE_FRUIT_CHANCE, Beecraft.id("effect.treacherous_tonic_rare_fruit_chance"), 0.65, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.SEEDLING_CHANCE, Beecraft.id("effect.treacherous_tonic_seedling_chance"), 1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(ModAttributes.SEEDLING_BONUS, Beecraft.id("effect.treacherous_tonic_seedling_bonus"), 9.0, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> SALSA = register("salsa", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.RED_POLLEN, Beecraft.id("effect.salsa_red_pollen"), 3.5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.salsa_overall_pollen"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> UNIFORM = register("uniform", new UniformMobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42));

    public static final Holder<MobEffect> RIFT_PHASING = register("rift_phasing",
            new RiftPhasingEffect(MobEffectCategory.BENEFICIAL, 0xffcd42, 200)
                    .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.rift_phasing_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.DOUBLE_POLLEN_CHANCE, Beecraft.id("effect.rift_phasing_double_pollen_chance"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)

                    .addAttributeModifier(ModAttributes.WHITE_POLLEN, Beecraft.id("effect.rift_phasing_white_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.YELLOW_POLLEN, Beecraft.id("effect.rift_phasing_yellow_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.GREEN_POLLEN, Beecraft.id("effect.rift_phasing_green_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.PINK_POLLEN, Beecraft.id("effect.rift_phasing_pink_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.PURPLE_POLLEN, Beecraft.id("effect.rift_phasing_purple_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.BLUE_POLLEN, Beecraft.id("effect.rift_phasing_blue_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.RED_POLLEN, Beecraft.id("effect.rift_phasing_red_pollen"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)

                    .addAttributeModifier(ModAttributes.INSTANT_CONVERT_CHANCE, Beecraft.id("effect.rift_phasing_instant_convert"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.HONEY_FROM_SLIME, Beecraft.id("effect.rift_phasing_honey_from_slime"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.FRUIT_CHANCE, Beecraft.id("effect.rift_phasing_fruit_chance"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.RARE_FRUIT_CHANCE, Beecraft.id("effect.rift_phasing_rare_fruit"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.SEEDLING_CHANCE, Beecraft.id("effect.rift_phasing_seedling_chance"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.SEEDLING_BONUS, Beecraft.id("effect.rift_phasing_seedling_bonus"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.SEEDLING_DUPE, Beecraft.id("effect.rift_phasing_seedling_dupe"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)

                    .addAttributeModifier(ModAttributes.MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.rift_phasing_multi_token"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE, Beecraft.id("effect.rift_phasing_redstone_multi_token"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.MULTI_TOOL_ACTIVATE, Beecraft.id("effect.rift_phasing_multi_tool"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)

                    .addAttributeModifier(ModAttributes.REPEATER_ABILITY_BONUS, Beecraft.id("effect.rift_phasing_repeater_bonus"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, Beecraft.id("effect.rift_phasing_redstone_layer_bonus"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
                    .addAttributeModifier(ModAttributes.BOMB_ABILITY_BONUS, Beecraft.id("effect.rift_phasing_bomb_bonus"), 0.01, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
    );

    public static final Holder<MobEffect> JOLO_MIX = register("jolo_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.POLLEN, Beecraft.id("effect.jolo_mix"), -1, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> TRUE_MIX = register("true_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.YELLOW_POLLEN, Beecraft.id("effect.true_mix_yellow"), 0.06, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.PINK_POLLEN, Beecraft.id("effect.true_mix_pink"), 0.07, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> TRUE_MIX_NEO = register("true_mix_neo", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.YELLOW_POLLEN, Beecraft.id("effect.true_mix_neo_yellow"), 3, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.PINK_POLLEN, Beecraft.id("effect.true_mix_neo_pink"), 3, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.WHITE_POLLEN, Beecraft.id("effect.true_mix_neo_white"), -0.9, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
            .addAttributeModifier(Attributes.SCALE, Beecraft.id("effect.true_mix_neo_scale"), 0.5, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> WIGABOO_MIX = register("wigaboo_mix", new MobEffect(MobEffectCategory.BENEFICIAL, 0xffcd42)
            .addAttributeModifier(ModAttributes.WHITE_POLLEN, Beecraft.id("effect.wigaboo_mix_white"), 5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.YELLOW_POLLEN, Beecraft.id("effect.wigaboo_mix_yellow"), -5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.GREEN_POLLEN, Beecraft.id("effect.wigaboo_mix_green"), -5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.PINK_POLLEN, Beecraft.id("effect.wigaboo_mix_pink"), -5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.PURPLE_POLLEN, Beecraft.id("effect.wigaboo_mix_purple"), -5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.BLUE_POLLEN, Beecraft.id("effect.wigaboo_mix_blue"), -5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.RED_POLLEN, Beecraft.id("effect.wigaboo_mix_red"), -5, AttributeModifier.Operation.ADD_VALUE)
            .addAttributeModifier(ModAttributes.ORANGE_POLLEN, Beecraft.id("effect.wigaboo_mix_orange"), -5, AttributeModifier.Operation.ADD_VALUE));

    private static Holder<MobEffect> register(String string, MobEffect mobEffect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Beecraft.id(string), mobEffect);
    }

    public static void init() {
    }
}
