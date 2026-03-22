package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.block.entity.custom.SeedlingBlockEntity;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.Nullable;

public class SeedlingBlock extends BaseEntityBlock {
    public static final MapCodec<SeedlingBlock> CODEC = simpleCodec(SeedlingBlock::new);
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 1, 20);
    public static final IntegerProperty CHANCE = IntegerProperty.create("chance", 1, 15);

    public SeedlingBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, 1));
        registerDefaultState(stateDefinition.any().setValue(CHANCE, 15));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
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
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        AttributeMap attributes = player.getAttributes();
        RandomSource random = level.getRandom();

        float bonus = (float) attributes.getValue(ModAttributes.SEEDLING_BONUS);

        int collapsedBonus = MathUtils.collapseChance(bonus, random);
        int type = state.getValue(TYPE);
        switch (type) {
            case 1 -> drops(level, pos, ModItems.OAK_APPLE, ModItems.POMEGRANATE, collapsedBonus, player);
            case 2 -> drops(level, pos, ModItems.APRICOT, ModItems.POMEGRANATE, collapsedBonus, player);
            case 3 -> drops(level, pos, ModItems.ELDERBERRIES, ModItems.POMEGRANATE, collapsedBonus, player);
            case 4 -> drops(level, pos, ModItems.GRAPES, ModItems.PAPAYA, collapsedBonus, player);
            case 5 -> drops(level, pos, ModItems.OLIVE, ModItems.PAPAYA, collapsedBonus, player);
            case 6 -> drops(level, pos, ModItems.FIG, ModItems.PAPAYA, collapsedBonus, player);
            case 7 -> drops(level, pos, ModItems.BANANA, ModItems.DRAGONFRUIT, collapsedBonus, player);
            case 8 -> drops(level, pos, ModItems.CHERRIES, ModItems.DRAGONFRUIT, collapsedBonus, player);
            case 9 -> drops(level, pos, ModItems.AVOCADO, ModItems.DRAGONFRUIT, collapsedBonus, player);
            case 10 -> drops(level, pos, ModItems.RAISINS, ModItems.STARFRUIT, collapsedBonus, player);
            case 11 -> drops(level, pos, ModItems.SQUASH, ModItems.STARFRUIT, collapsedBonus, player);
            case 12 -> drops(level, pos, ModItems.GUAVA, ModItems.STARFRUIT, collapsedBonus, player);
            case 13 -> drops(level, pos, ModItems.MULTI_HYPHAE, ModItems.STARFRUIT, collapsedBonus, player);
            case 14 -> drops(level, pos, ModItems.PEAR, ModItems.DURIAN, collapsedBonus, player);
            case 15 -> drops(level, pos, ModItems.PLUM, ModItems.RAMBUTAN, collapsedBonus, player);
            case 16 -> drops(level, pos, ModItems.BEANS, ModItems.RAMBUTAN, collapsedBonus, player);
            case 17 -> drops(level, pos, ModItems.PICKLE, ModItems.RAMBUTAN, collapsedBonus, player);
            case 18 -> drops(level, pos, ModItems.AUBERGINE, ModItems.RAMBUTAN, collapsedBonus, player);
            case 19 -> drops(level, pos, ModItems.CAYENNE_PEPPER, ModItems.DURIAN, collapsedBonus, player);
            case 20 -> drops(level, pos, ModItems.HABANERO_PEPPER, ModItems.DURIAN, collapsedBonus, player);
        }

        float dupeSeedlingChance = (float) attributes.getValue(ModAttributes.SEEDLING_DUPE);

        int chance = state.getValue(CHANCE);
        if (player instanceof ServerPlayer serverPlayer) {
            if (MathUtils.collapseChance(dupeSeedlingChance, random) < 1)
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            else {
                ClientboundSoundPacket sound = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BELL_RESONATE), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1F, 2, level.random.nextLong());
                serverPlayer.connection.send(sound);
            }
            if (chance >= level.getRandom().nextIntBetweenInclusive(1, 10)) {
                for (int i = 0; i <= 10; i++) {
                    BlockPos newPos = pos.mutable().setX(pos.getX() + level.getRandom().nextIntBetweenInclusive(-2, 2)).setZ(pos.getZ() + level.getRandom().nextIntBetweenInclusive(-2, 2)).below();
                    BlockState newState = level.getBlockState(newPos);
                    BlockState aboveState = level.getBlockState(newPos.above());
                    if (newState.getBlock() instanceof PollenBlock && aboveState.isAir()) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SHEEP_SHEAR), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.7F, (1F + (chance * 0.05F)), level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);

                        level.setBlock(newPos.above(), ModBlocks.SEEDLING.defaultBlockState().setValue(CHANCE, chance - 1).setValue(TYPE, type), Block.UPDATE_ALL);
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

    private static void drops(Level level, BlockPos pos, Item fruit, Item rareFruit, int bonus, Player player) {
        if (player.getAttributeValue(ModAttributes.FRUIT_CHANCE) >= 0) {
            if (sproutMatterDrop(level))
                popResource(level, pos, new ItemStack(ModItems.SPROUT_MATTER, 1));
            popResource(level, pos, new ItemStack(ModItems.SLIME_WAD, (int) (3 + (bonus * 0.5))));
            popResource(level, pos, new ItemStack(fruit, 6 + bonus));
        }
        ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
        if (belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT) || belt.is(ModItems.VOLTAIC_ELECTRIBELT) || belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT))
            if (level.random.nextFloat() < 0.5F) popResource(level, pos, new ItemStack(rareFruit, 1));
    }

    private static boolean sproutMatterDrop(Level level) {
        return level.getRandom().nextFloat() <= 0.07F;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SeedlingBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return createTickerHelper(blockEntityType, ModBlockEntities.SEEDLING, SeedlingBlockEntity::tick);
    }
}
