package net.misteritems.beecraft.util;

import net.minecraft.core.BlockPos;

import java.util.ArrayList;

public class PatternUtils {
    /// SHOULD ONLY BE USED FOR PRECOMPUTING POLLEN DESTRUCTION PATTERNS
    ///
    /// up -> z
    ///
    /// right -> x
    ///
    /// number -> pollen layers
    ///
    /// space -> empty
    ///
    /// | -> separator
    public static PollenBreakPos[] readPattern(BlockPos center, String... pattern) {
        ArrayList<PollenBreakPos> positions = new ArrayList<>();
        for (int z = pattern.length - 1; z >= 0; z--) {
            String zSlice = pattern[z];
            String[] values = zSlice.split("\\|");
            for (int x = 0; x < values.length; x++) {
                String value = values[x];
                if (value.matches("\\d")) {
                    int layers = Integer.parseInt(value);
                    PollenBreakPos pos = new PollenBreakPos(new BlockPos(x - center.getX(), 0, z - center.getZ()), layers);
                    positions.add(pos);
                }
            }
        }
        return positions.toArray(new PollenBreakPos[0]);
    }
}
