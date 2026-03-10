package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.util.DestroyProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.level.block.state.BlockState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;


@Mixin(ServerPlayerGameMode.class)
public abstract class ServerPlayerGameModeMixin {
    @Shadow
    @Final
    protected ServerPlayer player;
    @Shadow
    protected ServerLevel level;
    @Shadow
    private int gameTicks;
    @Shadow
    private BlockPos destroyPos;
    @Shadow
    private BlockPos delayedDestroyPos;
    @Shadow
    private int destroyProgressStart;
    @Shadow
    private boolean isDestroyingBlock;

    @Unique
    private final Map<BlockPos, DestroyProgress> destroyStates = new Object2ObjectOpenHashMap<>();

    @Unique
    private static final int FAR_DISTANCE_SQR = 32 * 32;

    @Inject(method = "tick", at = @At(value = "TAIL"))
    private void clearFar(CallbackInfo ci) {
        if (gameTicks % 20 == 0) {
            BlockPos playerPos = player.blockPosition();
            for (Iterator<Map.Entry<BlockPos, DestroyProgress>> iterator = destroyStates.entrySet().iterator(); iterator.hasNext(); ) {
                Map.Entry<BlockPos, DestroyProgress> entry = iterator.next();
                BlockPos pos = entry.getKey();
                DestroyProgress progress = entry.getValue();
                if (playerPos.distSqr(pos) > FAR_DISTANCE_SQR) {
                    level.destroyBlockProgress(pos.hashCode(), pos, Byte.MAX_VALUE);
                    iterator.remove();
                } else if (level.getGameTime() >= progress.removeTime) {
                    level.destroyBlockProgress(pos.hashCode(), pos, Byte.MAX_VALUE);
                    iterator.remove();
                }
            }
        }
    }

    @Inject(method = "tick", at = @At(value = "FIELD:FIRST", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/server/level/ServerPlayerGameMode;hasDelayedDestroy:Z"))
    private void sendProgress(CallbackInfo ci) {
        level.destroyBlockProgress(delayedDestroyPos.hashCode(), delayedDestroyPos, -1);
    }

    @Inject(method = "tick", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/server/level/ServerPlayerGameMode;destroyBlock(Lnet/minecraft/core/BlockPos;)Z"))
    private void sendProgressOnDestroyDelayed(CallbackInfo ci) {
        level.destroyBlockProgress(delayedDestroyPos.hashCode(), delayedDestroyPos, -1);
    }

    @WrapOperation(method = "tick", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/server/level/ServerLevel;destroyBlockProgress(ILnet/minecraft/core/BlockPos;I)V"))
    private void modifyProgress(ServerLevel instance, int breakerId, BlockPos pos, int progress, Operation<Void> original) {
        original.call(instance, Objects.hash(pos.hashCode()), pos, progress);
    }

//    @WrapOperation(method = "tick", slice = @Slice(
//            from = @At(value = "FIELD:FIRST", opcode = Opcodes.GETFIELD, target = "Lnet/minecraft/server/level/ServerPlayerGameMode;isDestroyingBlock:Z")
//    ), at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/server/level/ServerPlayerGameMode;incrementDestroyProgress(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;I)F"))
//    private float destroyIfNeeded(ServerPlayerGameMode instance, BlockState state, BlockPos pos, int startTick, Operation<Float> original) {
//        float destroyProgress = original.call(instance, state, pos, startTick);
//        if (destroyProgress >= 1.0F) {
//            level.destroyBlockProgress(destroyPos.hashCode(), destroyPos, -1);
//            isDestroyingBlock = false;
//            destroyProgressStart = gameTicks;
//            destroyBlock(destroyPos);
//        }
//        return destroyProgress;
//    }

//    @ModifyExpressionValue(method = "handleBlockBreakAction", at = @At(value = "FIELD:FIRST", opcode = Opcodes.GETFIELD, target = "Lnet/minecraft/server/level/ServerPlayerGameMode;gameTicks:I"))
//    private int addSavedProgress(int original, @Local(ordinal = 0, argsOnly = true) BlockPos pos) {
//        DestroyProgress storedProgress = destroyProgress.get(pos);
//        destroyProgress.remove(pos);
//        if (storedProgress != null) return original - storedProgress;
//        return original;
//    }

    @ModifyExpressionValue(method = "handleBlockBreakAction", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/level/block/state/BlockState;getDestroyProgress(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F"))
    private float modifyDestroyProgress(float original, @Local(ordinal = 0, argsOnly = true) BlockPos pos, @Share("wouldInstamine") LocalBooleanRef wouldInstamine) {
        DestroyProgress storedProgress = destroyStates.get(pos);
        if (original < 1.0F) wouldInstamine.set(true);
        if (storedProgress != null) {
            destroyStates.remove(pos);
            destroyProgressStart -= (int) ((float) storedProgress.ticks / original * storedProgress.progressPerTick);
            return storedProgress.progressPerTick * (storedProgress.ticks + 1);
        }
        return original;
    }

    @WrapOperation(method = "handleBlockBreakAction", slice = @Slice(
            from = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/level/block/state/BlockState;getDestroyProgress(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F")
    ), at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private boolean fakeAir(BlockState instance, Operation<Boolean> original, @Share("wouldInstamine") LocalBooleanRef wouldInstamine) {
        return original.call(instance) || wouldInstamine.get();
    }

//    @ModifyExpressionValue(method = "handleBlockBreakAction", at = @At(value = "FIELD:FIRST", opcode = Opcodes.GETFIELD, target = "Lnet/minecraft/server/level/ServerPlayerGameMode;hasDelayedDestroy:Z"))
//    private boolean disableDelayedDestroy(boolean original) {
//        return true;
//    }

    @WrapOperation(method = "handleBlockBreakAction", at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/server/level/ServerLevel;destroyBlockProgress(ILnet/minecraft/core/BlockPos;I)V"))
    private void modifyDestroyProgressId(ServerLevel instance, int breakerId, BlockPos pos, int progress, Operation<Void> original) {
//        original.call(instance, Objects.hash(pos.hashCode()), pos, progress);
//        original.call(instance, pos.hashCode(), pos, progress);
    }

    @Inject(method = "handleBlockBreakAction", slice = @Slice(
            from = @At(value = "FIELD:FIRST", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/network/protocol/game/ServerboundPlayerActionPacket$Action;ABORT_DESTROY_BLOCK:Lnet/minecraft/network/protocol/game/ServerboundPlayerActionPacket$Action;")
    ), at = @At(value = "FIELD:FIRST", opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/server/level/ServerPlayerGameMode;isDestroyingBlock:Z"))
    private void storeProgress(BlockPos pos, ServerboundPlayerActionPacket.Action action, Direction face, int maxBuildHeight, int sequence, CallbackInfo ci) {
        if (isDestroyingBlock) {
            int progressSoFar = this.gameTicks - this.destroyProgressStart;
            destroyStates.put(destroyPos, new DestroyProgress(progressSoFar, level.getGameTime() + 400, level.getBlockState(pos).getDestroyProgress(player, level, pos)));
//            level.destroyBlockProgress(pos.hashCode(), pos, (int) (progressSoFar * level.getBlockState(pos).getDestroyProgress(player, level, pos) * 10.0F)); /// CHANGE
        }
    }

    @WrapOperation(method = "handleBlockBreakAction", slice = @Slice(
            from = @At(value = "FIELD:FIRST", opcode = Opcodes.GETSTATIC, target = "Lnet/minecraft/network/protocol/game/ServerboundPlayerActionPacket$Action;ABORT_DESTROY_BLOCK:Lnet/minecraft/network/protocol/game/ServerboundPlayerActionPacket$Action;")
    ), at = @At(value = "INVOKE:ALL", target = "Lnet/minecraft/server/level/ServerLevel;destroyBlockProgress(ILnet/minecraft/core/BlockPos;I)V"))
    private void removeSendProgressReset(ServerLevel instance, int breakerId, BlockPos pos, int progress, Operation<Void> original) {
    }
}
