package net.misteritems.beecraft.item;

import java.util.List;

public enum BonusTypeGroup {
    POLLEN(List.of(
            BonusType.OVERALL,
            BonusType.WHITE,
            BonusType.YELLOW,
            BonusType.GREEN,
            BonusType.PINK,
            BonusType.PURPLE
    )),
    OTHER(List.of(
            BonusType.SLIME,
            BonusType.INSTANT_CONVERT,
            BonusType.DOUBLE_TOKEN,
            BonusType.DOUBLE_POLLEN
    ));

    public final List<BonusType> types;

    BonusTypeGroup(List<BonusType> types) {
        this.types = types;
    }
}
