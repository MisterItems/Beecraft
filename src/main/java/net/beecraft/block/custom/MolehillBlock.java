package net.beecraft.block.custom;

import net.beecraft.block.MolehillStage;
import net.beecraft.entity.ModEntities;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MolehillBlock extends Block {
    public static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 5, 15);
    public static final EnumProperty<MoleType> TYPE = EnumProperty.create("type", MoleType.class);
    public static final EnumProperty<MolehillStage> STAGE = EnumProperty.create("stage", MolehillStage.class);

    public MolehillBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, MoleType.GRASSLANDS).setValue(STAGE, MolehillStage.FRESH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE, STAGE);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level instanceof ServerLevel serverLevel && !player.getAbilities().instabuild)
            ModEntities.MOLE.spawn(serverLevel, mole -> {
                mole.setMoleType(state.getValueOrElse(TYPE, MoleType.GRASSLANDS));
                mole.owner = EntityReference.of(player);
            }, pos, EntitySpawnReason.SPAWNER, false, false);
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (level.getDayTime() % 24000L >= 23800L && state.getValue(STAGE) == MolehillStage.DISAPPEARING)
            level.addParticle(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, (level.random.nextFloat() - 0.5F) * 0.1F, 0.1, (level.random.nextFloat() - 0.5F) * 0.1F);
    }

    public static ItemStack itemStack(ItemStack itemStack, MoleType type) {
        if (type == MoleType.GRASSLANDS) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type));
        return itemStack;
    }
}
