package net.beecraft.client.renderer.fog;

import net.beecraft.client.mixingainsboro.ModClientLevelData;
import net.beecraft.weather.Weather;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.jspecify.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class ChargedCurrentsFogEnvironment extends FogEnvironment {
    @Override
    public int getBaseColor(ClientLevel clientLevel, Camera camera, int i, float f) {
        return 0x00D0D0;
    }

    @Override
    public void setupFog(FogData fogData, Camera camera, ClientLevel clientLevel, float f, DeltaTracker deltaTracker) {
        fogData.environmentalStart = 10.0F;
        fogData.environmentalEnd = 100.0F;

        fogData.skyEnd = fogData.environmentalEnd;
        fogData.cloudEnd = fogData.environmentalEnd;
    }

    @Override
    public boolean isApplicable(@Nullable FogType fogType, Entity entity) {
        return ((ModClientLevelData) entity.level().getLevelData()).beecraft$currentWeather() == Weather.CHARGED_CURRENTS;
    }
}
