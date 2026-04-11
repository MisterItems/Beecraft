package net.beecraft.block;

import net.minecraft.util.StringRepresentable;

public enum PollenModifier implements StringRepresentable {
    NONE("none"),
    ENCASED("encased"),
    CONCENTRATED("concentrated"),
    BLOSSOMING("blossoming"),
    ;

    public final String name;

    PollenModifier(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
