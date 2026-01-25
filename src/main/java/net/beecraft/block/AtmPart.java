package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum AtmPart implements StringRepresentable {
    BOTTOM("bottom"),
    TOP("top"),
    SIDE("side");

    public final String name;

    AtmPart(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
