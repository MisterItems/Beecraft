package net.beecraft.item;

import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public enum JellyBias implements StringRepresentable, TooltipProvider {
    NONE("none"),
    BOMB("bomb"),
    REDSTONE("redstone"),
    SLIME("slime"),
    BOOST("boost"),
    ;

    public static final EnumCodec<JellyBias> CODEC = StringRepresentable.fromEnum(JellyBias::values);
    public static final StreamCodec<ByteBuf, JellyBias> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);

    private final String name;

    JellyBias(String name) {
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

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltipAdder, TooltipFlag flag, DataComponentGetter componentGetter) {
        if (this != NONE) tooltipAdder.accept(Component.literal("Biased towards ").append(createNameComponent()).withStyle(ChatFormatting.GOLD));
    }
}
