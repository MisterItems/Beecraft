package net.beecraft.block.entity.custom;

import net.beecraft.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class RuneTableBlockEntity extends BlockEntity {
    public RuneTableBlockEntity(BlockPos pos, BlockState blockState) {
        this(ModBlockEntities.RUNE_TABLE, pos, blockState);
    }

    public RuneTableBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }
}
