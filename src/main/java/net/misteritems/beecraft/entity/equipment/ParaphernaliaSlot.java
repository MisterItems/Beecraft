package net.misteritems.beecraft.entity.equipment;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

public enum ParaphernaliaSlot implements StringRepresentable {
    BELT("belt"),
    GLOVES("gloves");

    public static final IntFunction<ParaphernaliaSlot> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final StringRepresentable.EnumCodec<ParaphernaliaSlot> CODEC = StringRepresentable.fromEnum(ParaphernaliaSlot::values);
    public static final StreamCodec<ByteBuf, ParaphernaliaSlot> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Enum::ordinal);
    private final String name;

    ParaphernaliaSlot(String name) {
        this.name = name;
    }

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }
}
