package net.beecraft.util;

public class DestroyProgress {
    public int ticks;
    public final long removeTime;
    public final float progressPerTick;

    public DestroyProgress(int ticks, long removeTime, float progressPerTick) {
        this.ticks = ticks;
        this.removeTime = removeTime;
        this.progressPerTick = progressPerTick;
    }
}
