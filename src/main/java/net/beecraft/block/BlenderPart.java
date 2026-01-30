package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum BlenderPart implements StringRepresentable {
    BOTTOM("bottom"),
    SIDE("side");

    public final String name;

    BlenderPart(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
