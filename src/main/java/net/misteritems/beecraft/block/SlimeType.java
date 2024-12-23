package net.misteritems.beecraft.block;

import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum SlimeType implements StringRepresentable {
    SLIME("slime"),
    COAGULATED("coagulated");

    public final String name;

    SlimeType(String name) {
        this.name = name;
    }

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }
}
