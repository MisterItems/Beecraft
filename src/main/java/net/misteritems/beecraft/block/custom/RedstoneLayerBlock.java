package net.misteritems.beecraft.block.custom;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.particle.ModParticles;

public class RedstoneLayerBlock extends Block {
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 1, 4);

    public RedstoneLayerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, 1));
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (player.getMainHandItem().is(ModItems.REDSTONE_DOOHICKEY)) {
            TokenBlock.redstoneLayerBreakPollen(level, player, pos);

            if (state.getValue(TYPE) == 2 || state.getValue(TYPE) == 4) {
                TokenBlock.redstoneLayerBreakPollen(level, player, pos);
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        super.tick(state, level, pos, random);
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (state.getValue(TYPE) == 1 || state.getValue(TYPE) == 3)
            level.addParticle(ModParticles.REDSTONE, pos.getX() + 0.5, pos.getY() - 2, pos.getZ() + 0.5, 0.0, 0.0, 0.0);
        if (state.getValue(TYPE) == 2 || state.getValue(TYPE) == 4)
            level.addParticle(ModParticles.ELECTRIC, pos.getX() + 0.5, pos.getY() - 2, pos.getZ() + 0.5, 0.0, 0.0, 0.0);
        if (level instanceof ServerLevel serverLevel)
            serverLevel.sendParticles(ModParticles.REDSTONE,
                    pos.getX(), pos.getY(), pos.getZ(),
                    1, 0, 0.3, 0, 1);
    }
}
