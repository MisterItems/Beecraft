package net.misteritems.beecraft.util;

import net.minecraft.core.BlockPos;

import java.util.ArrayList;

public class PatternUtils {
    /**
     * SHOULD ONLY BE USED FOR PRECOMPUTING POLLEN DESTRUCTION PATTERNS
     * <p>
     * up -> z
     * <p>
     * right -> x
     * <p>
     * number -> pollen layers
     * <p>
     * space -> empty
     * <p>
     * | -> separator
     */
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

    /**
     * Rotates the point 90 degrees around the specified axis
     *
     * @param times  number of 90-degree rotations (can be negative)
     * @param center point to rotate around
     */
    public BlockPos rotate90(BlockPos pos, int times, BlockPos center) {
        times = ((times % 4) + 4) % 4;
        if (times == 0) return pos;
        BlockPos.MutableBlockPos cursor = pos.mutable();
        cursor.move(-center.getX(), 0, -center.getZ());
        for (int i = 0; i < times; i++) {
            int temp = cursor.getX();
            cursor.setX(cursor.getZ());
            cursor.setZ(-temp);
        }
        cursor.move(center.getX(), 0, center.getZ());
        return cursor.immutable();
    }
}
