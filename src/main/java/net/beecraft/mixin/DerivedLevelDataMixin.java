package net.beecraft.mixin;

import net.beecraft.ability.BeecraftAbility;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.DerivedLevelData;
import net.minecraft.world.level.storage.ServerLevelData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;
import java.util.Map;

@Mixin(DerivedLevelData.class)
public abstract class DerivedLevelDataMixin implements ModLevelData {
    @Shadow
    @Final
    private ServerLevelData wrapped;

    @Override
    public Map<BlockPos, MoleType> beecraft$molehillPositions() {
        return ((ModLevelData) wrapped).beecraft$molehillPositions();
    }

    @Override
    public Map<ResourceKey<Level>, List<BeecraftAbility>> beecraft$tickingAbilities() {
        return ((ModLevelData) wrapped).beecraft$tickingAbilities();
    }
}
