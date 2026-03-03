package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.client.mixingainsboro.ModMultiPlayerGameMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin implements ModMultiPlayerGameMode {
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

    @Override
    public Map<BlockPos, Float> beecraft$getDestroyStates() {
        return destroyStates;
    }

    @Inject(method = "method_41930", remap = false, at = @At(value = "FIELD:FIRST", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying:Z"))
    private void storeOnChange(BlockState blockState, BlockPos blockPos, Direction direction, int i, CallbackInfoReturnable<Packet> cir, @Local(ordinal = 0, argsOnly = true) BlockPos pos) {
        if (isDestroying) destroyStates.put(destroyBlockPos, destroyProgress);
    }

    @Inject(method = "method_41932", remap = false, at = @At(value = "HEAD"))
    private void removeStored(BlockPos blockPos, Direction direction, int i, CallbackInfoReturnable<Packet> cir) {
        destroyStates.remove(destroyBlockPos);
    }

    @WrapOperation(method = "method_41930", remap = false, at = @At(value = "FIELD:ALL", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;destroyProgress:F"))
    private void getProgress(MultiPlayerGameMode instance, float value, Operation<Void> original) {
        Float the = destroyStates.getOrDefault(destroyBlockPos, value);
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
        original.call(instance, value);
    }

//    @WrapOperation(method = "stopDestroyBlock", at = @At(value = "FIELD:ALL", opcode = Opcodes.GETFIELD, target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying:Z"))
//    private boolean fakeDestroying(MultiPlayerGameMode instance, Operation<Boolean> original) {
//        return true;
//    }

    @Inject(method = "continueDestroyBlock", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/level/block/state/BlockState;getDestroyProgress(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F"))
    private void setDestroying(BlockPos posBlock, Direction directionFacing, CallbackInfoReturnable<Boolean> cir) {
        isDestroying = true;
    }
}
