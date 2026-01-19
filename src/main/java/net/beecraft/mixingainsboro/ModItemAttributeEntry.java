package net.beecraft.mixingainsboro;

import net.beecraft.entity.equipment.ParaphernaliaSlotGroup;
import org.jetbrains.annotations.Nullable;

public interface ModItemAttributeEntry {
    void beecraft$setParaphernaliaSlot(@Nullable ParaphernaliaSlotGroup slot);

    @Nullable ParaphernaliaSlotGroup beecraft$getParaphernaliaSlot();
}
