package net.beecraft.block;

public enum BreakSource {
    DEFAULT,
    REPEATER,
    ION_SPARK,
    BOMB(false),
    TOOL(false),
    TOOL_CAN_BREAK_YELLOW,
    TOKEN,
    SLIME,
    ;

    public final boolean canBreakYellow;

    BreakSource(boolean canBreakYellow) {
        this.canBreakYellow = canBreakYellow;
    }

    BreakSource() {
        this(true);
    }
}