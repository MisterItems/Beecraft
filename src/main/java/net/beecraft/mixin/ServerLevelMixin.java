package net.beecraft.mixin;

import net.beecraft.ability.BeecraftAbility;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.MolehillStage;
import net.beecraft.block.custom.MolehillBlock;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.mixingainsboro.ModServerLevel;
import net.beecraft.networking.payload.SetWeatherPayload;
import net.beecraft.util.MoleType;
import net.beecraft.weather.Weather;
import net.beecraft.weather.WeatherInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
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

import java.time.Instant;
import java.util.*;
import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin extends Level implements ModServerLevel {
    @Shadow
    public abstract long getDayCount();

    @Shadow
    public abstract List<ServerPlayer> players();

    protected ServerLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
        super(levelData, dimension, registryAccess, dimensionTypeRegistration, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
    }

    @Unique
    private long lastDayCount = Long.MIN_VALUE;

    @Unique
    private static WeatherInstance computeNextWeather(Map<Weather, Integer> sinceLastWeather, RandomSource random) {
        WeightedList.Builder<Weather> builder = WeightedList.builder();
        for (Weather weather : Weather.values()) builder.add(weather, weather.weight() * sinceLastWeather.getOrDefault(weather, 1));
        Weather chosen = builder.build().getRandomOrThrow(random);
        for (Weather weather : Weather.values()) sinceLastWeather.put(weather, weather == chosen ? 0 : sinceLastWeather.getOrDefault(weather, 0) + 1);
        return chosen.newInstance(random);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
        // WEATHER
        long gameTime = getGameTime();
        if (gameTime % 20 == 0 && dimension() == Level.OVERWORLD) {
            Instant now = Instant.now();
            long nowSecond = now.getEpochSecond();
            if (((ModLevelData) levelData).beecraft$nextWeather() == Long.MIN_VALUE) ((ModLevelData) levelData).beecraft$nextWeather(Math.floorDiv(nowSecond, WEATHER_INTERVAL_SECONDS) * WEATHER_INTERVAL_SECONDS + WEATHER_INTERVAL_SECONDS);
            Deque<WeatherInstance> nextWeathers = ((ModLevelData) levelData).beecraft$nextWeathers();
            Map<Weather, Integer> sinceLastWeather = ((ModLevelData) levelData).beecraft$sinceLastWeather();
            if (nextWeathers.size() < 3) {
                int missing = 3 - nextWeathers.size();
                for (int i = 0; i < missing; i++) nextWeathers.addLast(computeNextWeather(sinceLastWeather, random));
            }
            long nextWeather = ((ModLevelData) levelData).beecraft$nextWeather();
            if (((ModLevelData) levelData).beecraft$currentWeather() == null && nowSecond >= nextWeather) {
                ((ModLevelData) levelData).beecraft$nextWeatherEnd(nextWeather + WEATHER_DURATION_SECONDS);
                WeatherInstance newWeather = nextWeathers.pollFirst();
                nextWeathers.addLast(computeNextWeather(sinceLastWeather, random));
                if (newWeather != null) {
                    ((ModLevelData) levelData).beecraft$currentWeather(newWeather);
                    newWeather.begin(((ServerLevel) (Object) this));
                    WeatherInstance currentWeather = ((ModLevelData) levelData).beecraft$currentWeather();
                    Weather toSend = currentWeather == null ? null : currentWeather.weather();
                    for (ServerPlayer player : players())
                        player.connection.send(new ClientboundCustomPayloadPacket(new SetWeatherPayload(toSend)));
                }
            } else {
                WeatherInstance currentWeather = ((ModLevelData) levelData).beecraft$currentWeather();
                if (currentWeather != null && nowSecond >= ((ModLevelData) levelData).beecraft$nextWeatherEnd()) {
                    currentWeather.end(((ServerLevel) (Object) this));
                    ((ModLevelData) levelData).beecraft$nextWeather(Long.MIN_VALUE);
                    ((ModLevelData) levelData).beecraft$currentWeather(null);

                    for (ServerPlayer player : players())
                        player.connection.send(new ClientboundCustomPayloadPacket(new SetWeatherPayload((Weather) null)));
                }
            }
        }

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
