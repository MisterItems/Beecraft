package net.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.beecraft.attribute.ModAttributes;
import net.minecraft.core.Holder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.ai.attributes.Attribute;

import java.util.function.Function;

import static net.beecraft.item.custom.TalismanItem.PERCENTAGE_FORMAT;

public enum BonusType {
    OVERALL(ModAttributes.POLLEN, new float[]{0.1F, 0.2F, 0.3F, 0.4F, 0.5F, 0.6F}, chance -> pollenDescription(chance, "overall pollen")),
    WHITE(ModAttributes.WHITE_POLLEN, new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F, 1.5F}, chance -> pollenDescription(chance, "white pollen")),
    YELLOW(ModAttributes.YELLOW_POLLEN, new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F, 1.5F}, chance -> pollenDescription(chance, "yellow pollen")),
    GREEN(ModAttributes.GREEN_POLLEN, new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F, 1.5F}, chance -> pollenDescription(chance, "green pollen")),
    PINK(ModAttributes.PINK_POLLEN, new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F, 1.5F}, chance -> pollenDescription(chance, "pink pollen")),
    PURPLE(ModAttributes.PURPLE_POLLEN, new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F, 1.5F}, chance -> pollenDescription(chance, "purple pollen")),

    SLIME(ModAttributes.HONEY_FROM_SLIME, new float[]{0.3F, 0.6F, 0.9F, 1.2F, 1.5F, 2.0F}, chance -> pollenDescription(chance, "slime")),
    INSTANT_CONVERT(ModAttributes.INSTANT_CONVERT_CHANCE, new float[]{0.03F, 0.06F, 0.09F, 0.12F, 0.15F, 0.2F}, chance -> otherDescription(chance, "instant convert pollen")),
    DOUBLE_TOKEN(ModAttributes.MULTI_TOKEN_ACTIVATE, new float[]{0.01F, 0.02F, 0.03F, 0.04F, 0.05F, 0.06F}, chance -> otherDescription(chance, "double token pickups")),
    DOUBLE_POLLEN(ModAttributes.DOUBLE_POLLEN_CHANCE, new float[]{0.01F, 0.02F, 0.03F, 0.04F, 0.05F, 0.06F}, chance -> otherDescription(chance, "double pollen pickups"));

    public static Component pollenDescription(float chance, String name) {
        return Component.literal("§7Grants " + PERCENTAGE_FORMAT.format(chance * 100) + "% more " + name + ".");
    }

    public static Component otherDescription(float chance, String name) {
        return Component.literal("§7Grants a " + PERCENTAGE_FORMAT.format(chance * 100) + "% chance to " + name + ".");
    }

    public static final Codec<BonusType> CODEC = Codec.INT.flatXmap(ordinal -> DataResult.success(values()[ordinal]), type -> DataResult.success(type.ordinal()));
    public static final StreamCodec<FriendlyByteBuf, BonusType> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public BonusType decode(FriendlyByteBuf buf) {
            return values()[buf.readInt()];
        }

        @Override
        public void encode(FriendlyByteBuf buf, BonusType type) {
            buf.writeInt(type.ordinal());
        }
    };
    public final Holder<Attribute> attribute;
    public final float[] chances;
    public final Function<Float, Component> displayName;
    
    BonusType(Holder<Attribute> attribute, float[] chances, Function<Float, Component> displayName) {
        this.attribute = attribute;
        this.chances = chances;
        this.displayName = displayName;
    }
}
