package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.ability.BeecraftAbility;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.util.ModCodecs;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.PrimaryLevelData;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mixin(PrimaryLevelData.class)
public abstract class PrimaryLevelDataMixin implements net.beecraft.mixingainsboro.ModLevelData {
    @Unique
    private static final Codec<Map.Entry<BlockPos, MoleType>> MOLEHILL_CODEC = ModCodecs.entryCodec(BlockPos.CODEC, MoleType.CODEC);
    @Unique
    private static final Codec<Map.Entry<ResourceKey<Level>, List<BeecraftAbility>>> ABILITIES_CODEC = ModCodecs.entryCodec(ResourceKey.codec(Registries.DIMENSION), BeecraftAbility.CODEC.codec().listOf());
    @Unique
    private final Map<BlockPos, MoleType> molehillPositions = new Object2ObjectOpenHashMap<>();
    @Unique
    private final Map<ResourceKey<Level>, List<BeecraftAbility>> tickingAbilities = new HashMap<>();

    @Inject(method = "setTagData", at = @At("TAIL"))
    private void setMcgTagData(RegistryAccess registryAccess, CompoundTag tag, @Nullable CompoundTag localPlayerTag, CallbackInfo ci) {
        tag.store("beecraft$molehill_positions", MOLEHILL_CODEC.listOf(), List.copyOf(molehillPositions.entrySet()));
        tag.store("beecraft$ticking_abilities", ABILITIES_CODEC.listOf(), List.copyOf(tickingAbilities.entrySet()));
    }

    @ModifyReturnValue(method = "parse", at = @At("RETURN"))
    private static <T> PrimaryLevelData parseMcg(PrimaryLevelData original, @Local(ordinal = 0, argsOnly = true) Dynamic<T> dynamic) {
        DataResult<List<Map.Entry<BlockPos, MoleType>>> positionsResult = dynamic.get("beecraft$molehill_positions").read(MOLEHILL_CODEC.listOf());
        if (positionsResult.isSuccess()) {
            Map<BlockPos, MoleType> molehillPositions = ((ModLevelData) original).beecraft$molehillPositions();
            molehillPositions.clear();
            for (Map.Entry<BlockPos, MoleType> entry : positionsResult.getOrThrow())
                molehillPositions.put(entry.getKey(), entry.getValue());
        }
        DataResult<List<Map.Entry<ResourceKey<Level>, List<BeecraftAbility>>>> abilitiesResult = dynamic.get("beecraft$ticking_abilities").read(ABILITIES_CODEC.listOf());
        if (abilitiesResult.isSuccess()) {
            Map<ResourceKey<Level>, List<BeecraftAbility>> tickingAbilities = ((ModLevelData) original).beecraft$tickingAbilities();
            tickingAbilities.clear();
            for (Map.Entry<ResourceKey<Level>, List<BeecraftAbility>> entry : abilitiesResult.getOrThrow())
                tickingAbilities.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        return original;
    }

    @Override
    public Map<BlockPos, MoleType> beecraft$molehillPositions() {
        return molehillPositions;
    }

    @Override
    public Map<ResourceKey<Level>, List<BeecraftAbility>> beecraft$tickingAbilities() {
        return tickingAbilities;
    }
}
