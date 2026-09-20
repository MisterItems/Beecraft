package net.beecraft.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.payload.SetWeatherPayload;
import net.beecraft.weather.Weather;
import net.beecraft.weather.WeatherInstance;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Shadow
    @Final
    private MinecraftServer server;

    @Inject(method = "remove", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;removePlayerImmediately(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/entity/Entity$RemovalReason;)V", ordinal = 0))
    private void removeBees(ServerPlayer player, CallbackInfo ci) {
        ((ModPlayer) player).beecraft$removeBees();
    }

    @Inject(method = "placeNewPlayer", at = @At(value = "TAIL"))
    private void onPlaceNew(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci, @Local(ordinal = 0) ServerGamePacketListenerImpl playerConnection) {
        for (Map.Entry<Identifier, ItemCooldowns.CooldownInstance> entry : player.getCooldowns().cooldowns.entrySet()) {
            ItemCooldowns.CooldownInstance instance = entry.getValue();
            player.getCooldowns().onCooldownStarted(entry.getKey(), instance.endTime() - instance.startTime());
        }

        Scoreboard scoreboard = server.getScoreboard();
        Objective objective = scoreboard.getObjective("honey");
        if (objective != null) {
            ReadOnlyScoreInfo scoreInfo = scoreboard.getPlayerScoreInfo(player, objective);
            if (scoreInfo != null) {
                ScoreAccess scoreAccess = scoreboard.getOrCreatePlayerScore(player, objective);
                int oldHoney = scoreAccess.get();
                scoreAccess.set(0);
                ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + oldHoney);
            }
        }

        WeatherInstance currentWeather = ((ModLevelData) player.level().getLevelData()).beecraft$currentWeather();
        Weather toSend = currentWeather == null ? null : currentWeather.weather();
        playerConnection.send(new ClientboundCustomPayloadPacket(new SetWeatherPayload(toSend)));
        if (currentWeather != null) currentWeather.applyModifiers(player);
    }
}
