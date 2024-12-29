package net.misteritems.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.misteritems.beecraft.entity.BeeType;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import org.jetbrains.annotations.NotNull;

public class BeeForceFieldBlock extends Block {
    public static final MapCodec<BeeForceFieldBlock> CODEC = simpleCodec(BeeForceFieldBlock::new);

    public static final IntegerProperty BEES_REQUIRED = IntegerProperty.create("bees_required", 1, 12);

    @NotNull
    @Override
    public MapCodec<BeeForceFieldBlock> codec() {
        return CODEC;
    }

    public BeeForceFieldBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(BEES_REQUIRED, 1));
    }

    @NotNull
    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int required = state.getValue(BEES_REQUIRED);
        if (context instanceof EntityCollisionContext entityCollisionContext) {
            Entity entity = entityCollisionContext.getEntity();
            if (entity instanceof ModPlayer modPlayer) {
                int i = 0;
                for (ItemStack item : modPlayer.beecraft$getBees().items) {
                    BeeType type = BeeType.BY_ICON.get(item.getItem());
                    if (type != null && !type.ignoreCount) i++;
                }
                if (i >= required) return Shapes.empty();
            }
        }
        return Shapes.block();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BEES_REQUIRED);
    }

    @NotNull
    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return collisionContext.isHoldingItem(ModItems.BEE_FORCE_FIELD) || collisionContext.isHoldingItem(Items.DEBUG_STICK) ? Shapes.block() : Shapes.empty();
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState blockState) {
        return blockState.getFluidState().isEmpty();
    }

    @NotNull
    @Override
    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected float getShadeBrightness(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return 1.0F;
    }
}