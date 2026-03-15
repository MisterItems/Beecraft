package net.beecraft.ability;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.level.ServerLevel;

public abstract class BeecraftAbility {
    public static final MapCodec<BeecraftAbility> CODEC = BeecraftAbilities.REGISTRY.byNameCodec().dispatchMap(
            BeecraftAbility::type,
            BeecraftAbilityType::codec
    );

    public abstract void start(ServerLevel level);

    public abstract void tick(ServerLevel level);

    public abstract void end(ServerLevel level);

    public abstract boolean shouldEnd(ServerLevel level);

    public abstract BeecraftAbilityType<?> type();
}
