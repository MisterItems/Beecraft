package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum RedstoneType implements StringRepresentable {
    REDSTONE("redstone"),
    ELECTRIC("electric"),
    CRYSTAL_REDSTONE("crystallized_redstone"),
    CRYSTALLIZED_ELECTRIC("crystallized_electric");

    public final String name;

    RedstoneType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
