package net.beecraft.item;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum WandSkin implements StringRepresentable {
    DEFAULT("default"),

    // Colors
    GREEN("green"),
    LIME("lime"),
    BLUE("blue"),
    LIGHT_BLUE("light_blue"),
    RED("red"),
    ORANGE("orange"),
    YELLOW("yellow"),

    // Basic materials
    STONE("stone"),
    DIRT("dirt"),
    HONEY("honey"),

    // Wood types
    OAK("oak"),
    SPRUCE("spruce"),
    BIRCH("birch"),
    JUNGLE("jungle"),
    ACACIA("acacia"),
    DARK_OAK("dark_oak"),
    MANGROVE("mangrove"),
    CHERRY("cherry"),
    BAMBOO("bamboo"),

    // Special
    SHOP_GREEN("shop_green"),
    ;

    public static final EnumCodec<WandSkin> CODEC = StringRepresentable.fromEnum(WandSkin::values);
    public static final StreamCodec<ByteBuf, WandSkin> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);

    private final String name;

    WandSkin(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public String getTranslationKey() {
        return "beecraft.jellyBias." + getSerializedName();
    }

    public MutableComponent createNameComponent() {
        return Component.translatable(getTranslationKey());
    }
}
