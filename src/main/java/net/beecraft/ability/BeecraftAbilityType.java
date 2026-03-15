package net.beecraft.ability;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Function;

public record BeecraftAbilityType<T extends BeecraftAbility>(MapCodec<T> codec, Function<ServerPlayer, T> create) {
}
