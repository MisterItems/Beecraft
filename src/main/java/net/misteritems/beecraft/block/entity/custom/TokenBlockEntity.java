package net.misteritems.beecraft.block.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.misteritems.beecraft.block.entity.ModBlockEntities;

public class TokenBlockEntity extends BlockEntity {
    public TokenBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TOKEN, pos, blockState);
    }

    public TokenBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }
}
