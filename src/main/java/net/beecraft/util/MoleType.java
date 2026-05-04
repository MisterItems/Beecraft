package net.beecraft.util;

import io.netty.buffer.ByteBuf;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

public enum MoleType implements StringRepresentable {
    GRASSLANDS("grasslands", Identifier.withDefaultNamespace("block/dirt")),
    BAMBOO("bamboo", Identifier.withDefaultNamespace("block/moss_block")),
    MUSHROOM("mushroom", Identifier.withDefaultNamespace("block/mycelium_top")),
    VOLCANIC("volcanic", Identifier.withDefaultNamespace("block/gray_concrete_powder")),
    HYPHAE("hyphae", Identifier.withDefaultNamespace("block/soul_soil")),
    ICY("icy", Identifier.withDefaultNamespace("block/powder_snow")),
    SPIKY("spiky", Identifier.withDefaultNamespace("block/cactus_top")),
    YIN("yin", Identifier.withDefaultNamespace("block/black_concrete_powder")),
    YANG("yang", Identifier.withDefaultNamespace("block/white_concrete_powder")),
    GOLD("gold", Identifier.withDefaultNamespace("block/raw_gold_block")),
    ;

    public static final EnumCodec<MoleType> CODEC = StringRepresentable.fromEnum(MoleType::values);
    public static final StreamCodec<ByteBuf, MoleType> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);

    private final String name;
    public final Identifier molehillTexture;

    MoleType(String name, Identifier molehillTexture) {
        this.name = name;
        this.molehillTexture = molehillTexture;
    }

    public ItemStack createMoleItem() {
        ItemStack itemStack = new ItemStack(ModItems.MOLE);
        itemStack.set(ModComponents.MOLE_TYPE, this);
        return itemStack;
    }

    public ItemStack createResidueItem() {
        ItemStack itemStack = new ItemStack(ModItems.MOLE_RESIDUE);
        itemStack.set(ModComponents.MOLE_TYPE, this);
        return itemStack;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public MutableComponent createNameComponent() {
        return Component.translatable("beecraft.mole." + getSerializedName());
    }
}
