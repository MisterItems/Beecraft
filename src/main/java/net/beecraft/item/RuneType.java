package net.beecraft.item;

import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.beecraft.enchantment.ModEnchantments;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public enum RuneType implements StringRepresentable {
    TRIGGERING("triggering", ModEnchantments.TRIGGERING,
            () -> Either.left(ModItems.POMEGRANATE_JAM)
    ),
    GATHERER("gatherer", ModEnchantments.GATHERER,
            () -> Either.left(ModItems.PAPAYA_JAM)
    ),
    TOKENIZING("tokenizing", ModEnchantments.TOKENIZING,
            () -> Either.left(ModItems.DRAGONFRUIT_JAM)
    ),
    PHOTOSYNTHESIS("photosynthesis", ModEnchantments.PHOTOSYNTHESIS,
            () -> Either.left(ModItems.STARFRUIT_JAM)
    ),
    WELL_ROUNDED("well_rounded", ModEnchantments.WELL_ROUNDED,
            () -> Either.left(ModItems.RAMBUTAN_JAM)
    ),
    STANK("stank", ModEnchantments.STANK,
            () -> Either.left(ModItems.DURIAN_JAM)
    ),
    CLEMTANE("clemtane", ModEnchantments.CLEMTANE,
            () -> Either.left(ModItems.PASSIONFRUIT_JAM)
    ),

    FRUITSPLOSION("fruitsplosion", ModEnchantments.FRUITSPLOSION,
            () -> Either.right(Pair.of(
                    ModItems.POMEGRANATE_JAM,
                    ModItems.PAPAYA_JAM
            ))),
    TOOLIGHT("toolight", ModEnchantments.TOOLIGHT,
            () -> Either.right(Pair.of(
                    ModItems.POMEGRANATE_JAM,
                    ModItems.STARFRUIT_JAM
            ))),
    TOOLON("toolon", ModEnchantments.TOOLON,
            () -> Either.right(Pair.of(
                    ModItems.POMEGRANATE_JAM,
                    ModItems.RAMBUTAN_JAM
            ))),
    MITOSIS("mitosis", ModEnchantments.MITOSIS,
            () -> Either.right(Pair.of(
                    ModItems.POMEGRANATE_JAM,
                    ModItems.DURIAN_JAM
            ))),
    FRUITOS("fruitos", ModEnchantments.FRUITOS,
            () -> Either.right(Pair.of(
                    ModItems.PAPAYA_JAM,
                    ModItems.DRAGONFRUIT_JAM
            ))),
    LOW_HANGING("low_hanging", ModEnchantments.LOW_HANGING,
            () -> Either.right(Pair.of(
                    ModItems.PAPAYA_JAM,
                    ModItems.RAMBUTAN_JAM
            ))),
    COAGEXCHANGE("coagexchange", ModEnchantments.COAGEXCHANGE,
            () -> Either.right(Pair.of(
                    ModItems.PAPAYA_JAM,
                    ModItems.DURIAN_JAM
            ))),
    WELL_TAKEN("well_taken", ModEnchantments.WELL_TAKEN,
            () -> Either.right(Pair.of(
                    ModItems.DRAGONFRUIT_JAM,
                    ModItems.RAMBUTAN_JAM
            ))),
    SLIMEIFICATION("slimeification", ModEnchantments.SLIMEIFICATION,
            () -> Either.right(Pair.of(
                    ModItems.DRAGONFRUIT_JAM,
                    ModItems.DURIAN_JAM
            ))),
    HEAVENLY("heavenly", ModEnchantments.HEAVENLY,
            () -> Either.right(Pair.of(
                    ModItems.STARFRUIT_JAM,
                    ModItems.RAMBUTAN_JAM
            ))),
    BLOWTHROUGH("blowthrough", ModEnchantments.BLOWTHROUGH,
            () -> Either.right(Pair.of(
                    ModItems.RAMBUTAN_JAM,
                    ModItems.DURIAN_JAM
            ))),

    QUANTAMETHES("quantamethes", ModEnchantments.QUANTAMETHES,
            () -> Either.right(Pair.of(
                    ModItems.POMEGRANATE_JAM,
                    ModItems.PASSIONFRUIT_JAM
            ))),
    RAREX("rarex", ModEnchantments.RAREX,
            () -> Either.right(Pair.of(
                    ModItems.PAPAYA_JAM,
                    ModItems.PASSIONFRUIT_JAM
            ))),
    LIMITATIONS("limitations", ModEnchantments.LIMITATIONS,
            () -> Either.right(Pair.of(
                    ModItems.DRAGONFRUIT_JAM,
                    ModItems.PASSIONFRUIT_JAM
            ))),
    HYDRO("hydro", ModEnchantments.HYDRO,
            () -> Either.right(Pair.of(
                    ModItems.STARFRUIT_JAM,
                    ModItems.PASSIONFRUIT_JAM
            ))),
    MISSING("missing", ModEnchantments.MISSING,
            () -> Either.right(Pair.of(
                    ModItems.RAMBUTAN_JAM,
                    ModItems.PASSIONFRUIT_JAM
            ))),
    FALSE("false", ModEnchantments.FALSE,
            () -> Either.right(Pair.of(
                    ModItems.DURIAN_JAM,
                    ModItems.PASSIONFRUIT_JAM
            )));

    public static final Map<String, RuneType> BY_NAME = Util.make(new HashMap<>(values().length), hashMap -> {
        for (RuneType value : values()) hashMap.put(value.getSerializedName(), value);
    });
    public static final Map<ResourceKey<Enchantment>, RuneType> BY_ENCHANT = Util.make(new HashMap<>(values().length), hashMap -> {
        for (RuneType value : values()) hashMap.put(value.enchant, value);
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
    public final Supplier<Either<Item, Pair<Item, Item>>> jam;

    RuneType(String name, ResourceKey<Enchantment> enchant, Supplier<Either<Item, Pair<Item, Item>>> jam) {
        this.name = name;
        this.enchant = enchant;
        this.jam = jam;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
