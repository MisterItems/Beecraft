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
                tooltip.accept(Component.literal("§7Grants a +" + (15 * tier) + "% chance for tools"));
                tooltip.accept(Component.literal("§7to break pollen twice"));
            }
            case GATHERER -> tooltip.accept(Component.literal("§7Grants +" + (10 * tier) + "% fruit chance"));
            case TOKENIZING -> tooltip.accept(Component.literal("§7Grants a +" + (4 * tier) + "% to trigger tokens twice"));
            case PHOTOSYNTHESIS -> tooltip.accept(Component.literal("§7Grants +" + (5 * tier) + "% instant conversion"));
            case WELL_ROUNDED -> tooltip.accept(Component.literal("§7Grants +" + (50 * tier) + "% overall pollen"));
            case STANK -> tooltip.accept(Component.literal("§7Grants +" + (65 * tier) + "% honey from slime"));
            case CLEMTANE -> {
                tooltip.accept(Component.literal("§7Grants +" + (115 * tier) + "% pollen from all"));
                tooltip.accept(Component.literal("§7coloured flowers."));
            }
            case FRUITSPLOSION -> {
                tooltip.accept(Component.literal("§7Every time you get a fruit from your tools"));
                tooltip.accept(Component.literal("§7it break pollen beneath it. Higher rune tiers"));
                tooltip.accept(Component.literal("§7breaks more pollen beneath."));
            }
            case TOOLIGHT -> {
                tooltip.accept(Component.literal("§7Grants +" + (20 * tier) + "% instant conversion"));
                tooltip.accept(Component.literal("§7for tools"));
            }
            case TOOLON -> tooltip.accept(Component.literal("§7Grants +" + (125 * tier) + "% pollen from tools"));
            case MITOSIS -> tooltip.accept(Component.literal("§7Grants x" + (1 + 0.02F * tier) + " honey from slime"));
            case FRUITOS -> tooltip.accept(Component.literal("§7Grants +" + (15 * tier) + "% fruit chance for tokens"));
            case LOW_HANGING -> {
                tooltip.accept(Component.literal("§7Fruits are more common the less flower count"));
                tooltip.accept(Component.literal("§7is. The formula for extra fruit chance is: "));
                tooltip.accept(Component.literal("§7+(" + (25 * tier) + "% - (FlowerCount * " + (5 * tier) + "%))"));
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
                tooltip.accept(Component.literal("§7Grants +" + (65 * tier) + "% more pollen from"));
                tooltip.accept(Component.literal("§7tokens"));
            }
            case HEAVENLY -> {
                tooltip.accept(Component.literal("§7Grants x" + (1 + 0.05 * tier) + " more pollen from"));
                tooltip.accept(Component.literal("§7pollen thats instantly converted"));
            }
            case BLOWTHROUGH -> {
                tooltip.accept(Component.literal("§7Any slime layer you break will mine " + tier + " pollen"));
                tooltip.accept(Component.literal("§7layers underneath it."));
            }
            case QUANTAMETHES -> {
                tooltip.accept(Component.literal("§7Each pollen broken using your tool has a " + 0.05 * tier + "% chance of"));
                tooltip.accept(Component.literal("§7effecting you with quantamethasizing, which grants x1.5"));
                tooltip.accept(Component.literal("§7pollen for 5 seconds."));
            }
            case RAREX -> tooltip.accept(Component.literal("§7Grants +" + (5 * tier) + "% more rare fruit chance"));
            case LIMITATIONS -> {
                tooltip.accept(Component.literal("§7Sets your token-retrigger chance to 50%, but"));
                tooltip.accept(Component.literal("§7grants x" + (1 + 0.04 * tier) + " more overall pollen and slime."));
            }
            case HYDRO -> {
                tooltip.accept(Component.literal("§7Breaking pollen using your tool has a " + (20 * tier) + "%"));
                tooltip.accept(Component.literal("§7chance of growing the pollen instead of breaking it."));
            }
            case MISSING -> {
                tooltip.accept(Component.literal("§7When picking up a token, theres a " + (7 * tier) + "%"));
                tooltip.accept(Component.literal("§7chance to summon a random token above it."));
            }
            case FALSE -> {
                tooltip.accept(Component.literal("§7Lets you believe..."));
                tooltip.accept(Component.literal("§7When breaking pollen using your tool, has a"));
                tooltip.accept(Component.literal("§7variety of effect that can happen to you."));
            }
        }

        tooltip.accept(Component.literal("§7"));
        tooltip.accept(Component.literal("§7Can be applied to a collector at a rune table"));

        if (tier <= 4) {
            tooltip.accept(Component.literal("§7"));
            tooltip.accept(Component.literal("§7Can be upgraded at the blender to a"));
            tooltip.accept(Component.literal("§7higher tier"));
        }

        tooltip.accept(Component.literal("§7"));
        tooltip.accept(Component.literal("§7(Just a note, currently, the rune stat upgrades"));
        tooltip.accept(Component.literal("§7do not appear in the /stats menu)"));
//        tooltip.accept(Component.translatable("runetype.beecraft." + type.getSerializedName() + ".name").append(Component.literal(": " + tier)));
    }
}
