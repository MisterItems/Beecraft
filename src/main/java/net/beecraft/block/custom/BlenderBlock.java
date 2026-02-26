package net.beecraft.block.custom;

import com.mojang.math.OctahedralGroup;
import com.mojang.serialization.MapCodec;
import net.beecraft.block.BlenderPart;
import net.beecraft.menu.BlenderMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class BlenderBlock extends Block {
    private static final Component CONTAINER_TITLE = Component.translatable("beecraft.container.blender");
    public static final MapCodec<BlenderBlock> CODEC = simpleCodec(BlenderBlock::new);
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final EnumProperty<BlenderPart> PART = EnumProperty.create("part", BlenderPart.class);
    public static final EnumMap<Direction, VoxelShape> BOTTOM_SHAPES;
    public static final EnumMap<Direction, VoxelShape> SIDE_SHAPES;
    public static final VoxelShape BOTTOM;
    public static final VoxelShape SIDE;

    static {
        BOTTOM = Block.box(0, 0, 0, 16, 15, 16);
        SIDE = Block.box(8, 0, 3, 16, 7.5f, 12);

        List<Direction> values = BlockStateProperties.HORIZONTAL_FACING.getPossibleValues();
        BOTTOM_SHAPES = new EnumMap<>(Direction.class);
        SIDE_SHAPES = new EnumMap<>(Direction.class);

        Map<Direction, VoxelShape> bottomRotated = Shapes.rotateHorizontal(BOTTOM, OctahedralGroup.IDENTITY);
        Map<Direction, VoxelShape> sideRotated = Shapes.rotateHorizontal(SIDE, OctahedralGroup.IDENTITY);
        for (Direction direction : values) {
            BOTTOM_SHAPES.put(direction, bottomRotated.get(direction));
            SIDE_SHAPES.put(direction, sideRotated.get(direction));
        }
    }

    @Override
    public MapCodec<BlenderBlock> codec() {
        return CODEC;
    }

    public BlenderBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(PART, BlenderPart.BOTTOM));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING, PART);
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
        return switch (state.getValue(PART)) {
            case BOTTOM -> BOTTOM_SHAPES.get(state.getValue(FACING));
            case SIDE -> SIDE_SHAPES.get(state.getValue(FACING));
        };
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) player.openMenu(state.getMenuProvider(level, pos));
        return InteractionResult.SUCCESS;
    }

    @Override
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        return new SimpleMenuProvider((i, inventory, player) -> new BlenderMenu(i, inventory, ContainerLevelAccess.create(level, pos)), CONTAINER_TITLE);
    }


    @Override
    protected boolean propagatesSkylightDown(BlockState state) {
        return true;
    }

    public static ItemStack itemStack(ItemStack itemStack, BlenderPart part) {
        if (part == BlenderPart.BOTTOM) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(PART, part));
        return itemStack;
    }
}