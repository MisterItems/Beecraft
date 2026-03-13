package net.beecraft.block.custom;

import com.mojang.serialization.MapCodec;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.block.entity.custom.HoneyConverterBlockEntity;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.HoneyUtils;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HoneyConverterBlock extends BaseEntityBlock {
    public static final MapCodec<HoneyConverterBlock> CODEC = simpleCodec(HoneyConverterBlock::new);

    @Override
    public MapCodec<HoneyConverterBlock> codec() {
        return CODEC;
    }

    public HoneyConverterBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof HoneyConverterBlockEntity blockEntity) {
                EntityReference<Player> playerReference = EntityReference.of(player);
                for (ItemStack itemStack : player.getInventory().getNonEquipmentItems()) {
                    Integer pollen = itemStack.get(ModComponents.POLLEN);
                    if (pollen != null) {
                        ItemStack particleStack = itemStack.copy();
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BEEHIVE_ENTER), SoundSource.BLOCKS, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 0.5F, 1.0F, level.random.nextLong());
                        ((ServerPlayer) player).connection.send(soundPacket);
                        ((ServerLevel) level).sendParticles(((ServerPlayer) player), new ItemParticleOption(ParticleTypes.ITEM, particleStack), true, true, pos.getX() + 0.5F, pos.getY() + 1.1F, pos.getZ() + 0.5F, 10, 0.1, 0.1, 0.1, 0.05);

                        int totalPollen = pollen * itemStack.getCount();
                        itemStack.setCount(0);
                        blockEntity.processPollen(playerReference, 20, totalPollen);
                        break;
                    }
                }
                List<Integer> storedHoney = blockEntity.getStoredHoney(playerReference);
                if (storedHoney != null && !storedHoney.isEmpty()) {
                    blockEntity.clearStoredHoney(playerReference);
                    int stored = 0;
                    for (int honey : storedHoney) stored += honey;
                    ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + stored);
                    player.displayClientMessage(Component.literal("You dug out §e" + HoneyUtils.HONEY_FORMAT.format(stored) + "§r honey left over from when you were gone."), false);
                }

                MoleType storedMole = blockEntity.getStoredMole(playerReference);
                if (storedMole != null) {
                    blockEntity.clearStoredMole(playerReference);
                    player.displayClientMessage(Component.literal("You dug out some mole residue left over from when you were gone."), false);
                }
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof HoneyConverterBlockEntity blockEntity) {
                EntityReference<Player> playerReference = EntityReference.of(player);
                ItemStack handItem = player.getItemInHand(hand);
                if (handItem.is(ModItems.MOLE)) {
                    MoleType moleType = handItem.getOrDefault(ModComponents.MOLE_TYPE, MoleType.GRASSLANDS);
                    if (blockEntity.tryProcessMole(playerReference, 100, moleType)) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BEEHIVE_ENTER), SoundSource.BLOCKS, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 0.5F, 1.0F, level.random.nextLong());
                        ((ServerPlayer) player).connection.send(soundPacket);
                        handItem.shrink(1);
                        return InteractionResult.SUCCESS_SERVER;
                    } else player.displayClientMessage(Component.literal("He won't fit!"), true);
                }
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HoneyConverterBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return createTickerHelper(blockEntityType, ModBlockEntities.HONEY_CONVERTER, (l, blockPos, blockState, blockEntity) -> blockEntity.tick(l, blockPos, blockState));
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state) {
        return true;
    }
}