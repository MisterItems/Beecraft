package net.beecraft.entity.custom.mole;

import com.mojang.serialization.Dynamic;
import net.beecraft.entity.ModEntities;
import net.beecraft.entity.ModEntityDataSerializers;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.util.MathUtils;
import net.beecraft.util.MoleType;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class Mole extends PathfinderMob {
    public static final int PICKUP_TIME = 40;
    private static final EntityDataAccessor<MoleType> DATA_TYPE = SynchedEntityData.defineId(Mole.class, ModEntityDataSerializers.MOLE_TYPE);
    private static final EntityDataAccessor<Long> DATA_DIGGING_START = SynchedEntityData.defineId(Mole.class, EntityDataSerializers.LONG);
    public long pickupTime = Long.MAX_VALUE;
    @Nullable
    public EntityReference<Player> owner = null;

    public Mole(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public Mole(Level level) {
        this(ModEntities.MOLE, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, Double.MAX_VALUE).add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TYPE, MoleType.GRASSLANDS);
        builder.define(DATA_DIGGING_START, Long.MAX_VALUE);
    }

    public MoleType getMoleType() {
        return entityData.get(DATA_TYPE);
    }

    public void setMoleType(MoleType type) {
        entityData.set(DATA_TYPE, type);
    }

    public long getDiggingStart() {
        return entityData.get(DATA_DIGGING_START);
    }

    public void setDiggingStart(long type) {
        entityData.set(DATA_DIGGING_START, type);
    }

    public void startDigging() {
        setDiggingStart(level().getGameTime());
    }

    @Override
    public boolean isInvulnerableTo(ServerLevel level, DamageSource damageSource) {
        return true;
    }

    @Override
    protected Brain.Provider<Mole> brainProvider() {
        return MoleAi.brainProvider();
    }

    @Override
    protected Brain<?> makeBrain(Dynamic<?> dynamic) {
        return MoleAi.makeBrain(brainProvider().makeBrain(dynamic));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.store("mole_type", MoleType.CODEC, getMoleType());
        long diggingStart = getDiggingStart();
        if (diggingStart != Long.MAX_VALUE) output.putLong("digging_start", diggingStart);
        if (pickupTime != Long.MAX_VALUE) output.putLong("pickup_time", pickupTime);
        if (owner != null) output.store("owner", EntityReference.codec(), owner);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        input.read("mole_type", MoleType.CODEC).ifPresent(this::setMoleType);
        input.getLong("digging_start").ifPresent(this::setDiggingStart);
        input.getLong("pickup_time").ifPresent(value -> pickupTime = value);
        input.read("owner", EntityReference.<Player>codec()).ifPresent(value -> owner = value);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        ProfilerFiller profilerFiller = Profiler.get();
        profilerFiller.push("moleBrain");
        getBrain().tick(level, this);
        profilerFiller.pop();
        profilerFiller.push("moleActivityUpdate");
        MoleAi.updateActivity(this);
        profilerFiller.pop();
        super.customServerAiStep(level);
    }

    @Override
    public void tick() {
        super.tick();
        Level level = level();
        if (level.isClientSide()) {
            long diggingStart = getDiggingStart();
            if (diggingStart != Long.MAX_VALUE) {
                BlockParticleOption particle = new BlockParticleOption(ParticleTypes.BLOCK, getBlockStateOn());
                double x = getX();
                double y = getY();
                double z = getZ();
                for (int i = 0; i < 5; i++)
                    level.addParticle(particle, x + MathUtils.randomNegPos1Float(random) * 0.1, y, z + MathUtils.randomNegPos1Float(random) * 0.1, MathUtils.randomNegPos1Float(random) * 0.5, 0.1, MathUtils.randomNegPos1Float(random) * 0.5);
            }
        } else {
            if (pickupTime == Long.MAX_VALUE) pickupTime = level.getGameTime() + PICKUP_TIME;
        }
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec, InteractionHand hand) {
        Level level = level();
        if (!level.isClientSide()) {
            if (hand == InteractionHand.MAIN_HAND) {
                if (owner == null || owner.matches(player)) {
                    if (getDiggingStart() == Long.MAX_VALUE) {
                        ItemStack mainHandItem = player.getItemInHand(hand);
                        if (mainHandItem.isEmpty()) {
                            if (level.getGameTime() >= pickupTime) {
                                ItemStack moleStack = new ItemStack(ModItems.MOLE);
                                moleStack.set(ModComponents.MOLE_TYPE, getMoleType());
                                player.setItemInHand(hand, moleStack);
                                player.displayClientMessage(Component.literal("You caught the mole.").withStyle(ChatFormatting.GREEN), false);
                                remove(RemovalReason.DISCARDED);
                                return InteractionResult.SUCCESS_SERVER;
                            } else player.displayClientMessage(Component.literal("The mole escaped your grasp!").withStyle(ChatFormatting.RED), false);
                        } else player.displayClientMessage(Component.literal("You can't pickup the mole, your hands are full!").withStyle(ChatFormatting.RED), false);
                    } else player.displayClientMessage(Component.literal("The mole's digging is too strong to salvage this situation!").withStyle(ChatFormatting.RED), false);
                } else player.displayClientMessage(Component.literal("You did not find this mole!").withStyle(ChatFormatting.RED), false);
            }
        }
        return super.interactAt(player, vec, hand);
    }

    @Override
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason spawnReason, @Nullable SpawnGroupData spawnGroupData) {
        MoleAi.initMemories(getBrain(), random);
        return super.finalizeSpawn(level, difficulty, spawnReason, spawnGroupData);
    }

    @SuppressWarnings("unchecked")
    @Override
    public Brain<Mole> getBrain() {
        return (Brain<Mole>) super.getBrain();
    }
}
