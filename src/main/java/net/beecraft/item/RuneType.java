package net.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.beecraft.enchantment.ModEnchantments;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.HashMap;
import java.util.Map;

public enum RuneType implements StringRepresentable {
    TRIGGERING("triggering", ModEnchantments.TRIGGERING),
    GATHERER("gatherer", ModEnchantments.GATHERER),
    TOKENIZING("tokenizing", ModEnchantments.TOKENIZING),
    PHOTOSYNTHESIS("photosynthesis", ModEnchantments.PHOTOSYNTHESIS),
    WELL_ROUNDED("well_rounded", ModEnchantments.WELL_ROUNDED),
    STANK("stank", ModEnchantments.STANK),
    FRUITSPLOSION("fruitsplosion", ModEnchantments.FRUITSPLOSION),
    TOOLIGHT("toolight", ModEnchantments.TOOLIGHT),
    TOOLON("toolon", ModEnchantments.TOOLON),
    MITOSIS("mitosis", ModEnchantments.MITOSIS),
    FRUITOS("fruitos", ModEnchantments.FRUITOS),
    LOW_HANGING("low_hanging", ModEnchantments.LOW_HANGING),
    COAGEXCHANGE("coagexchange", ModEnchantments.COAGEXCHANGE),
    WELL_TAKEN("well_taken", ModEnchantments.WELL_TAKEN),
    SLIMEIFICATION("slimeification", ModEnchantments.SLIMEIFICATION),
    HEAVENLY("heavenly", ModEnchantments.HEAVENLY),
    BLOWTHROUGH("blowthrough", ModEnchantments.BLOWTHROUGH);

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
    public final ResourceKey<Enchantment> enchant;

    RuneType(String name, ResourceKey<Enchantment> enchant) {
        this.name = name;
        this.enchant = enchant;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
