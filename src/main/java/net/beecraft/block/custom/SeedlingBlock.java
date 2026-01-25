package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.block.entity.custom.SeedlingBlockEntity;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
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
    public static final IntegerProperty TYPE = IntegerProperty.create("type", 1, 16);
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
        int bonus = 0;
        if (player.hasEffect(ModMobEffects.DASTARDLY_DAIQUIRI))
            bonus += 6;
        for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
            if (equipmentSlot.isArmor()) {
                ItemStack armorStack = player.getItemBySlot(equipmentSlot);
                if (armorStack.is(ModItems.POLLEN_LEGGINGS))
                    bonus += 3;
                else if (armorStack.is(ModItems.GOLDEN_HONEY_LEGGINGS))
                    bonus += 6;
                else if (armorStack.is(ModItems.PLATINUM_HONEY_LEGGINGS))
                    bonus += 9;
                else if (armorStack.is(ModItems.PRISMATIC_WAX_LEGGINGS))
                    bonus += 20;
            }
        }

        int type = state.getValue(TYPE);
        switch (type) {
            case 1 -> drops(level, pos, ModItems.OAK_APPLE, bonus);
            case 2 -> drops(level, pos, ModItems.APRICOT, bonus);
            case 3 -> drops(level, pos, ModItems.ELDERBERRIES, bonus);
            case 4 -> drops(level, pos, ModItems.GRAPES, bonus);
            case 5 -> drops(level, pos, ModItems.OLIVE, bonus);
            case 6 -> drops(level, pos, ModItems.FIG, bonus);
            case 7 -> drops(level, pos, ModItems.BANANA, bonus);
            case 8 -> drops(level, pos, ModItems.CHERRIES, bonus);
            case 9 -> drops(level, pos, ModItems.AVOCADO, bonus);
            case 10 -> drops(level, pos, ModItems.RAISINS, bonus);
            case 11 -> drops(level, pos, ModItems.SQUASH, bonus);
            case 12 -> drops(level, pos, ModItems.GUAVA, bonus);
            case 13 -> drops(level, pos, ModItems.MULTI_HYPHAE, bonus);
            case 14 -> drops(level, pos, ModItems.PEAR, bonus);
            case 15 -> drops(level, pos, ModItems.PLUM, bonus);
            case 16 -> drops(level, pos, ModItems.BEANS, bonus);
            case 17 -> drops(level, pos, ModItems.PICKLE, bonus);
            case 18 -> drops(level, pos, ModItems.AUBERGINE, bonus);
        }

        int chance = state.getValue(CHANCE);
        if (player instanceof ServerPlayer serverPlayer) {
            ItemStack belt = ((ModPlayer) player).beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
            if (!(belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT) || belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT) || belt.is(ModItems.VOLTAIC_ELECTRIBELT)) || !(level.getRandom().nextFloat() < 0.03F))
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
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

    private static void drops(Level level, BlockPos pos, Item item, int bonus) {
        if (sproutMatterDrop(level))
            popResource(level, pos, new ItemStack(ModItems.SPROUT_MATTER, 1));
        popResource(level, pos, new ItemStack(ModItems.SLIME_WAD, (int) (3 + (bonus * 0.5))));
        popResource(level, pos, new ItemStack(item, 6 + bonus));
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
