package net.beecraft.entity.custom;

import net.beecraft.block.ModBlocks;
import net.beecraft.block.TokenType;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.block.custom.TokenBlock;
import net.beecraft.block.entity.custom.TokenBlockEntity;
import net.beecraft.entity.BeeType;
import net.beecraft.entity.ModEntities;
import net.beecraft.entity.ModEntityDataSerializers;
import net.beecraft.item.custom.CollectorItem;
import net.beecraft.util.PatternUtils;
import net.beecraft.util.PollenModification;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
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
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Optional;

public class BeecraftBee extends Bee implements OwnableEntity {
    private static final EntityDataAccessor<BeeType> DATA_TYPE = SynchedEntityData.defineId(BeecraftBee.class, ModEntityDataSerializers.BEE_TYPE);
    protected static final EntityDataAccessor<Optional<EntityReference<LivingEntity>>> DATA_OWNERUUID_ID = SynchedEntityData.defineId(
            BeecraftBee.class, EntityDataSerializers.OPTIONAL_LIVING_ENTITY_REFERENCE
    );
    public int collectionTimer = 0;
    @Nullable
    public Vec3 from;
    @Nullable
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

    public static final PollenModification[] MONSOON_PATTERN = PatternUtils.readModificationPattern(new BlockPos(3, 0, 3),
            " | |50|50|50| | ",
            " |50|75|75|75|50| ",
            "50|75|75|100|75|75|50",
            "50|75|100|100|100|75|50",
            "50|75|75|100|75|75|50",
            " |50|75|75|75|50| ",
            " | |50|50|50| | "
    );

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
                    ArrayList<BlockPos> lowestPossibilities = new ArrayList<>();
                    int lowest = Integer.MAX_VALUE;
//                    ArrayList<BlockPos> highestPossibilities = new ArrayList<>();
//                    int highest = Integer.MIN_VALUE;
                    for (BeecraftBee bee : level().getEntitiesOfClass(getClass(), new AABB(playerPos).inflate(7)))
                        if (bee.to != null) taken.add(BlockPos.containing(bee.to).below());
                    for (BlockPos pos : BlockPos.betweenClosed(playerPos.offset(-3, -3, -3), playerPos.offset(3, 3, 3))) {
                        BlockState state = level().getBlockState(pos);
                        if (state.getBlock() instanceof PollenBlock block && level().getBlockState(pos.above()).isAir() && !taken.contains(pos)) {
                            int height = state.getValue(block.heightProperty);
                            BlockPos immutable = pos.immutable();
//                            if (height >= highest) {
//                                if (height > highest) {
//                                    highest = height;
//                                    highestPossibilities.clear();
//                                }
//                                highestPossibilities.add(immutable);
//                            }
                            if (height <= lowest) {
                                if (height < lowest) {
                                    lowest = height;
                                    lowestPossibilities.clear();
                                }
                                lowestPossibilities.add(immutable);
                            }
                            possibilities.add(immutable);
                        }
                    }
                    if (possibilities.isEmpty()) {
                        from = null;
                        to = null;
                    } else {
                        BlockPos randPos;
                        if (type == BeeType.MONSOON) randPos = lowestPossibilities.get(random.nextInt(lowestPossibilities.size()));
                        else randPos = possibilities.get(random.nextInt(possibilities.size()));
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
                            if (type == BeeType.MANLY) {
                                TokenType.basicBombBreakPollen(level(), player, blow);
                                TokenType.basicBombBreakPollen(level(), player, blow);
                            } else if (type == BeeType.MONSOON) {
                                BlockPos.MutableBlockPos cursor = blow.mutable();
                                for (PollenModification modification : MONSOON_PATTERN) {
                                    BlockPos offset = modification.pos();
                                    int percent = modification.layers();
                                    cursor.setWithOffset(blow, offset);
                                    BlockState state = level().getBlockState(cursor);
                                    if (state.getBlock() instanceof PollenBlock pollenBlock) {
                                        float scaledPercent = percent * 0.01F;
                                        int height = state.getValue(pollenBlock.heightProperty);
                                        int maxHeight = pollenBlock.heightProperty.max;
                                        int newHeight = Math.min(height + (int) (maxHeight * scaledPercent), maxHeight);
                                        level().setBlock(cursor, state.setValue(pollenBlock.heightProperty, newHeight), 2);
                                    }
                                }
                            }
                            if (random.nextFloat() < type.tokenChance) {
                                Optional<TokenType> optionalType = type.whatever.getRandom(random);
                                if (optionalType.isPresent()) {
                                    BlockState tokenState = ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, optionalType.get());
                                    BlockPos tokenPos = blow.above();
                                    BlockState oldState = level().getBlockState(tokenPos);
                                    if (!oldState.is(ModBlocks.SEEDLING) && !oldState.is(ModBlocks.DENSE_SLIME)) {
                                        level().setBlock(tokenPos, tokenState, 3);
                                        if (level().getBlockEntity(tokenPos) instanceof TokenBlockEntity blockEntity)
                                            blockEntity.ownerUUID = Optional.ofNullable(getOwnerReference());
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
    public void readAdditionalSaveData(ValueInput valueInput) {
        super.readAdditionalSaveData(valueInput);
        valueInput.getInt("type").ifPresent(type -> setBeeType(BeeType.values()[type]));
        EntityReference<LivingEntity> entityReference = EntityReference.readWithOldOwnerConversion(valueInput, "owner", level());
        if (entityReference != null) entityData.set(DATA_OWNERUUID_ID, Optional.of(entityReference));
        else entityData.set(DATA_OWNERUUID_ID, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(ValueOutput valueOutput) {
        super.addAdditionalSaveData(valueOutput);
        valueOutput.putInt("type", getBeeType().ordinal());
        EntityReference<LivingEntity> entityReference = getOwnerReference();
        EntityReference.store(entityReference, valueOutput, "owner");
    }

    public BeeType getBeeType() {
        return entityData.get(DATA_TYPE);
    }

    public void setBeeType(BeeType type) {
        entityData.set(DATA_TYPE, type);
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

    @Override
    public @Nullable EntityReference<LivingEntity> getOwnerReference() {
        return entityData.get(DATA_OWNERUUID_ID).orElse(null);
    }

    public void setOwner(@Nullable LivingEntity owner) {
        this.entityData.set(DATA_OWNERUUID_ID, Optional.ofNullable(owner).map(EntityReference::of));
    }

    public void setOwnerReference(@Nullable EntityReference<LivingEntity> owner) {
        this.entityData.set(DATA_OWNERUUID_ID, Optional.ofNullable(owner));
    }
}
