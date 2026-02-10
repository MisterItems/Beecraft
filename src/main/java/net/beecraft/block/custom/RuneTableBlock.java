package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.menu.RuneTableMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RuneTableBlock extends Block {
    public static final MapCodec<RuneTableBlock> CODEC = simpleCodec(RuneTableBlock::new);
    public static final VoxelShape SHAPE = RuneTableBlock.box(1, 0, 1, 15, 13, 15);

    @Override
    public MapCodec<RuneTableBlock> codec() {
        return CODEC;
    }

    public RuneTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide())
            player.openMenu(new SimpleMenuProvider((i, inventory, player1) -> new RuneTableMenu(i, inventory), Component.literal("Rune Table")));
        return InteractionResult.SUCCESS;
    }
}