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
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.Set;

public class ToolForceFieldBlockEntity extends BlockEntity {
    private final Set<Holder<Item>> tools = new HashSet<>();

    public ToolForceFieldBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TOOL_FORCE_FIELD, pos, blockState);
    }

    public ToolForceFieldBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public Set<Holder<Item>> getTools() {
        return tools;
    }

    public void addTool(Holder<Item> item) {
        tools.add(item);
        setChanged();
        if (level != null) {
            BlockPos pos = getBlockPos();
            BlockState state = getBlockState();
            level.sendBlockUpdated(pos, state, state, 2);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (!tools.isEmpty()) output.store("tools", Item.CODEC.listOf(), tools.stream().toList());
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.read("tools", Item.CODEC.listOf()).ifPresent(value -> {
            tools.clear();
            tools.addAll(value);
        });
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
        if (!tools.isEmpty()) try (ProblemReporter.ScopedCollector scopedCollector = new ProblemReporter.ScopedCollector(LOGGER)) {
            new TagValueOutput(scopedCollector.forChild(problemPath()), NbtOps.INSTANCE, tag).store("tools", Item.CODEC.listOf(), tools.stream().toList());
        }
    }
}
