package net.beecraft.entity.custom.mole;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import net.beecraft.entity.ai.behavior.MoleDigging;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Unit;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.LookAtTargetSink;
import net.minecraft.world.entity.ai.behavior.MoveToTargetSink;
import net.minecraft.world.entity.ai.behavior.SetWalkTargetAwayFrom;
import net.minecraft.world.entity.ai.behavior.Swim;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.schedule.Activity;

import java.util.List;

public class MoleAi {
    private static final UniformInt DIG_TIME = UniformInt.of(80, 140);
    public static final int DIG_DURATION = 20;

    private static final List<SensorType<? extends Sensor<? super Mole>>> SENSOR_TYPES = List.of(
            SensorType.NEAREST_PLAYERS
    );
    private static final List<MemoryModuleType<?>> MEMORY_TYPES = List.of(
            MemoryModuleType.PATH,
            MemoryModuleType.LOOK_TARGET,
            MemoryModuleType.NEAREST_VISIBLE_PLAYER,
            MemoryModuleType.WALK_TARGET,
            MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE,
            MemoryModuleType.DIG_COOLDOWN
    );

    protected static void initMemories(Brain<Mole> brain, RandomSource random) {
        brain.setMemoryWithExpiry(MemoryModuleType.DIG_COOLDOWN, Unit.INSTANCE, DIG_TIME.sample(random));
    }

    public static Brain.Provider<Mole> brainProvider() {
        return Brain.provider(MEMORY_TYPES, SENSOR_TYPES);
    }

    protected static Brain<?> makeBrain(Brain<Mole> brain) {
        initCoreActivity(brain);
        initAvoidActivity(brain);
        initDiggingActivity(brain);
        brain.setCoreActivities(ImmutableSet.of(Activity.CORE));
        brain.setDefaultActivity(Activity.AVOID);
        brain.useDefaultActivity();
        return brain;
    }

    private static void initDiggingActivity(Brain<Mole> brain) {
        brain.addActivityWithConditions(
                Activity.DIG,
                ImmutableList.of(
                        Pair.of(0, new MoleDigging<>(DIG_DURATION))
                ),
                ImmutableSet.of(Pair.of(MemoryModuleType.DIG_COOLDOWN, MemoryStatus.VALUE_ABSENT))
        );
    }

    private static void initCoreActivity(Brain<Mole> brain) {
        brain.addActivity(
                Activity.CORE,
                0,
                ImmutableList.of(
                        new Swim<>(0.8F),
                        new LookAtTargetSink(45, 90),
                        new MoveToTargetSink()
                )
        );
    }

    private static void initAvoidActivity(Brain<Mole> brain) {
        brain.addActivityAndRemoveMemoryWhenStopped(
                Activity.AVOID,
                0,
                ImmutableList.of(
                        SetWalkTargetAwayFrom.entity(MemoryModuleType.NEAREST_VISIBLE_PLAYER, 1.5F, Integer.MAX_VALUE, true)
                ),
                MemoryModuleType.NEAREST_VISIBLE_PLAYER
        );
    }

    public static void updateActivity(Mole mole) {
        mole.getBrain().setActiveActivityToFirstValid(ImmutableList.of(Activity.DIG, Activity.AVOID));
    }
}
