package net.misteritems.beecraft.block.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.misteritems.beecraft.block.entity.ModBlockEntities;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class TokenBlockEntity extends BlockEntity implements OwnableEntity {
    public UUID ownerUUID = null;
    public long disappearTime = Long.MIN_VALUE;

    public TokenBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TOKEN, pos, blockState);
    }

    public TokenBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, TokenBlockEntity blockEntity) {
        long gameTime = level.getGameTime();
        if (!level.isClientSide) {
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
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        saveSynched(tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("disappear_time")) disappearTime = tag.getLong("disappear_time");
        if (tag.contains("owner")) ownerUUID = tag.getUUID("owner");
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @NotNull
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveSynched(tag);
        return tag;
    }

    public void saveSynched(CompoundTag tag) {
        tag.putLong("disappear_time", disappearTime);
        if (getOwnerUUID() != null) tag.putUUID("owner", getOwnerUUID());
    }

    @Nullable
    @Override
    public UUID getOwnerUUID() {
        return ownerUUID;
    }

    @Override
    public EntityGetter level() {
        return getLevel();
    }
}
