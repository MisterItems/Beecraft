package net.beecraft.util;

import io.netty.buffer.ByteBuf;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

public enum MoleType implements StringRepresentable {
    GRASSLANDS("grasslands"),
    BAMBOO("bamboo"),
    MUSHROOM("mushroom"),
    VOLCANIC("volcanic"),
    HYPHAE("hyphae"),
    ICY("icy"),
    SPIKY("spiky"),
    YIN("yin"),
    YANG("yang"),
    ;

    public static final EnumCodec<MoleType> CODEC = StringRepresentable.fromEnum(MoleType::values);
    public static final StreamCodec<ByteBuf, MoleType> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);

    private final String name;

    MoleType(String name) {
        this.name = name;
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
