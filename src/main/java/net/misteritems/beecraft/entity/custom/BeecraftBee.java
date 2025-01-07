package net.misteritems.beecraft.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.TokenType;
import net.misteritems.beecraft.block.custom.TokenBlock;
import net.misteritems.beecraft.block.entity.custom.TokenBlockEntity;
import net.misteritems.beecraft.entity.BeeType;
import net.misteritems.beecraft.entity.ModEntities;
import net.misteritems.beecraft.entity.ModEntityDataSerializers;
import net.misteritems.beecraft.item.custom.CollectorItem;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Optional;
import java.util.UUID;

public class BeecraftBee extends Bee implements OwnableEntity {
    private static final EntityDataAccessor<BeeType> DATA_TYPE = SynchedEntityData.defineId(BeecraftBee.class, ModEntityDataSerializers.BEE_TYPE);
    protected static final EntityDataAccessor<Optional<UUID>> DATA_OWNERUUID_ID = SynchedEntityData.defineId(
            BeecraftBee.class, EntityDataSerializers.OPTIONAL_UUID
    );
    public int collectionTimer = 0;
    public Vec3 from;
    public Vec3 to;
    public int collectionTime = 0;

    public BeecraftBee(EntityType<? extends BeecraftBee> entityType, Level level) {
        super(entityType, level);
        noPhysics = true;
        setNoGravity(true);
    }

    public BeecraftBee(Level level) {
        this(ModEntities.BEE, level);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level() instanceof ServerLevel serverLevel) {
            BeeType type = getBeeType();
            if (collectionTimer < collectionTime)
                collectionTimer++;
            LivingEntity owner = getOwner();
            if (owner != null) {
                if (collectionTimer >= collectionTime) {
                    collectionTimer = 0;
                    collectionTime = type.collectionInterval.sample(random);
                    ArrayList<BlockPos> possibilities = new ArrayList<>(49);
                    BlockPos playerPos = owner.blockPosition();
                    HashSet<BlockPos> taken = new HashSet<>();
                    for (BeecraftBee bee : level().getEntitiesOfClass(getClass(), new AABB(playerPos).inflate(7)))
                        if (bee.to != null) taken.add(BlockPos.containing(bee.to).below());
                    for (BlockPos pos : BlockPos.betweenClosed(playerPos.offset(-3, -3, -3), playerPos.offset(3, 3, 3))) {
                        BlockState state = level().getBlockState(pos);
                        if (state.is(ModBlocks.POLLEN) && level().getBlockState(pos.above()).isAir() && !taken.contains(pos))
                            possibilities.add(pos.immutable());
                    }
                    if (possibilities.isEmpty()) {
                        from = null;
                        to = null;
                    } else {
                        BlockPos randPos = possibilities.get(random.nextInt(possibilities.size()));
                        from = position();
                        to = Vec3.atLowerCornerWithOffset(randPos, 0.5, 1.0, 0.5);
                    }
                }
            }
            int avgCollectionTime = (type.collectionInterval.getMinValue() + type.collectionInterval.getMaxValue()) / 2;
            if (from != null && to != null) {
                float forty = avgCollectionTime / 7.5F;
                if (collectionTimer <= forty) {
                    float factor = collectionTimer / forty;
                    setPos(Mth.lerp(factor, from, to));
                } else if (collectionTimer <= avgCollectionTime / 3.75F) {
                    if (collectionTimer == avgCollectionTime / 5.0F) {
                        BlockPos blow = BlockPos.containing(to).below();
                        if (owner instanceof Player player) {
                            if (player instanceof ServerPlayer serverPlayer) {
                                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.MOSS_BREAK), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.2F, 1, level().random.nextLong());
                                serverPlayer.connection.send(soundPacket);
                            }
                            CollectorItem.breakPollen(level(), player, blow);
                            if (getBeeType() == BeeType.MANLY) {
                                TokenType.basicBombBreakPollen(level(), player, blow);
                                TokenType.basicBombBreakPollen(level(), player, blow);
                            }
                            if (getBeeType() == BeeType.MONSOON) {
                                TokenType.growFlowers(serverLevel, blow);
                            }
                            if (random.nextFloat() < type.tokenChance) {
                                Optional<TokenType> optionalType = type.whatever.getRandomValue(random);
                                if (optionalType.isPresent()) {
                                    BlockState tokenState = ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, optionalType.get());
                                    BlockPos tokenPos = blow.above();
                                    if (!level().getBlockState(tokenPos).is(ModBlocks.SEEDLING)) {
                                        level().setBlock(tokenPos, tokenState, 3);
                                        if (level().getBlockEntity(tokenPos) instanceof TokenBlockEntity blockEntity)
                                            blockEntity.ownerUUID = getOwnerUUID();
                                    }
                                }
                            }
                        }
                    }
                } else if (collectionTimer <= avgCollectionTime / 2.5F) {
                    float factor = (collectionTimer - 2 * forty) / forty;
                    setPos(Mth.lerp(factor, to, from));
                } else {
                    from = null;
                    to = null;
                }
            }
        }
    }

    @Override
    public boolean shouldRender(double x, double y, double z) {
        return true;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.targetSelector.addGoal(2, new ResetUniversalAngerTargetGoal<>(this, true));
        this.beePollinateGoal = new Bee.BeePollinateGoal();
        this.goToHiveGoal = new Bee.BeeGoToHiveGoal();
        this.goToKnownFlowerGoal = new Bee.BeeGoToKnownFlowerGoal();
    }

    @Override
    public boolean isInvulnerableTo(ServerLevel serverLevel, DamageSource damageSource) {
        return true;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        setBeeType(BeeType.values()[compound.getInt("type")]);
        if (compound.contains("owner"))
            setOwnerUUID(compound.getUUID("owner"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("type", getBeeType().ordinal());
        compound.putUUID("owner", getOwnerUUID());
    }

    public BeeType getBeeType() {
        return entityData.get(DATA_TYPE);
    }

    public void setBeeType(BeeType type) {
        entityData.set(DATA_TYPE, type);
    }

    @Nullable
    @Override
    public UUID getOwnerUUID() {
        return entityData.get(DATA_OWNERUUID_ID).orElse(null);
    }

    public void setOwnerUUID(UUID id) {
        entityData.set(DATA_OWNERUUID_ID, Optional.of(id));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TYPE, BeeType.BASIC);
        builder.define(DATA_OWNERUUID_ID, Optional.empty());
    }

    @Override
    public boolean isSilent() {
        return true;
    }

}
