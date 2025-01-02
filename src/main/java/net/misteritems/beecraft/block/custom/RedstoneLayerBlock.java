package net.misteritems.beecraft.block.custom;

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
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.misteritems.beecraft.block.RedstoneType;
import net.misteritems.beecraft.block.TokenType;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.particle.ModParticles;
import org.jetbrains.annotations.NotNull;

public class RedstoneLayerBlock extends TransparentBlock {
    public static final EnumProperty<RedstoneType> TYPE = EnumProperty.create("type", RedstoneType.class);

    public RedstoneLayerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, RedstoneType.REDSTONE));
    }

    @NotNull
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (player.getMainHandItem().is(ModItems.REDSTONE_DOOHICKEY)) {
            TokenType.redstoneLayerBreakPollenDoohickey(level, player, pos);
            RedstoneType type = state.getValue(TYPE);
            if (type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC)
                TokenType.redstoneLayerBreakPollenDoohickey(level, player, pos);
        }
        if (player.getMainHandItem().is(ModItems.REDSTONE_THINGAMAJIG)) {
            TokenType.redstoneLayerBreakPollenThingamajig(level, player, pos);
            RedstoneType type = state.getValue(TYPE);
            if (type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC)
                TokenType.redstoneLayerBreakPollenThingamajig(level, player, pos);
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
        super.tick(state, level, pos, random);
        level.removeBlock(pos, false);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        RedstoneType type = state.getValue(TYPE);
        if (type == RedstoneType.REDSTONE || type == RedstoneType.CRYSTAL_REDSTONE)
            level.addParticle(ModParticles.REDSTONE, pos.getX() + 0.5, pos.getY() - 2, pos.getZ() + 0.5, 0.0, 0.0, 0.0);
        if (type == RedstoneType.ELECTRIC || type == RedstoneType.CRYSTALLIZED_ELECTRIC)
            level.addParticle(ModParticles.ELECTRIC, pos.getX() + 0.5, pos.getY() - 2, pos.getZ() + 0.5, 0.0, 0.0, 0.0);
        if (level instanceof ServerLevel serverLevel)
            serverLevel.sendParticles(ModParticles.REDSTONE,
                    pos.getX(), pos.getY(), pos.getZ(),
                    1, 0, 0.3, 0, 1);
    }

    public static ItemStack itemStack(ItemStack itemStack, RedstoneType type) {
        if (type == RedstoneType.REDSTONE) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type));
        return itemStack;
    }
}
