package net.misteritems.beecraft.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.item.ModItems;
import org.jetbrains.annotations.NotNull;

public class SeedlingBlock extends Block {
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 1, 16);
    public static final IntegerProperty CHANCE = IntegerProperty.create("chance", 0, 15);

    public SeedlingBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, 1));
        registerDefaultState(stateDefinition.any().setValue(CHANCE, 15));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE);
        builder.add(CHANCE);
    }

    @Override
    @NotNull
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (state.getValue(TYPE) == 1) drops(level, pos, ModItems.OAK_APPLE);
        else if (state.getValue(TYPE) == 2) drops(level, pos, ModItems.APRICOT);
        else if (state.getValue(TYPE) == 3) drops(level, pos, ModItems.ELDERBERRIES);
        else if (state.getValue(TYPE) == 4) drops(level, pos, ModItems.GRAPES);
        else if (state.getValue(TYPE) == 5) drops(level, pos, ModItems.OLIVE);
        else if (state.getValue(TYPE) == 6) drops(level, pos, ModItems.FIG);
        else if (state.getValue(TYPE) == 7) drops(level, pos, ModItems.BANANA);
        else if (state.getValue(TYPE) == 8) drops(level, pos, ModItems.CHERRIES);
        else if (state.getValue(TYPE) == 9) drops(level, pos, ModItems.AVOCADO);
        else if (state.getValue(TYPE) == 10) drops(level, pos, ModItems.RAISINS);
        else if (state.getValue(TYPE) == 11) drops(level, pos, ModItems.SQUASH);
        else if (state.getValue(TYPE) == 12) drops(level, pos, ModItems.GUAVA);
        else if (state.getValue(TYPE) == 13) drops(level, pos, ModItems.MULTI_HYPHAE);
        else if (state.getValue(TYPE) == 14) drops(level, pos, ModItems.PEAR);
        else if (state.getValue(TYPE) == 15) drops(level, pos, ModItems.PLUM);
        else if (state.getValue(TYPE) == 16) drops(level, pos, ModItems.BEANS);

        int chance = state.getValue(CHANCE);
        if (player instanceof ServerPlayer serverPlayer) {
            if (chance >= level.getRandom().nextIntBetweenInclusive(1, 10)) {
                for (int i = 0; i <= 5; i++) {
                    BlockPos newPos = pos.mutable().setX(pos.getX() + level.getRandom().nextIntBetweenInclusive(-2, 2)).setZ(pos.getZ() + level.getRandom().nextIntBetweenInclusive(-2, 2)).below();
                    BlockState newState = level.getBlockState(newPos);
                    if (newState.is(ModBlocks.POLLEN)) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SHEEP_SHEAR), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.7F, (1F + (chance * 0.05F)), level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        level.setBlock(newPos.above(), ModBlocks.SEEDLING.defaultBlockState().setValue(CHANCE, chance - 1).setValue(TYPE, state.getValue(TYPE)), Block.UPDATE_ALL);
                        return super.playerWillDestroy(level, pos, state, player);
                    }
                    ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIREWORK_ROCKET_LARGE_BLAST), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1F, level.random.nextLong());
                    serverPlayer.connection.send(soundPacket);
                }
            }
            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIREWORK_ROCKET_LARGE_BLAST), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1F, level.random.nextLong());
            serverPlayer.connection.send(soundPacket);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    private static void drops(Level level, BlockPos pos, Item item) {
        if (sproutMatterDrop(level))
            popResource(level, pos, new ItemStack(ModItems.SPROUT_MATTER, 1));
        popResource(level, pos, new ItemStack(ModItems.SLIME_WAD, 4));
        popResource(level, pos, new ItemStack(item, 12));
    }

    private static boolean sproutMatterDrop(Level level) {
        return level.getRandom().nextFloat() <= 0.15F;
    }

}
