package net.beecraft.block.entity.custom;

import net.beecraft.block.custom.SlimeLayerBlock;
import net.beecraft.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

public class DenseSlimeBlockEntity extends BlockEntity {
    @Nullable
    public EntityReference<Player> owner = null;
    public final SlimeLayerBlock.HoneyAndWads stored = new SlimeLayerBlock.HoneyAndWads(0, 0, 0, 0);

    public DenseSlimeBlockEntity(BlockPos pos, BlockState blockState) {
        this(ModBlockEntities.DENSE_SLIME, pos, blockState);
    }

    public DenseSlimeBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (owner != null) output.store("owner", EntityReference.codec(), owner);
        output.store("stored", SlimeLayerBlock.HoneyAndWads.CODEC, stored);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.read("stored", SlimeLayerBlock.HoneyAndWads.CODEC).ifPresent(value -> {
            stored.honey = value.honey;
            stored.wads = value.wads;
            stored.fruit = value.fruit;
            stored.rareFruit = value.rareFruit;
        });
        input.read("owner", EntityReference.<Player>codec()).ifPresent(value -> owner = value);
    }
}
