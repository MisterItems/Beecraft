package net.beecraft.block.entity.custom;

import com.mojang.logging.LogUtils;
import net.beecraft.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public class ToolForceFieldBlockEntity extends BlockEntity {
    @Nullable
    private Holder<Item> tool = null;

    public ToolForceFieldBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TOOL_FORCE_FIELD, pos, blockState);
    }

    public ToolForceFieldBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Nullable
    public Holder<Item> getTool() {
        return tool;
    }

    public void setTool(Holder<Item> tool) {
        this.tool = tool;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (tool != null) output.store("tool", Item.CODEC, tool);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.read("tool", Item.CODEC).ifPresent(value -> tool = value);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveSynched(tag);
        return tag;
    }

    private static final Logger LOGGER = LogUtils.getLogger();

    public void saveSynched(CompoundTag tag) {
        if (tool != null) try (ProblemReporter.ScopedCollector scopedCollector = new ProblemReporter.ScopedCollector(LOGGER)) {
            new TagValueOutput(scopedCollector.forChild(problemPath()), NbtOps.INSTANCE, tag).store("tool", Item.CODEC, tool);
        }
    }
}
