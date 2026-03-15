package net.beecraft.mixingainsboro;

import net.beecraft.ability.BeecraftAbility;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Map;

public interface ModLevelData {
    Map<BlockPos, MoleType> beecraft$molehillPositions();

    Map<ResourceKey<Level>, List<BeecraftAbility>> beecraft$tickingAbilities();
}
