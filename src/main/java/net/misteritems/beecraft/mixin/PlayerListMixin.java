package net.misteritems.beecraft.mixin;

import net.minecraft.network.Connection;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.item.ItemCooldowns;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Inject(method = "remove", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;removePlayerImmediately(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/entity/Entity$RemovalReason;)V", ordinal = 0))
    private void removeBees(ServerPlayer player, CallbackInfo ci) {
        ((ModPlayer) player).beecraft$removeBees();
    }

    @Inject(method = "placeNewPlayer", at = @At(value = "TAIL"))
    private void zeeg(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
        for (Map.Entry<ResourceLocation, ItemCooldowns.CooldownInstance> entry : player.getCooldowns().cooldowns.entrySet()) {
            ItemCooldowns.CooldownInstance instance = entry.getValue();
            player.getCooldowns().onCooldownStarted(entry.getKey(), instance.endTime() - instance.startTime());
        }
    }
}
