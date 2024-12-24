package net.misteritems.beecraft.entity.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.entity.ModEntities;

public class Sprout extends Entity {
    public static final EntityDataAccessor<Integer> HEALTH = SynchedEntityData.defineId(Sprout.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> MAX_HEALTH = SynchedEntityData.defineId(Sprout.class, EntityDataSerializers.INT);

    public Sprout(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    public Sprout(Level level) {
        super(ModEntities.SPROUT, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(HEALTH, 0);
        builder.define(MAX_HEALTH, 0);
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float f) {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        setHealth(tag.getInt("health"));
        setMaxHealth(tag.getInt("max_health"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("health", getHealth());
        tag.putInt("max_health", getMaxHealth());
    }

    public int getHealth() {
        return entityData.get(HEALTH);
    }

    public void setHealth(int health) {
        entityData.set(HEALTH, health);
    }

    public int getMaxHealth() {
        return entityData.get(MAX_HEALTH);
    }

    public void setMaxHealth(int maxHealth) {
        entityData.set(MAX_HEALTH, maxHealth);
    }
}
