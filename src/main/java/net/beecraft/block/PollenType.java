package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum PollenType implements StringRepresentable {
    WHITE("white"),
    YELLOW("yellow"),
    GREEN("green"),
    PINK("pink"),
    PURPLE("purple"),
    BLUE("blue"),
    RED("red"),
    ORANGE("orange"),
    ;

    public final String name;

    PollenType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
