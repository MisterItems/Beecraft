package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.block.entity.custom.DenseSlimeBlockEntity;
import net.beecraft.entity.custom.Sprout;
import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;

import java.util.Set;

public class DenseSlimeBlock extends BaseEntityBlock {
    public static final MapCodec<DenseSlimeBlock> CODEC = simpleCodec(DenseSlimeBlock::new);

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    public DenseSlimeBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        if (level instanceof ServerLevel serverLevel && serverLevel.getBlockEntity(blockPos) instanceof DenseSlimeBlockEntity blockEntity) drops(serverLevel, blockPos, blockState, blockEntity);
        return super.playerWillDestroy(level, blockPos, blockState, player);
    }

    public static void drops(ServerLevel level, BlockPos blockPos, BlockState blockState, DenseSlimeBlockEntity blockEntity) {
        if (blockEntity.owner == null) return;
        Player player = blockEntity.owner.getEntity(level, Player.class);
        if (player == null) return;

        SlimeLayerBlock.HoneyAndWads drops = blockEntity.stored;
        int honey = MathUtils.collapseChance(drops.honey, level.random);

        ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + honey);

        for (Sprout sprout : level.getEntitiesOfClass(Sprout.class, new AABB(blockPos).inflate(8))) {
            sprout.setHealth(sprout.getHealth() - honey);
            sprout.contributors.add(EntityReference.of(player));
        }

        int wads = MathUtils.collapseChance(drops.wads, level.random);
        if (wads > 0) PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(ModItems.SLIME_WAD, wads), player);

        int fruitCount = MathUtils.collapseChance(drops.fruit, level.random);
        int rareFruitCount = MathUtils.collapseChance(drops.rareFruit, level.random);
        boolean anyFruits = fruitCount > 0;
        boolean anyRareFruits = rareFruitCount > 0;
        if (anyFruits || anyRareFruits) {
            Set<String> tags = player.getTags();
            String selectedTag = null;
            for (int i = 1; i <= 20; i++) {
                String tag = String.valueOf(i);
                if (tags.contains(tag)) {
                    selectedTag = tag;
                    break;
                }
            }
            if (selectedTag != null && anyFruits) {
                Item item = PollenBlock.fruitFromTag(selectedTag);
                if (item != null) PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(item, fruitCount), player);
            }
            if (selectedTag != null && anyRareFruits) {
                Item item = PollenBlock.rareFruitFromTag(selectedTag);
                if (item != null) PollenBlock.popPlayerboundResource(level, blockPos, new ItemStack(item, rareFruitCount), player);
            }
        }
    }

    public static SlimeLayerBlock.HoneyAndWads getDrops(ServerLevel level, BlockPos blockPos, DenseSlimeBlockEntity blockEntity) {
        return blockEntity.stored;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DenseSlimeBlockEntity(pos, state);
    }
}
