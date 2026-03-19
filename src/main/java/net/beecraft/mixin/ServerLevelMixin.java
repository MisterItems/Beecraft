package net.beecraft.mixin;

import net.beecraft.ability.BeecraftAbility;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.MolehillStage;
import net.beecraft.block.custom.MolehillBlock;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.mixingainsboro.ModServerLevel;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin extends Level implements ModServerLevel {
    @Shadow
    public abstract long getDayCount();

    protected ServerLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
        super(levelData, dimension, registryAccess, dimensionTypeRegistration, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
    }

    @Unique
    private long lastDayCount = Long.MIN_VALUE;

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
        // MOLE SPAWNING
        long dayCount = getDayCount();
        if (dayCount != lastDayCount) {
            Map<BlockPos, MoleType> molehillPositions = ((ModLevelData) levelData).beecraft$molehillPositions();
            for (Map.Entry<BlockPos, MoleType> entry : molehillPositions.entrySet()) {
                BlockPos pos = entry.getKey();
                MoleType moleType = entry.getValue();
                BlockState state = getBlockState(pos);
                if (state.isAir()) {
                    if (random.nextFloat() < 0.15F)
                        setBlock(pos, ModBlocks.MOLEHILL.defaultBlockState().setValue(MolehillBlock.TYPE, moleType), 2);
                } else if (state.is(ModBlocks.MOLEHILL)) {
                    MolehillStage stage = state.getValue(MolehillBlock.STAGE);
                    setBlock(pos, switch (stage) {
                        case FRESH -> state.setValue(MolehillBlock.STAGE, MolehillStage.DISAPPEARING);
                        case DISAPPEARING -> Blocks.AIR.defaultBlockState();
                    }, 2);
                }
            }
            lastDayCount = dayCount;
        }

        // ABILITY TICKER
        List<BeecraftAbility> forDimension = ((ModLevelData) levelData).beecraft$tickingAbilities().get(dimension());
        if (forDimension != null) for (Iterator<BeecraftAbility> iterator = forDimension.iterator(); iterator.hasNext(); ) {
            BeecraftAbility ability = iterator.next();
            if (ability.shouldEnd(((ServerLevel) (Object) this))) {
                ability.end(((ServerLevel) (Object) this));
                iterator.remove();
            } else ability.tick(((ServerLevel) (Object) this));
        }
    }

    @Override
    public void beecraft$addInitTickingAbility(BeecraftAbility ability) {
        ((ModLevelData) levelData).beecraft$tickingAbilities().computeIfAbsent(dimension(), key -> new ArrayList<>()).add(ability);
        ability.start(((ServerLevel) (Object) this));
    }
}
