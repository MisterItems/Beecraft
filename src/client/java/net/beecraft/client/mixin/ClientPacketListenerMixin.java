package net.beecraft.client.mixin;

import net.beecraft.client.mixingainsboro.ModMultiPlayerGameMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @Inject(method = "handleBlockDestruction", at = @At(value = "TAIL"))
    private static void believeServer(ClientboundBlockDestructionPacket packet, CallbackInfo ci) {
        if (packet.getProgress() == Byte.MAX_VALUE) ((ModMultiPlayerGameMode) Minecraft.getInstance().gameMode).beecraft$getDestroyStates().remove(packet.getPos());
    }
}
