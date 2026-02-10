package net.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public enum RuneType implements StringRepresentable, TooltipProvider {
    TRIGGERING("triggering"),
    GATHERER("gatherer"),
    TOKENIZING("tokenizing"),
    PHOTOSYNTHESIS("photosynthesis"),
    WELL_ROUNDED("well_rounded"),
    STANK("stank"),
    FRUITSPLOSION("fruitsplosion"),
    TOOLIGHT("toolight"),
    TOOLON("toolon"),
    MITOSIS("mitosis"),
    FRUITOS("fruitos"),
    LOW_HANGING("low_hanging"),
    COAGEXCHANGE("coagexchange"),
    WELL_TAKEN("well_taken"),
    SLIMEIFICATION("slimification"),
    HEAVENLY("heavenly"),
    BLOWTHROUGH("blowthrough");

    public static final Map<String, RuneType> BY_NAME = Util.make(new HashMap<>(values().length), hashMap -> {
        for (RuneType value : values()) hashMap.put(value.getSerializedName(), value);
    });
    public static final Codec<RuneType> CODEC = Codec.STRING.flatXmap(name -> DataResult.success(BY_NAME.get(name)), type -> DataResult.success(type.name));
    public static final StreamCodec<FriendlyByteBuf, RuneType> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public RuneType decode(FriendlyByteBuf buf) {
            return values()[buf.readInt()];
        }

        @Override
        public void encode(FriendlyByteBuf buf, RuneType type) {
            buf.writeInt(type.ordinal());
        }
    };

    public final String name;

    RuneType(String name) {
        this.name = name;
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag flag, DataComponentGetter componentGetter) {
        tooltip.accept(Component.literal("RENALDAS"));
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
