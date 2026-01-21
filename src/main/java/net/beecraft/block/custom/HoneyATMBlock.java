package net.beecraft.block.custom;

import com.mojang.math.OctahedralGroup;
import com.mojang.serialization.MapCodec;
import net.beecraft.menu.HoneyAtmMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class HoneyATMBlock extends Block {
    public static final MapCodec<HoneyATMBlock> CODEC = simpleCodec(HoneyATMBlock::new);
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final EnumProperty<Half> HALF = BlockStateProperties.HALF;
    public static final EnumMap<Direction, VoxelShape> TAP_SHAPES;
    public static final EnumMap<Direction, VoxelShape> SLOT_SHAPES;
    public static final VoxelShape TAP;
    public static final VoxelShape SLOT;

    static {
        VoxelShape tap = Shapes.empty();
        tap = Shapes.join(tap, Shapes.box(0, 0, 0.875, 1, 1, 1), BooleanOp.OR);
        tap = Shapes.join(tap, Shapes.box(0.375, 0.375, 0.375, 0.625, 0.625, 0.875), BooleanOp.OR);
        tap = Shapes.join(tap, Shapes.box(0.34375, 0.25, 0.34375, 0.65625, 0.375, 0.65625), BooleanOp.OR);
        TAP = tap;

        SLOT = Shapes.box(0, 0, 0.875, 1, 1, 1);

        List<Direction> values = BlockStateProperties.HORIZONTAL_FACING.getPossibleValues();
        TAP_SHAPES = new EnumMap<>(Direction.class);
        SLOT_SHAPES = new EnumMap<>(Direction.class);
        Map<Direction, VoxelShape> tapRotated = Shapes.rotateHorizontal(TAP, OctahedralGroup.IDENTITY);
        Map<Direction, VoxelShape> slotRotated = Shapes.rotateHorizontal(SLOT, OctahedralGroup.IDENTITY);
        for (Direction direction : values) {
            TAP_SHAPES.put(direction, tapRotated.get(direction));
            SLOT_SHAPES.put(direction, slotRotated.get(direction));
        }
    }

    @Override
    public MapCodec<HoneyATMBlock> codec() {
        return CODEC;
    }

    public HoneyATMBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(HALF, Half.BOTTOM));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING, HALF);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction clickedFace = context.getClickedFace();
        return defaultBlockState().setValue(FACING, clickedFace.getAxis() != Direction.Axis.Y ? clickedFace : context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(HALF)) {
            case BOTTOM -> TAP_SHAPES.get(state.getValue(FACING));
            case TOP -> SLOT_SHAPES.get(state.getValue(FACING));
        };
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide())
            player.openMenu(new SimpleMenuProvider((i, inventory, player1) -> new HoneyAtmMenu(i, inventory), Component.literal("Honey ATM")));
        return InteractionResult.SUCCESS;
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state) {
        return true;
    }

    public static ItemStack itemStack(ItemStack itemStack, Half half) {
        if (half == Half.BOTTOM) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(HALF, half));
        return itemStack;
    }
}