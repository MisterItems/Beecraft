package net.beecraft.entity.ai.behavior;

import com.google.common.collect.ImmutableMap;
import net.beecraft.entity.custom.mole.Mole;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SimpleExplosionDamageCalculator;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

public class MoleDigging<E extends Mole> extends Behavior<E> {
    private static final ExplosionDamageCalculator EXPLOSION_DAMAGE_CALCULATOR = new SimpleExplosionDamageCalculator(false, false, Optional.of(1.0F), Optional.empty());

    public MoleDigging(int duration) {
        super(ImmutableMap.of(), duration);
    }

    protected boolean canStillUse(ServerLevel serverLevel, E mole, long l) {
        return mole.getRemovalReason() == null;
    }

    protected boolean checkExtraStartConditions(ServerLevel serverLevel, E mole) {
        return mole.onGround() || mole.isInWater() || mole.isInLava();
    }

    @Override
    protected void tick(ServerLevel level, E mole, long gameTime) {
        if (gameTime % 5 == 0) mole.playSound(SoundEvents.ROOTED_DIRT_STEP, 1.0F, 0.5F);
    }

    protected void start(ServerLevel serverLevel, E mole, long l) {
        mole.startDigging();

        mole.getBrain().eraseMemory(MemoryModuleType.PATH);
        mole.getBrain().eraseMemory(MemoryModuleType.LOOK_TARGET);
        mole.getBrain().eraseMemory(MemoryModuleType.NEAREST_VISIBLE_PLAYER);
        mole.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        mole.getBrain().eraseMemory(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
        mole.setDeltaMovement(Vec3.ZERO);
    }

    protected void stop(ServerLevel serverLevel, E mole, long l) {
        if (mole.getRemovalReason() == null) {
            if (mole.owner != null) {
                Player player = mole.owner.getEntity(serverLevel, Player.class);
                if (player != null) player.displayClientMessage(Component.literal("The mole ran away and self-destructed!").withStyle(ChatFormatting.RED), false);
            }
            serverLevel.explode(
                    mole,
                    null,
                    EXPLOSION_DAMAGE_CALCULATOR,
                    mole.getX(),
                    mole.getY(),
                    mole.getZ(),
                    1.0F,
                    false,
                    Level.ExplosionInteraction.NONE
            );
            mole.remove(Entity.RemovalReason.DISCARDED);
        }
    }
}