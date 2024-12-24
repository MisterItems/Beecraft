package net.misteritems.beecraft.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.misteritems.beecraft.particle.ModParticles;
import org.jetbrains.annotations.NotNull;

public class AtomicLayerBlock extends TransparentBlock {
    public AtomicLayerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any());
    }

    @NotNull
    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext context) {
        return context instanceof EntityCollisionContext entityContext && entityContext.getEntity() instanceof Player player && player.getAbilities().instabuild ? Shapes.block() : Shapes.empty();
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        super.tick(state, level, pos, random);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        int x = pos.getX();
        int z = pos.getZ();
        float y = pos.getY() - 0.75F;
        for (int i = 0; i <= 10; i++) {
            double randX = (random.nextFloat() - 0.5);
            double randZ = (random.nextFloat() - 0.5);
            level.addParticle(ModParticles.RADIOACTIVE, x + randX + 0.5, y, z + randZ + 0.5, 0.0, 0.0, 0.0);
        }
    }
}
