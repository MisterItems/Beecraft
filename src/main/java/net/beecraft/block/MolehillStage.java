package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum MolehillStage implements StringRepresentable {
    FRESH("fresh"),
    DISAPPEARING("disappearing");

    private final String name;

    MolehillStage(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
