package net.misteritems.beecraft.mixin;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// ENABLE IF NETWORK RELATED BUG
@Mixin(Connection.class)
public abstract class ConnectionMixin {
    @Inject(method = "exceptionCaught", at = @At("HEAD"))
    private void pleaseTellMe(ChannelHandlerContext context, Throwable throwable, CallbackInfo ci) {
        System.out.println("NETWORK EXCEPTION! GET ON THIS!");
        throwable.printStackTrace();
        System.out.println("WOOP WOOP");
    }
}
