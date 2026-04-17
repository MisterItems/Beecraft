package net.beecraft.entity.custom;

import net.beecraft.attribute.ModAttributes;
import net.beecraft.entity.ModEntities;
import net.beecraft.particle.ModParticles;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class CelestialRift extends Entity {
    public static final EntityDataAccessor<Integer> DURATION = SynchedEntityData.defineId(CelestialRift.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Long> END = SynchedEntityData.defineId(CelestialRift.class, EntityDataSerializers.LONG);

    public CelestialRift(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    public CelestialRift(Level level) {
        this(ModEntities.CELESTIAL_RIFT, level);
    }

    @Override
    public void tick() {
        super.tick();
        Level level = level();
        double x = getX();
        double y = getY();
        double z = getZ();
        if (!level.isClientSide()) {
            long gameTime = level.getGameTime();
            if (getEnd() == Long.MIN_VALUE) setEnd(gameTime + getDuration());
            if (gameTime >= getEnd()) remove(RemovalReason.DISCARDED);
            if (tickCount % 2 == 0)
                for (ServerPlayer player : ((ServerLevel) level).players()) {
                    int celestialTier = (int) player.getAttributeValue(ModAttributes.CELESTIAL_TIER);
                    double inflation = 2 + celestialTier * 0.25;
                    player.connection.send(new ClientboundLevelParticlesPacket(
                            ModParticles.RIFT_AMBIENCE,
                            false,
                            false,
                            x + inflation,
                            y,
                            z,
                            0,
                            0,
                            (float) inflation * 0.5F,
                            0,
                            1
                    ));
                    player.connection.send(new ClientboundLevelParticlesPacket(
                            ModParticles.RIFT_AMBIENCE,
                            false,
                            false,
                            x - inflation,
                            y,
                            z,
                            0,
                            0,
                            (float) inflation * 0.5F,
                            0,
                            1
                    ));
                    player.connection.send(new ClientboundLevelParticlesPacket(
                            ModParticles.RIFT_AMBIENCE,
                            false,
                            false,
                            x,
                            y,
                            z + inflation,
                            (float) inflation * 0.5F,
                            0,
                            0,
                            0,
                            1
                    ));
                    player.connection.send(new ClientboundLevelParticlesPacket(
                            ModParticles.RIFT_AMBIENCE,
                            false,
                            false,
                            x,
                            y,
                            z - inflation,
                            (float) inflation * 0.5F,
                            0,
                            0,
                            0,
                            1
                    ));
                }
        } else {
            if (tickCount % 2 == 0)
                level.addParticle(ModParticles.RIFT_AMBIENCE, false, false, x, y, z, 1, 1, 1);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DURATION, 0);
        builder.define(END, Long.MIN_VALUE);
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float f) {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput valueInput) {
        valueInput.getInt("duration").ifPresent(this::setDuration);
        valueInput.getLong("end").ifPresentOrElse(this::setEnd, () -> setEnd(Long.MIN_VALUE));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput valueOutput) {
        valueOutput.putInt("duration", getDuration());
        valueOutput.putLong("end", getEnd());
    }

    public int getDuration() {
        return entityData.get(DURATION);
    }

    public void setDuration(int end) {
        entityData.set(DURATION, end);
    }

    public long getEnd() {
        return entityData.get(END);
    }

    public void setEnd(long end) {
        entityData.set(END, end);
    }
}
