package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.block.entity.custom.ToolForceFieldBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class ToolForceFieldBlock extends BaseEntityBlock {
    public static final MapCodec<ToolForceFieldBlock> CODEC = simpleCodec(ToolForceFieldBlock::new);

    @Override
    public MapCodec<ToolForceFieldBlock> codec() {
        return CODEC;
    }

    public ToolForceFieldBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (context instanceof EntityCollisionContext entityContext) {
            if (level.getBlockEntity(pos) instanceof ToolForceFieldBlockEntity blockEntity) {
                Set<Holder<Item>> tools = blockEntity.getTools();
                if (tools.isEmpty() || tools.stream().anyMatch(tool -> entityContext.isHoldingItem(tool.value()))) return Shapes.empty();
            }
        }
        return Shapes.block();
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (player.getAbilities().instabuild && hand == InteractionHand.MAIN_HAND && !stack.isEmpty() && level.getBlockEntity(pos) instanceof ToolForceFieldBlockEntity blockEntity) {
            if (!level.isClientSide()) {
                blockEntity.addTool(stack.getItemHolder());
                player.displayClientMessage(Component.literal("Contents:"), false);
                for (Holder<Item> tool : blockEntity.getTools())
                    player.displayClientMessage(tool.value().getName(), false);
            }
            return InteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext context) {
        return context instanceof EntityCollisionContext entityContext && entityContext.getEntity() instanceof Player player && player.getAbilities().instabuild ? Shapes.block() : Shapes.empty();
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState blockState) {
        return blockState.getFluidState().isEmpty();
    }

    @Override
    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected float getShadeBrightness(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return 1.0F;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ToolForceFieldBlockEntity(pos, state);
    }
}