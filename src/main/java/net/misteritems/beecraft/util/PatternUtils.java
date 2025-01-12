package net.misteritems.beecraft.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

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
    public static PollenModification[] readModificationPattern(BlockPos center, String... pattern) {
        ArrayList<PollenModification> positions = new ArrayList<>();
        for (int z = pattern.length - 1; z >= 0; z--) {
            String zSlice = pattern[z];
            String[] values = zSlice.split("\\|");
            for (int x = 0; x < values.length; x++) {
                String value = values[x];
                if (value.matches("\\d")) {
                    int layers = Integer.parseInt(value);
                    PollenModification pos = new PollenModification(new BlockPos(x - center.getX(), 0, z - center.getZ()), layers);
                    positions.add(pos);
                }
            }
        }
        return positions.toArray(new PollenModification[0]);
    }

    /**
     * "  #  "
     * " ### "
     * "#####"
     * " ### "
     * "  #  "
     */
    public static BlockPos[] readPositionPattern(BlockPos center, String... pattern) {
        ArrayList<BlockPos> positions = new ArrayList<>();
        for (int z = pattern.length - 1; z >= 0; z--) {
            String zSlice = pattern[z];
            for (int x = 0; x < zSlice.length(); x++) {
                if (zSlice.charAt(x) != ' ') {
                    BlockPos pos = new BlockPos(new BlockPos(x - center.getX(), 0, z - center.getZ()));
                    positions.add(pos);
                }
            }
        }
        return positions.toArray(new BlockPos[0]);
    }

    public static BlockPos rotate(BlockPos pos, int times, BlockPos center) {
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

    public static BlockPos rotate(BlockPos pos, int times) {
        times = ((times % 4) + 4) % 4;
        if (times == 0) return pos;
        BlockPos.MutableBlockPos cursor = pos.mutable();
        for (int i = 0; i < times; i++) {
            int temp = cursor.getX();
            cursor.setX(cursor.getZ());
            cursor.setZ(-temp);
        }
        return cursor.immutable();
    }

    public static int toRotations(Direction direction) {
        return switch (direction) {
            case NORTH -> 0;
            case SOUTH -> 2;
            case WEST -> 1;
            case EAST -> 3;
            default -> -1;
        };
    }

    public static BlockPos rotate(BlockPos pos, Direction direction, BlockPos center) {
        return rotate(pos, toRotations(direction), center);
    }

    public static BlockPos rotate(BlockPos pos, Direction direction) {
        return rotate(pos, toRotations(direction));
    }
}
