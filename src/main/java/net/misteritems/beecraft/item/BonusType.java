package net.misteritems.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

import static net.misteritems.beecraft.item.custom.TalismanItem.PERCENTAGE_FORMAT;

public enum BonusType {
    OVERALL(new float[]{0.1F, 0.2F, 0.3F, 0.4F, 0.5F}, chance -> pollenDescription(chance, "overall pollen")),
    WHITE(new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F}, chance -> pollenDescription(chance, "white pollen")),
    YELLOW(new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F}, chance -> pollenDescription(chance, "yellow pollen")),
    GREEN(new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F}, chance -> pollenDescription(chance, "green pollen")),
    PINK(new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F}, chance -> pollenDescription(chance, "pink pollen")),
    PURPLE(new float[]{0.25F, 0.5F, 0.75F, 1F, 1.25F}, chance -> pollenDescription(chance, "purple pollen")),

    SLIME(new float[]{0.3F, 0.6F, 0.9F, 1.2F, 1.5F}, chance -> pollenDescription(chance, "slime")),
    INSTANT_CONVERT(new float[]{0.03F, 0.06F, 0.09F, 0.12F, 0.15F}, chance -> otherDescription(chance, "instant convert pollen")),
    DOUBLE_TOKEN(new float[]{0.01F, 0.02F, 0.03F, 0.04F, 0.05F}, chance -> otherDescription(chance, "double token pickups")),
    DOUBLE_POLLEN(new float[]{0.01F, 0.02F, 0.03F, 0.04F, 0.05F}, chance -> otherDescription(chance, "double pollen pickups"));

    public static @NotNull Component pollenDescription(float chance, String name) {
        return Component.literal("§7Grants " + PERCENTAGE_FORMAT.format(chance * 100) + "% more " + name + ".");
    }

    public static @NotNull Component otherDescription(float chance, String name) {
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
    public final float[] chances;
    public final Function<Float, Component> displayName;


    BonusType(float[] chances, Function<Float, Component> displayName) {
        this.chances = chances;
        this.displayName = displayName;
    }
}
