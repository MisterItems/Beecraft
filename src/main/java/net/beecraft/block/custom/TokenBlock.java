package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.TokenType;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.block.entity.custom.TokenBlockEntity;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.item.BonusType;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.custom.TalismanItem;
import net.beecraft.util.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.ai.attributes.Attribute;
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

import java.util.List;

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
    protected void entityInside(BlockState blockState, Level l, BlockPos blockPos, Entity entity, InsideBlockEffectApplier applier, boolean intersects) {
        if (entity instanceof ServerPlayer serverPlayer && l.getBlockEntity(blockPos) instanceof TokenBlockEntity blockEntity && (blockEntity.getOwner() == null || serverPlayer.equals(blockEntity.getOwner()))) {
            ServerLevel level = (ServerLevel) l;
            AttributeMap attributes = serverPlayer.getAttributes();
            RandomSource random = level.getRandom();
            level.removeBlock(blockPos, false);

            TokenType tokenType = blockState.getValue(TYPE);

            ClientboundSoundPacket soundPacket = tokenType.constructSoundPacket(entity.getX(), entity.getY(), entity.getZ(), level.random.nextLong());
            serverPlayer.connection.send(soundPacket);

            float tokenDoMultiplier = 1 + (float) getAndRoundAttribute(attributes, random, ModAttributes.MULTI_TOKEN_ACTIVATE);

            if (entity instanceof ServerPlayer player) {
                boolean talisman = false;

                for (ItemStack item : player.getInventory().getNonEquipmentItems()) {
                    //TALISMANS
                    if (!talisman && item.getItem() instanceof TalismanItem talismanItem) {
                        List<BonusType> zooge = item.get(ModComponents.BONUSES);
                        int tier = talismanItem.tier;
                        for (BonusType bonusType : zooge) {
                            float jerry = level.getRandom().nextFloat();
                            float chance = bonusType.chances[tier];
                            if (bonusType == BonusType.DOUBLE_TOKEN && jerry < chance) tokenDoMultiplier++;
                        }
                        talisman = true;
                    }
                }
            }

            if (serverPlayer.hasEffect(ModMobEffects.SUPER_EVIL_MIX)) tokenDoMultiplier += 0.2F;
            if (!serverPlayer.hasEffect(ModMobEffects.SUPER_EVIL_MIX) && serverPlayer.hasEffect(ModMobEffects.EVIL_MIX)) tokenDoMultiplier += 0.1F;

            int tokenizingLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.TOKENIZING), serverPlayer);
            tokenDoMultiplier += 0.02F * tokenizingLevel;
            int slimeificationLevel = EnchantmentHelper.getEnchantmentLevel(level.registryAccess().getOrThrow(ModEnchantments.SLIMEIFICATION), serverPlayer);


            // REDSTONE TOKEN DUPE
            float redstoneTokenBonus = 0;
            if (serverPlayer.hasEffect(ModMobEffects.OVERCLOCKED)) redstoneTokenBonus++;
            if (serverPlayer.hasEffect(ModMobEffects.COMPARING)) redstoneTokenBonus += (float) ((serverPlayer.getEffect(ModMobEffects.COMPARING).getAmplifier() + 1) * 0.05);

            //RUN TOKENS
            for (int i = 0; i < MathUtils.collapseChance(tokenDoMultiplier, random); i++) {
                tokenType.onPickup.pickup(level, blockPos, blockState, serverPlayer);
                if (slimeificationLevel > 0 && MathUtils.collapseChance(0.2F * slimeificationLevel, random) > 0) TokenType.slimeLayersSpawn(level, blockPos, 15, true, false, false);
                
                if (i >= 1) {
                    ClientboundSoundPacket sound = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.PLAYER_ATTACK_CRIT), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1F, 2, level.random.nextLong());
                    serverPlayer.connection.send(sound);
                }
            }
            if (tokenType == TokenType.REDSTONE || tokenType == TokenType.ELECTRIC || tokenType == TokenType.REPEATER || tokenType == TokenType.COMPARATOR)
                for (int r = 0; r < redstoneTokenBonus; r++) {
                    ClientboundSoundPacket overclockedSoundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.LEVER_CLICK), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.5F, 1, level.random.nextLong());
                    serverPlayer.connection.send(overclockedSoundPacket);

                    tokenType.onPickup.pickup(level, blockPos, blockState, serverPlayer);
                    if (slimeificationLevel > 0 && MathUtils.collapseChance(0.2F * slimeificationLevel, random) > 0) TokenType.slimeLayersSpawn(level, blockPos, 15, true, false, false);
                }
        }
        super.entityInside(blockState, l, blockPos, entity, applier, intersects);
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

    public static double getAndRoundAttribute(AttributeMap attributes, RandomSource random, Holder<Attribute> modAttribute) {
        double attribute = attributes.getValue(modAttribute);
        return MathUtils.collapseChance((float) attribute, random);
    }
}
