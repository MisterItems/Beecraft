package net.beecraft.mixin;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Pair;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.payload.SetParaphernaliaPayload;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.function.Consumer;

@Mixin(ServerEntity.class)
public abstract class ServerEntityMixin {
    @Shadow
    @Final
    private Entity entity;

    @WrapOperation(method = "addPairing", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerEntity;sendPairingData(Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V", ordinal = 0))
    private void sendParaphernalia(ServerEntity instance, ServerPlayer player, Consumer<Packet<ClientGamePacketListener>> consumer, Operation<Void> original, @Local(ordinal = 0) List<Packet<? super ClientGamePacketListener>> packets) {
        original.call(instance, player, consumer);
        if (entity instanceof Player p) {
            List<Pair<ParaphernaliaSlot, ItemStack>> list = Lists.newArrayList();
            for (ParaphernaliaSlot slot : ParaphernaliaSlot.values()) {
                ItemStack itemStack = ((ModPlayer) p).beecraft$getParaphernalia(slot);
                if (!itemStack.isEmpty()) list.add(Pair.of(slot, itemStack.copy()));
            }
            if (!list.isEmpty()) packets.add(new ClientboundCustomPayloadPacket(new SetParaphernaliaPayload(entity.getId(), list)));
        }
    }

    @WrapMethod(method = "sendPairingData")
    private void hideItemEntities(ServerPlayer player, Consumer<Packet<ClientGamePacketListener>> consumer, Operation<Void> original) {
        if (entity instanceof ItemEntity itemEntity) {
            if (itemEntity.target == null || itemEntity.target.equals(player.getUUID())) original.call(player, consumer);
        } else original.call(player, consumer);
    }
}
