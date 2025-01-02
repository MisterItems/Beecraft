package net.misteritems.beecraft.mixin;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Pair;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import net.misteritems.beecraft.networking.payload.SetParaphernaliaPayload;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ServerEntity.class)
public abstract class ServerEntityMixin {
    @Shadow
    @Final
    private Entity entity;

    @Inject(method = "addPairing", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerEntity;sendPairingData(Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V", ordinal = 0))
    private void sendParaphernalia(ServerPlayer player, CallbackInfo ci, @Local(ordinal = 0) List<Packet<? super ClientGamePacketListener>> packets) {
        if (entity instanceof ModPlayer modPlayer) {
            List<Pair<ParaphernaliaSlot, ItemStack>> list = Lists.newArrayList();
            for (ParaphernaliaSlot slot : ParaphernaliaSlot.values()) {
                ItemStack itemStack = modPlayer.beecraft$getParaphernalia(slot);
                if (!itemStack.isEmpty()) list.add(Pair.of(slot, itemStack.copy()));
            }
            if (!list.isEmpty()) packets.add(new ClientboundCustomPayloadPacket(new SetParaphernaliaPayload(entity.getId(), list)));
        }
    }
}
