package net.beecraft.item.custom;

import net.beecraft.Beecraft;
import net.beecraft.item.BonusType;
import net.beecraft.item.BonusTypeGroup;
import net.beecraft.item.EffectBonus;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.component.custom.InventoryItemAttributes;
import net.beecraft.util.InitializedItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class TalismanItem extends Item implements InitializedItem {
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
    public void initializeItemStack(ItemStack stack) {
        if (stack.get(ModComponents.BONUSES).isEmpty() && stack.get(ModComponents.EFFECT_BONUSES).isEmpty()) {
            ArrayList<BonusType> bonuses = new ArrayList<>();
            RandomSource random = RandomSource.create();
            for (BonusTypeGroup group : availableTypes) {
                BonusType available = group.types.get(random.nextInt(group.types.size()));
                bonuses.add(available);
            }
            stack.set(ModComponents.BONUSES, bonuses);

            ArrayList<EffectBonus> effectBonuses = new ArrayList<>();
            for (List<EffectBonus> group : availableEffects) {
                EffectBonus available = group.get(random.nextInt(group.size()));
                effectBonuses.add(available);
            }
            stack.set(ModComponents.EFFECT_BONUSES, effectBonuses);
        }

        List<BonusType> bonuses = stack.get(ModComponents.BONUSES);
        if (!bonuses.isEmpty()) {
            List<InventoryItemAttributes.Entry> list = new ArrayList<>();
            for (BonusType bonus : bonuses)
                list.add(ModItems.inventoryItemAttribute(bonus.attribute, bonus.chances[tier], AttributeModifier.Operation.ADD_VALUE));
            stack.set(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("star_talisman"), List.of(), list));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        tooltipAdder.accept(Component.literal("§7Each talisman is created with random stat-ups."));
        tooltipAdder.accept(Component.literal("§cOny one star talisman in your inventory will work at a time."));
        tooltipAdder.accept(Component.literal(""));

        List<BonusType> zooge = stack.get(ModComponents.BONUSES);
        for (BonusType type : zooge)
            tooltipAdder.accept(type.displayName.apply(type.chances[tier]));

        List<EffectBonus> azazel = stack.get(ModComponents.EFFECT_BONUSES);
        for (EffectBonus bonus : azazel)
            tooltipAdder.accept(Component.literal("§7Infuses you with infinite ").append(bonus.effect().value().getDisplayName().copy().withStyle(ChatFormatting.GRAY)).append(CommonComponents.SPACE).append(Component.translatable("enchantment.level." + (bonus.level() + 1)).withStyle(ChatFormatting.GRAY).append(".")));
    }
}
