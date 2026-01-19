package net.beecraft.util;

import net.minecraft.resources.Identifier;

public record CooldownEntry(Identifier key, int startTime, int endTime) {
}
