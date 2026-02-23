package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.block.entity.custom.BeecraftingRecipeBookBlockEntity;
import net.beecraft.menu.BeecraftingRecipeBookMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class BeecraftingRecipeBookBlock extends BaseEntityBlock {
    private static final Component CONTAINER_TITLE = Component.translatable("beecraft.container.beecrafting_recipe_book");
    public static final MapCodec<BeecraftingRecipeBookBlock> CODEC = simpleCodec(BeecraftingRecipeBookBlock::new);

    @Override
    public MapCodec<BeecraftingRecipeBookBlock> codec() {
        return CODEC;
    }

    public BeecraftingRecipeBookBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity) {
                player.openMenu(state.getMenuProvider(level, pos));
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        return new SimpleMenuProvider((i, inventory, player) -> new BeecraftingRecipeBookMenu(i, inventory, ContainerLevelAccess.create(level, pos)), CONTAINER_TITLE);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BeecraftingRecipeBookBlockEntity(pos, state);
    }
}