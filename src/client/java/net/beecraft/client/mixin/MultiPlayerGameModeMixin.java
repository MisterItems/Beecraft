package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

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
    @Shadow
    private boolean isDestroying;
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

    @Inject(method = "method_41930", remap = false, at = @At(value = "FIELD:FIRST", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying:Z"))
    private void storeOnChange(BlockState blockState, BlockPos blockPos, Direction direction, int i, CallbackInfoReturnable<Packet> cir, @Local(ordinal = 0, argsOnly = true) BlockPos pos) {
        if (isDestroying) {
            destroyStates.put(destroyBlockPos, destroyProgress);
            System.out.println("STORAGE BUT HERE: " + destroyProgress);
        }
    }

    @Inject(method = "method_41932", remap = false, at = @At(value = "HEAD"))
    private void removeStored(BlockPos blockPos, Direction direction, int i, CallbackInfoReturnable<Packet> cir) {
        destroyStates.remove(destroyBlockPos);
    }

    @WrapOperation(method = "method_41930", remap = false, at = @At(value = "FIELD:ALL", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;destroyProgress:F"))
    private void getProgress(MultiPlayerGameMode instance, float value, Operation<Void> original) {
        Float the = destroyStates.getOrDefault(destroyBlockPos, value);
        System.out.println(the);
        destroyStates.remove(destroyBlockPos);
        original.call(instance, the);
    }

    @WrapOperation(method = "method_41930", remap = false, at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/client/multiplayer/ClientLevel;destroyBlockProgress(ILnet/minecraft/core/BlockPos;I)V"))
    private void changeId1(ClientLevel instance, int breakerId, BlockPos pos, int progress, Operation<Void> original) {
        original.call(instance, pos.hashCode(), pos, progress);
    }

    @WrapOperation(method = "stopDestroyBlock", at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/client/multiplayer/ClientLevel;destroyBlockProgress(ILnet/minecraft/core/BlockPos;I)V"))
    private void changeId2(ClientLevel instance, int breakerId, BlockPos pos, int progress, Operation<Void> original) {
    }

    @WrapOperation(method = "continueDestroyBlock", at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/client/multiplayer/ClientLevel;destroyBlockProgress(ILnet/minecraft/core/BlockPos;I)V"))
    private void changeId3(ClientLevel instance, int breakerId, BlockPos pos, int progress, Operation<Void> original) {
        original.call(instance, pos.hashCode(), pos, progress);
    }

    @WrapOperation(method = "stopDestroyBlock", at = @At(value = "FIELD:ALL", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;destroyProgress:F"))
    private void storeProgress(MultiPlayerGameMode instance, float value, Operation<Void> original) {
        destroyStates.put(destroyBlockPos, destroyProgress);
        System.out.println("STORAGE: " + destroyProgress);
        original.call(instance, value);
    }
}
