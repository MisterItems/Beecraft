package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Iterator;
import java.util.Map;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin {
    @Shadow
    private BlockPos destroyBlockPos;
    @Shadow
    private float destroyProgress;
    @Shadow
    @Final
    private Minecraft minecraft;
    @Unique
    private final Map<BlockPos, Float> destroyStates = new Object2ObjectOpenHashMap<>();

    @Unique
    private static final int FAR_DISTANCE_SQR = 64 * 64;

    @Inject(method = "tick", at = @At(value = "TAIL"))
    private void clearFar(CallbackInfo ci) {
        LocalPlayer player = minecraft.player;
        if (player != null && player.tickCount % 20 == 0) {
            BlockPos playerPos = player.blockPosition();
            for (Iterator<BlockPos> iterator = destroyStates.keySet().iterator(); iterator.hasNext(); ) {
                BlockPos pos = iterator.next();
                if (playerPos.distSqr(pos) > FAR_DISTANCE_SQR) iterator.remove();
            }
        }
    }

    @WrapOperation(method = "method_41930", remap = false, at = @At(value = "FIELD:ALL", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;destroyProgress:F"))
    private void getProgress(MultiPlayerGameMode instance, float value, Operation<Void> original) {
        Float the = destroyStates.getOrDefault(destroyBlockPos, value);
        destroyStates.remove(destroyBlockPos);
        original.call(instance, the);
    }

    @WrapOperation(method = "stopDestroyBlock", at = @At(value = "FIELD:ALL", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;destroyProgress:F"))
    private void storeProgress(MultiPlayerGameMode instance, float value, Operation<Void> original) {
        destroyStates.put(destroyBlockPos, destroyProgress);
        original.call(instance, value);
    }
}
