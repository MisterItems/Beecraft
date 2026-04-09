package net.beecraft.block.custom;

import net.beecraft.block.RedstoneType;
import net.beecraft.block.TokenType;
import net.beecraft.item.ModItems;
import net.beecraft.particle.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class RedstoneLayerBlock extends TransparentBlock {
    public static final EnumProperty<RedstoneType> TYPE = EnumProperty.create("type", RedstoneType.class);
    public static final BooleanProperty CRYSTALLIZED = BooleanProperty.create("crystallized");

    public RedstoneLayerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, RedstoneType.REDSTONE).setValue(CRYSTALLIZED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE, CRYSTALLIZED);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        ItemStack handItem = player.getMainHandItem();
        if (handItem.is(ModItems.REDSTONE_DOOHICKEY)) {
            RedstoneType type = state.getValue(TYPE);
            int count = switch (type) {
                case REDSTONE -> 1;
                case ELECTRIC -> 2;
                case PLASMA -> 3;
            };
            for (int i = 0; i < count; i++) TokenType.redstoneLayerBreakPollenDoohickey(level, player, pos);
        } else if (handItem.is(ModItems.REDSTONE_THINGAMAJIG)) {
            RedstoneType type = state.getValue(TYPE);
            int count = switch (type) {
                case REDSTONE -> 1;
                case ELECTRIC -> 2;
                case PLASMA -> 3;
            };
            for (int i = 0; i < count; i++) TokenType.redstoneLayerBreakPollenThingamajig(level, player, pos);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.tick(state, level, pos, random);
        level.removeBlock(pos, false);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        RedstoneType type = state.getValue(TYPE);
        level.addParticle(switch (type) {
            case REDSTONE -> ModParticles.REDSTONE;
            case ELECTRIC -> ModParticles.ELECTRIC;
            case PLASMA -> ModParticles.PLASMA;
        }, pos.getX() + 0.5, pos.getY() - 2, pos.getZ() + 0.5, 0.0, 0.0, 0.0);
    }

    public static ItemStack itemStack(ItemStack itemStack, RedstoneType type, boolean crystallized) {
        if (type == RedstoneType.REDSTONE && !crystallized) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type).with(CRYSTALLIZED, crystallized));
        return itemStack;
    }
}
