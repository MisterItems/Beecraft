package net.beecraft.block.entity.custom;

import net.beecraft.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class BeecraftingTableBlockEntity extends BlockEntity {
    public BeecraftingTableBlockEntity(BlockPos pos, BlockState blockState) {
        this(ModBlockEntities.BEECRAFTING_TABLE, pos, blockState);
    }

    public BeecraftingTableBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }
}
