package net.beecraft.util;

import net.minecraft.util.RandomSource;

public class MathUtils {
    public static int collapseChance(float chance, RandomSource random) {
        return chance <= 0 ? 0 : random.nextFloat() < chance % 1 ? (int) chance + 1 : (int) chance;
    }
}
