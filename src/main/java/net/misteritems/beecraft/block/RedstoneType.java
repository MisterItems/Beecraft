package net.misteritems.beecraft.block;

import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum RedstoneType implements StringRepresentable {
    REDSTONE("redstone"),
    ELECTRIC("electric"),
    CRYSTAL_REDSTONE("crystallized_redstone"),
    CRYSTALLIZED_ELECTRIC("crystallized_electric");

    public final String name;

    RedstoneType(String name) {
        this.name = name;
    }

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }
}
