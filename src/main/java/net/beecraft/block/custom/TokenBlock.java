package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.PollenType;
import net.beecraft.block.TokenType;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.block.entity.custom.TokenBlockEntity;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class TokenBlock extends BaseEntityBlock {
    public static final MapCodec<TokenBlock> CODEC = simpleCodec(TokenBlock::new);
    public static final EnumProperty<TokenType> TYPE = EnumProperty.create("type", TokenType.class);

    public TokenBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(TYPE, TokenType.BOMB));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE);
    }

    @Override
    protected VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext context) {
        return context instanceof EntityCollisionContext entityContext && entityContext.getEntity() instanceof Player player && player.getAbilities().instabuild ? Shapes.block() : Shapes.empty();
    }

    @Override
    protected void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity, InsideBlockEffectApplier applier, boolean intersects) {
        if (entity instanceof ServerPlayer serverPlayer && level.getBlockEntity(blockPos) instanceof TokenBlockEntity blockEntity && (blockEntity.getOwner() == null || serverPlayer.equals(blockEntity.getOwner()))) {
            level.removeBlock(blockPos, false);
            trigger(blockState, (ServerLevel) level, blockPos, entity, serverPlayer);
            BlockState belowState = level.getBlockState(blockPos.below());
            if (belowState.getBlock() instanceof PollenBlock && belowState.getValue(PollenBlock.TYPE) == PollenType.ORANGE)
                trigger(blockState, (ServerLevel) level, blockPos, entity, serverPlayer);

            int missingLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.MISSING), serverPlayer);
            if (MathUtils.collapseChance(0.07F * missingLevel, level.getRandom()) > 0) {
                BlockPos above = blockPos.above();
                if (level.getBlockState(above).isAir()) {
                    level.setBlock(above, ModBlocks.TOKEN.defaultBlockState().setValue(TokenBlock.TYPE, getMissingToken(level.random)), Block.UPDATE_ALL);
                    if (level.getBlockEntity(above) instanceof TokenBlockEntity aboveBlockEntity)
                        aboveBlockEntity.ownerUUID = Optional.of(EntityReference.of(serverPlayer.getUUID()));
                }
            }
        }
        super.entityInside(blockState, level, blockPos, entity, applier, intersects);
    }

    public static final WeightedList<TokenType> MISSING_TOKENS = WeightedList.<TokenType>builder()
            .add(TokenType.BOMB)
            .add(TokenType.SLIME)
            .add(TokenType.REDSTONE)
            .add(TokenType.MEGA_BOMB)
            .add(TokenType.COAGULATED_SLIME)
            .add(TokenType.COMPARATOR)
            .add(TokenType.GUNPOWDERFUL)
            .add(TokenType.ELECTRIC)
            .add(TokenType.OOZED)
            .add(TokenType.CRYSTAL)
            .add(TokenType.CRIT_CHANCE)
            .add(TokenType.ATOMIC)
            .build();

    private TokenType getMissingToken(RandomSource random) {
        return MISSING_TOKENS.getRandomOrThrow(random);
    }

    private void trigger(BlockState blockState, ServerLevel level, BlockPos blockPos, Entity entity, ServerPlayer serverPlayer) {
        AttributeMap attributes = serverPlayer.getAttributes();
        RandomSource random = level.getRandom();

        TokenType tokenType = blockState.getValue(TYPE);

        ClientboundSoundPacket soundPacket = tokenType.constructSoundPacket(entity.getX(), entity.getY(), entity.getZ(), level.random.nextLong());
        serverPlayer.connection.send(soundPacket);

        float tokenDoMultiplier = 1 + (float) attributes.getValue(ModAttributes.MULTI_TOKEN_ACTIVATE);

        int tokenizingLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TOKENIZING), serverPlayer);
        tokenDoMultiplier += 0.04F * tokenizingLevel;
        int slimeificationLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.SLIMEIFICATION), serverPlayer);

        int limitLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.LIMITATIONS), serverPlayer);
        /*MUST BE RUN LAST FOR tokenDoMultiplier*/
        if (limitLevel > 0) tokenDoMultiplier = 0.5F;


        // REDSTONE TOKEN DUPE
        int redstoneTokenBonus = PollenBlock.getAndCollapseAttribute(attributes, random, ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE);

        //RUN TOKENS
        for (int i = 0; i < MathUtils.collapseChance(tokenDoMultiplier, random); i++) {
            tokenType.onPickup.pickup(level, blockPos, blockState, serverPlayer);
            if (slimeificationLevel > 0 && MathUtils.collapseChance(0.2F * slimeificationLevel, random) > 0) TokenType.slimeLayersSpawn(level, blockPos, 15, true, false, false);

            if (i >= 1) {
                ClientboundSoundPacket sound = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.PLAYER_ATTACK_CRIT), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.75F, 2, level.random.nextLong());
                serverPlayer.connection.send(sound);
            }
        }
        if (tokenType == TokenType.REDSTONE || tokenType == TokenType.ELECTRIC || tokenType == TokenType.REPEATER || tokenType == TokenType.COMPARATOR || tokenType == TokenType.IONIZER)
            for (int r = 0; r < redstoneTokenBonus; r++) {
                ClientboundSoundPacket overclockedSoundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ARROW_SHOOT), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.75F, 1, level.random.nextLong());
                serverPlayer.connection.send(overclockedSoundPacket);

                tokenType.onPickup.pickup(level, blockPos, blockState, serverPlayer);
                if (slimeificationLevel > 0 && MathUtils.collapseChance(0.2F * slimeificationLevel, random) > 0) TokenType.slimeLayersSpawn(level, blockPos, 15, true, false, false);
            }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TokenBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return createTickerHelper(blockEntityType, ModBlockEntities.TOKEN, TokenBlockEntity::tick);
    }

    public static ItemStack itemStack(ItemStack itemStack, TokenType type) {
        if (type == TokenType.BOMB) return itemStack;
        itemStack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(TYPE, type));
        return itemStack;
    }
}
