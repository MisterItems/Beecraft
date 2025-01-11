package net.misteritems.beecraft.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.misteritems.beecraft.item.BonusType;
import net.misteritems.beecraft.item.BonusTypeGroup;
import net.misteritems.beecraft.item.EffectBonus;
import net.misteritems.beecraft.item.component.ModComponents;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class TalismanItem extends Item {
    public final List<BonusTypeGroup> availableTypes;
    public final List<List<EffectBonus>> availableEffects;
    public final int tier;
    public static final DecimalFormat PERCENTAGE_FORMAT = new DecimalFormat("0.#");

    public TalismanItem(Properties properties, List<BonusTypeGroup> availableTypes, List<List<EffectBonus>> availableEffects, int tier) {
        super(properties.component(ModComponents.BONUSES, List.of()).component(ModComponents.EFFECT_BONUSES, List.of()).stacksTo(1));
        this.availableTypes = availableTypes;
        this.availableEffects = availableEffects;
        this.tier = tier;
    }

    @Override
    public void verifyComponentsAfterLoad(ItemStack stack) {
        super.verifyComponentsAfterLoad(stack);
        if (stack.get(ModComponents.BONUSES).isEmpty() && stack.get(ModComponents.EFFECT_BONUSES).isEmpty()) {
            ArrayList<BonusType> zooge = new ArrayList<>();
            RandomSource random = RandomSource.create();
            for (BonusTypeGroup group : availableTypes) {
                BonusType available = group.types.get(random.nextInt(group.types.size()));
                zooge.add(available);
            }
            stack.set(ModComponents.BONUSES, zooge);

            ArrayList<EffectBonus> isaac = new ArrayList<>();
            for (List<EffectBonus> group : availableEffects) {
                EffectBonus available = group.get(random.nextInt(group.size()));
                isaac.add(available);
            }
            stack.set(ModComponents.EFFECT_BONUSES, isaac);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, list, tooltipFlag);
        list.add(Component.literal("§7Each talisman is created with random stat-ups."));
        list.add(Component.literal("§cOny one star talisman in your inventory will work at a time."));
        list.add(Component.literal(""));

        List<BonusType> zooge = stack.get(ModComponents.BONUSES);
        for (BonusType type : zooge)
            list.add(type.displayName.apply(type.chances[tier]));

        List<EffectBonus> azazel = stack.get(ModComponents.EFFECT_BONUSES);
        for (EffectBonus bonus : azazel)
            list.add(Component.literal("§7Infuses you with infinite ").append(bonus.effect().value().getDisplayName().copy().withStyle(ChatFormatting.GRAY)).append(CommonComponents.SPACE).append(Component.translatable("enchantment.level." + (bonus.level() + 1)).withStyle(ChatFormatting.GRAY).append(".")));
    }
}
