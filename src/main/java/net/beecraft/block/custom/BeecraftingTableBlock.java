package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.block.entity.custom.BeecraftingTableBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class BeecraftingTableBlock extends BaseEntityBlock {
    public static final MapCodec<BeecraftingTableBlock> CODEC = simpleCodec(BeecraftingTableBlock::new);

    @Override
    public MapCodec<BeecraftingTableBlock> codec() {
        return CODEC;
    }

    public BeecraftingTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                //TODO: OOOOOOH YEAAAH LETS GOOOOO
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BeecraftingTableBlockEntity(pos, state);
    }
}