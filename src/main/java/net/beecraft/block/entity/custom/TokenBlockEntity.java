package net.beecraft.block.entity.custom;

import com.mojang.logging.LogUtils;
import net.beecraft.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.util.Optional;

public class TokenBlockEntity extends BlockEntity implements OwnableEntity {
    public Optional<EntityReference<LivingEntity>> ownerUUID = Optional.empty();
    public long disappearTime = Long.MIN_VALUE;

    public TokenBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TOKEN, pos, blockState);
    }

    public TokenBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, TokenBlockEntity blockEntity) {
        long gameTime = level.getGameTime();
        if (!level.isClientSide()) {
            if (blockEntity.disappearTime == Long.MIN_VALUE) {
                blockEntity.disappearTime = gameTime + 1200;
                blockEntity.setChanged();
                level.sendBlockUpdated(pos, state, state, 3);
            } else if (gameTime >= blockEntity.disappearTime) level.removeBlock(pos, false);
        } else {
            long timer = blockEntity.disappearTime - gameTime;
            if (timer <= 200)
                level.addParticle(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, (level.random.nextFloat() - 0.5F) * 0.1F, 0.1, (level.random.nextFloat() - 0.5F) * 0.1F);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putLong("disappear_time", disappearTime);
        EntityReference.store(getOwnerReference(), output, "owner");
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.getLong("disappear_time").ifPresent(value -> disappearTime = value);
        EntityReference<LivingEntity> entityReference = EntityReference.readWithOldOwnerConversion(input, "owner", level());
        if (entityReference != null) ownerUUID = Optional.of(entityReference);
        else ownerUUID = Optional.empty();
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveSynched(tag);
        return tag;
    }

    private static final Logger LOGGER = LogUtils.getLogger();

    public void saveSynched(CompoundTag tag) {
        tag.putLong("disappear_time", disappearTime);
        try (ProblemReporter.ScopedCollector scopedCollector = new ProblemReporter.ScopedCollector(LOGGER)) {
            if (ownerUUID.isPresent()) EntityReference.store(getOwnerReference(), new TagValueOutput(scopedCollector.forChild(problemPath()), NbtOps.INSTANCE, tag), "owner");
        }
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getOwnerReference() {
        return ownerUUID.orElse(null);
    }

    @Override
    public Level level() {
        return getLevel();
    }
}
