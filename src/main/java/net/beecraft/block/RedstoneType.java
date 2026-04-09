package net.beecraft.block;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum RedstoneType implements StringRepresentable {
    REDSTONE("redstone"),
    ELECTRIC("electric"),
    PLASMA("plasma");

    public static final EnumCodec<RedstoneType> CODEC = StringRepresentable.fromEnum(RedstoneType::values);
    public static final StreamCodec<ByteBuf, RedstoneType> STREAM_CODEC = ByteBufCodecs.idMapper(ordinal -> values()[ordinal], Enum::ordinal);
    public final String name;

    RedstoneType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
