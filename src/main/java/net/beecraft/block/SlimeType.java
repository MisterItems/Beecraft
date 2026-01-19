package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum SlimeType implements StringRepresentable {
    SLIME("slime"),
    COAGULATED("coagulated");

    public final String name;

    SlimeType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
