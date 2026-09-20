package net.beecraft.mixingainsboro;

import net.beecraft.ability.BeecraftAbility;

public interface ModServerLevel {
    long WEATHER_DURATION_SECONDS = 60;//4 * 60 * 60;
    long WEATHER_INTERVAL_SECONDS = 2;//24 * 60 * 60;

    void beecraft$addInitTickingAbility(BeecraftAbility ability);
}
