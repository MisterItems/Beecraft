package net.beecraft.entity.equipment;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public enum ParaphernaliaSlotGroup implements StringRepresentable {
    ANY("any", slot -> true),
    BELT("belt", ParaphernaliaSlot.BELT),
    GLOVES("gloves", ParaphernaliaSlot.GLOVES);

    public static final IntFunction<ParaphernaliaSlotGroup> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final EnumCodec<ParaphernaliaSlotGroup> CODEC = StringRepresentable.fromEnum(ParaphernaliaSlotGroup::values);
    public static final StreamCodec<ByteBuf, ParaphernaliaSlotGroup> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Enum::ordinal);
    private final String name;
    private final Predicate<ParaphernaliaSlot> predicate;
    private final List<ParaphernaliaSlot> slots;

    ParaphernaliaSlotGroup(String name, Predicate<ParaphernaliaSlot> slotPredicate) {
        this.name = name;
        predicate = slotPredicate;
        slots = Arrays.stream(ParaphernaliaSlot.values()).filter(slotPredicate).toList();
    }

    ParaphernaliaSlotGroup(String name, ParaphernaliaSlot slot) {
        this(name, other -> other == slot);
    }

    public static ParaphernaliaSlotGroup bySlot(ParaphernaliaSlot slot) {
        return switch (slot) {
            case BELT -> BELT;
            case GLOVES -> GLOVES;
        };
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public boolean test(ParaphernaliaSlot slot) {
        return this.predicate.test(slot);
    }

    public List<ParaphernaliaSlot> slots() {
        return this.slots;
    }

    public Iterator<ParaphernaliaSlot> iterator() {
        return this.slots.iterator();
    }
}
