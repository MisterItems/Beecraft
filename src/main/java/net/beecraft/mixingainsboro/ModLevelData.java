package net.beecraft.mixingainsboro;

import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;

import java.util.Map;

public interface ModLevelData {
    Map<BlockPos, MoleType> beecraft$molehillPositions();
}
