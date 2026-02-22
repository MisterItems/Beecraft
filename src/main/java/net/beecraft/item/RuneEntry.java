package net.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record RuneEntry(RuneType type, int tier) implements TooltipProvider {
    public static final Codec<RuneEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    RuneType.CODEC.fieldOf("type").forGetter(RuneEntry::type),
                    Codec.INT.fieldOf("tier").forGetter(RuneEntry::tier)
            )
            .apply(instance, RuneEntry::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, RuneEntry> STREAM_CODEC = StreamCodec.composite(
            RuneType.STREAM_CODEC,
            RuneEntry::type,
            ByteBufCodecs.INT,
            RuneEntry::tier,
            RuneEntry::new
    );

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag flag, DataComponentGetter componentGetter) {
        switch (type) {
            case TRIGGERING -> {
                tooltip.accept(Component.literal("§7Grants a +" + (5 * tier) + "% to break pollen broken"));
                tooltip.accept(Component.literal("§7by tools twice"));
            }
            case GATHERER -> tooltip.accept(Component.literal("§7Grants +" + (10 * tier) + "% fruit chance"));
            case TOKENIZING -> tooltip.accept(Component.literal("§7Grants a +" + (2 * tier) + "% to trigger tokens twice"));
            case PHOTOSYNTHESIS -> tooltip.accept(Component.literal("§7Grants +" + (2 * tier) + "% instant conversion"));
            case WELL_ROUNDED -> tooltip.accept(Component.literal("§7Grants +" + (10 * tier) + "% overall pollen"));
            case STANK -> tooltip.accept(Component.literal("§7Grants +" + (20 * tier) + "% honey from slime"));
            case FRUITSPLOSION -> {
                tooltip.accept(Component.literal("§7Every time you get a fruit from your tools"));
                tooltip.accept(Component.literal("§7it break pollen beneath it. Higher rune tiers"));
                tooltip.accept(Component.literal("§7breaks more pollen beneath."));
            }
            case TOOLIGHT -> {
                tooltip.accept(Component.literal("§7Grants +" + (10 * tier) + "% instant conversion"));
                tooltip.accept(Component.literal("§7for tools"));
            }
            case TOOLON -> tooltip.accept(Component.literal("§7Grants +" + (25 * tier) + "% pollen from tools"));
            case MITOSIS -> tooltip.accept(Component.literal("§7Grants x" + (1 + 0.02F * tier) + " honey from slime"));
            case FRUITOS -> tooltip.accept(Component.literal("§7Grants +" + (15 * tier) + "% fruit chance for tokens"));
            case LOW_HANGING -> {
                tooltip.accept(Component.literal("§7Fruits are more common the less flower count"));
                tooltip.accept(Component.literal("§7is. The formula for extra fruit chance is: "));
                tooltip.accept(Component.literal("§7+(" + (25 * tier) + " - (FlowerCount * " + (5 * tier) + "))%"));
            }
            case COAGEXCHANGE -> {
                tooltip.accept(Component.literal("§7Grants x" + (1 + 0.1 * tier) + " slime wads, but"));
                tooltip.accept(Component.literal("§7also grants -" + (10 * tier) + "% fruit chance"));
            }
            case SLIMEIFICATION -> {
                tooltip.accept(Component.literal("§7Grants a +" + (20 * tier) + "% for any token to act like"));
                tooltip.accept(Component.literal("§7a slimedrop"));
            }
            case WELL_TAKEN -> {
                tooltip.accept(Component.literal("§7Grants +" + (15 * tier) + "% more pollen from"));
                tooltip.accept(Component.literal("§7tokens"));
            }
            case HEAVENLY -> {
                tooltip.accept(Component.literal("§7Grants x" + (1 + 0.05 * tier) + " more pollen from"));
                tooltip.accept(Component.literal("§7pollen thats instantly converted"));
            }
            case BLOWTHROUGH -> {
                tooltip.accept(Component.literal("§7Grants a +" + (50 * tier) + "% to break pollen beneath"));
                tooltip.accept(Component.literal("§7a slime drop after breaking a slime layer."));
                tooltip.accept(Component.literal("§7Having over 100% gurantees one layer broken and"));
                tooltip.accept(Component.literal("§7gives a chance of breaking an additional one."));
            }
        }

        tooltip.accept(Component.literal("§7"));
        tooltip.accept(Component.literal("§7Can be applied to a collector at a rune table"));

        if (tier <= 4) {
            tooltip.accept(Component.literal("§7"));
            tooltip.accept(Component.literal("§7Can be upgraded at the blender to a"));
            tooltip.accept(Component.literal("§7higher tier"));
        }

//        tooltip.accept(Component.translatable("runetype.beecraft." + type.getSerializedName() + ".name").append(Component.literal(": " + tier)));
    }
}
