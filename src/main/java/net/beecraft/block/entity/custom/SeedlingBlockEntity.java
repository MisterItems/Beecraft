package net.beecraft.block.entity.custom;

import net.beecraft.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class SeedlingBlockEntity extends BlockEntity {
    public long disappearTime = Long.MIN_VALUE;

    public SeedlingBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.SEEDLING, pos, blockState);
    }

    public SeedlingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, SeedlingBlockEntity blockEntity) {
        long gameTime = level.getGameTime();
        if (!level.isClientSide()) {
            if (blockEntity.disappearTime == Long.MIN_VALUE) {
                blockEntity.disappearTime = gameTime + 200;
                blockEntity.setChanged();
                level.sendBlockUpdated(pos, state, state, 3);
            } else if (gameTime >= blockEntity.disappearTime) level.removeBlock(pos, false);
        } else {
            long timer = blockEntity.disappearTime - gameTime;
            if (timer <= 100)
                level.addParticle(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, (level.random.nextFloat() - 0.5F) * 0.1F, 0.1, (level.random.nextFloat() - 0.5F) * 0.1F);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putLong("disappear_time", disappearTime);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.getLong("disappear_time").ifPresent(value -> disappearTime = value);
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

    public void saveSynched(CompoundTag tag) {
        tag.putLong("disappear_time", disappearTime);
    }
}
