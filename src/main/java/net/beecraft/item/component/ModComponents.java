package net.beecraft.item.component;

import net.beecraft.Beecraft;
import net.beecraft.item.*;
import net.beecraft.item.component.custom.InventoryItemAttributes;
import net.beecraft.util.MoleType;
import net.beecraft.weather.Weather;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;

import java.util.List;
import java.util.function.UnaryOperator;

public class ModComponents {
    public static final DataComponentType<Integer> BLOCKS_BROKEN = register(
            "blocks_broken", builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT)
    );

    public static final DataComponentType<Integer> SLIME_TOKENS = register(
            "slime_tokens", builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT)
    );

    public static final DataComponentType<Integer> POLLEN = register(
            "pollen", builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT)
    );

    public static final DataComponentType<List<BonusType>> BONUSES = register(
            "bonuses", builder -> builder.persistent(BonusType.CODEC.listOf()).networkSynchronized(BonusType.STREAM_CODEC.apply(ByteBufCodecs.list())).cacheEncoding()
    );

    public static final DataComponentType<List<EffectBonus>> EFFECT_BONUSES = register(
            "effect_bonuses", builder -> builder.persistent(EffectBonus.CODEC.listOf()).networkSynchronized(EffectBonus.STREAM_CODEC.apply(ByteBufCodecs.list()))
    );

    public static final DataComponentType<BlockPos> TELEPORT_POS = register(
            "teleport_pos", builder -> builder.persistent(BlockPos.CODEC).networkSynchronized(BlockPos.STREAM_CODEC)
    );

    public static final DataComponentType<Paraphernalia> PARAPHERNALIA = register(
            "paraphernalia", builder -> builder.persistent(Paraphernalia.CODEC).networkSynchronized(Paraphernalia.STREAM_CODEC)
    );

    public static final DataComponentType<InventoryItemAttributes> INVENTORY_ITEM_ATTRIBUTES = register(
            "inventory_item_attributes", builder -> builder.persistent(InventoryItemAttributes.CODEC).networkSynchronized(InventoryItemAttributes.STREAM_CODEC)
    );

    public static final DataComponentType<RuneEntry> RUNE_ENTRY = register(
            "rune_entry", builder -> builder.persistent(RuneEntry.CODEC).networkSynchronized(RuneEntry.STREAM_CODEC)
    );

    public static final DataComponentType<MoleType> MOLE_TYPE = register(
            "mole_type", builder -> builder.persistent(MoleType.CODEC).networkSynchronized(MoleType.STREAM_CODEC)
    );

    public static final DataComponentType<JellyBias> JELLY_BIAS = register(
            "jelly_bias", builder -> builder.persistent(JellyBias.CODEC).networkSynchronized(JellyBias.STREAM_CODEC)
    );

    public static final DataComponentType<WandSkin> WAND_SKIN = register(
            "wand_skin", builder -> builder.persistent(WandSkin.CODEC).networkSynchronized(WandSkin.STREAM_CODEC)
    );

    public static final DataComponentType<Weather> WEATHER = register(
            "weather", builder -> builder.persistent(Weather.CODEC).networkSynchronized(Weather.STREAM_CODEC)
    );

    private static <T> DataComponentType<T> register(String string, UnaryOperator<DataComponentType.Builder<T>> unaryOperator) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Beecraft.id(string), unaryOperator.apply(DataComponentType.builder()).build());
    }

    public static void init() {
    }
}
