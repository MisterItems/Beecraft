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
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.item.ModItems;
import org.jetbrains.annotations.NotNull;

public class SeedlingBlock extends Block {
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 1, 16);
    public static final IntegerProperty CHANCE = IntegerProperty.create("chance", 1, 15);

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
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        level.setBlock(pos, state, 3);
    }

    @Override
    @NotNull
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        int bonus = 0;
        if (player.hasEffect(ModMobEffects.DASTARDLY_DAIQUIRI))
            bonus += 6;
        for (ItemStack armorStack : player.getArmorAndBodyArmorSlots()) {
            if (armorStack.is(ModItems.POLLEN_LEGGINGS))
                bonus += 4;
            if (armorStack.is(ModItems.GOLDEN_HONEY_LEGGINGS))
                bonus += 8;
            if (armorStack.is(ModItems.PLATINUM_HONEY_LEGGINGS))
                bonus += 12;
        }

        if (state.getValue(TYPE) == 1) drops(level, pos, ModItems.OAK_APPLE, bonus);
        else if (state.getValue(TYPE) == 2) drops(level, pos, ModItems.APRICOT, bonus);
        else if (state.getValue(TYPE) == 3) drops(level, pos, ModItems.ELDERBERRIES, bonus);
        else if (state.getValue(TYPE) == 4) drops(level, pos, ModItems.GRAPES, bonus);
        else if (state.getValue(TYPE) == 5) drops(level, pos, ModItems.OLIVE, bonus);
        else if (state.getValue(TYPE) == 6) drops(level, pos, ModItems.FIG, bonus);
        else if (state.getValue(TYPE) == 7) drops(level, pos, ModItems.BANANA, bonus);
        else if (state.getValue(TYPE) == 8) drops(level, pos, ModItems.CHERRIES, bonus);
        else if (state.getValue(TYPE) == 9) drops(level, pos, ModItems.AVOCADO, bonus);
        else if (state.getValue(TYPE) == 10) drops(level, pos, ModItems.RAISINS, bonus);
        else if (state.getValue(TYPE) == 11) drops(level, pos, ModItems.SQUASH, bonus);
        else if (state.getValue(TYPE) == 12) drops(level, pos, ModItems.GUAVA, bonus);
        else if (state.getValue(TYPE) == 13) drops(level, pos, ModItems.MULTI_HYPHAE, bonus);
        else if (state.getValue(TYPE) == 14) drops(level, pos, ModItems.PEAR, bonus);
        else if (state.getValue(TYPE) == 15) drops(level, pos, ModItems.PLUM, bonus);
        else if (state.getValue(TYPE) == 16) drops(level, pos, ModItems.BEANS, bonus);

        int chance = state.getValue(CHANCE);
        if (player instanceof ServerPlayer serverPlayer) {
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            if (chance >= level.getRandom().nextIntBetweenInclusive(1, 10)) {
                for (int i = 0; i <= 10; i++) {
                    BlockPos newPos = pos.mutable().setX(pos.getX() + level.getRandom().nextIntBetweenInclusive(-2, 2)).setZ(pos.getZ() + level.getRandom().nextIntBetweenInclusive(-2, 2)).below();
                    BlockState newState = level.getBlockState(newPos);
                    if (newState.is(ModBlocks.POLLEN)) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SHEEP_SHEAR), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.7F, (1F + (chance * 0.05F)), level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        level.setBlock(newPos.above(), ModBlocks.SEEDLING.defaultBlockState().setValue(CHANCE, chance - 1).setValue(TYPE, state.getValue(TYPE)), Block.UPDATE_ALL);
                        return super.playerWillDestroy(level, pos, state, player);
                    }
                }
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIREWORK_ROCKET_LARGE_BLAST), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1F, level.random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }
            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIREWORK_ROCKET_LARGE_BLAST), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1F, level.random.nextLong());
            serverPlayer.connection.send(soundPacket);
        }
        return level.getBlockState(pos);
    }

    private static void drops(Level level, BlockPos pos, Item item, int bonus) {
        if (sproutMatterDrop(level))
            popResource(level, pos, new ItemStack(ModItems.SPROUT_MATTER, 1));
        popResource(level, pos, new ItemStack(ModItems.SLIME_WAD, (int) (3 + (bonus * 0.5))));
        popResource(level, pos, new ItemStack(item, 8 + bonus));
    }

    private static boolean sproutMatterDrop(Level level) {
        return level.getRandom().nextFloat() <= 0.15F;
    }

}
