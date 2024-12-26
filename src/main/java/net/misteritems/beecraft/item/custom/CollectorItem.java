package net.misteritems.beecraft.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.PollenType;
import net.misteritems.beecraft.block.SlimeType;
import net.misteritems.beecraft.block.TokenType;
import net.misteritems.beecraft.block.custom.PollenBlock;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.item.component.ModComponents;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CollectorItem extends DescriptionItem {

    public CollectorItem(Properties properties, float damage, float attackSpeed, float miningSpeed, List<String> description) {
        super(applyProperties(properties, damage, attackSpeed, miningSpeed), description);
    }

    private static @NotNull Properties applyProperties(Properties properties, float damage, float attackSpeed, float miningSpeed) {
        HolderGetter<Block> holderGetter = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
        return properties.component(
                DataComponents.TOOL,
                new Tool(
                        List.of(Tool.Rule.deniesDrops(holderGetter.getOrThrow(ToolMaterial.WOOD.incorrectBlocksForDrops())), Tool.Rule.minesAndDrops(holderGetter.getOrThrow(BlockTags.MINEABLE_WITH_HOE), miningSpeed)),
                        1.0F,
                        1
                )
        ).attributes(ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damage, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND
                )
                .build());
    }

    @NotNull
    @Override
    public InteractionResult use(Level l, Player p, InteractionHand interactionHand) {
        if (l instanceof ServerLevel level) {
            ServerPlayer player = (ServerPlayer) p;
            ItemStack itemStack = player.getItemInHand(interactionHand);
            if (itemStack.is(ModItems.PLATINUM_SCEPTRE)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 500);
                    player.addEffect(new MobEffectInstance(ModMobEffects.INSTANT_CONVERSION, 100, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 700);
                    player.addEffect(new MobEffectInstance(ModMobEffects.OPTIMISATION, 200, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.REDSTONE_DOOHICKEY)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1200);
                    player.addEffect(new MobEffectInstance(ModMobEffects.OVERCLOCKED, 200, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.EXPLOSCYTHE)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1600);
                    player.addEffect(new MobEffectInstance(ModMobEffects.EXPLOSIVE, 80, 0, false, false, true));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            if (itemStack.is(ModItems.COAGO_BALLER)) {
                if (!player.getCooldowns().isOnCooldown(itemStack)) {
                    player.getCooldowns().addCooldown(itemStack, 1200);

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ZOMBIE_VILLAGER_CURE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 0.5F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                        for (int i = 0; i < 9; i++) TokenType.slimeLayersSpawn(level, serverPlayer, SlimeType.SLIME);
                    }
                }
            }
        }
        return super.use(l, p, interactionHand);
    }

    @Override
    public boolean mineBlock(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, LivingEntity livingEntity) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        if (livingEntity instanceof Player player) {
            Direction up = livingEntity.getDirection();
            Direction right = up.getClockWise();
            Direction left = up.getCounterClockWise();
            Direction down = right.getClockWise();
            if (itemStack.is(ModItems.RAKE)) {
                cursor.move(up);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.MAGNET)) {
                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(left, 2);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.BROOM)) {
                plusShapeBreak(level, player, blockPos);
            } else if (itemStack.is(ModItems.SHEARS_COLLECTOR)) {
                cursor.move(right);
                breakPollen(level, player, cursor);
                breakPollen(level, player, cursor);

                cursor.move(left, 2);
                breakPollen(level, player, cursor);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.SCYTHE)) {
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);
                breakPollen(level, player, cursor);

                cursor.move(left, 2);
                breakPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.LARGE_MALLET)) {
                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(left, 2);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(down, 2);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.HONEY_SCEPTRE) || itemStack.is(ModItems.PLATINUM_SCEPTRE)) {
                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(left, 2);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(down, 2);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(right, 4);
                breakPollen(level, player, cursor);

                cursor.move(up, 2);
                cursor.move(left, 2);
                breakPollen(level, player, cursor);

                cursor.move(down, 4);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.FRYING_PAN)) {
                fryingPanAbility(itemStack, level, blockState, blockPos, player);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(left, 2);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(down, 2);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);


            } else if (itemStack.is(ModItems.GOLDEN_SAW)) {
                goldenSawAbility(itemStack, level, blockState, blockPos, player);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(down, 3);
                breakPollen(level, player, cursor);

                cursor.move(down);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)) {
                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(right, 2);
                breakPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(right, 3);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                breakPollen(level, player, cursor);

            } else if (itemStack.is(ModItems.REDSTONE_DOOHICKEY)) {
                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(up);
                breakPollen(level, player, cursor);
            } else if (itemStack.is(ModItems.EXPLOSCYTHE)) {
                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(right);
                breakPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(down);
                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(up);
                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                breakPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                breakPollen(level, player, cursor);

            } else if (itemStack.is(ModItems.COAGO_BALLER)) {
                breakPollen(level, player, cursor);

                cursor.move(up, 2);
                breakPollen(level, player, cursor);

                cursor.move(right);
                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(right);
                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(down);
                breakPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(left);
                cursor.move(up);
                breakPollen(level, player, cursor);

                cursor.move(right);
                cursor.move(up);
                breakPollen(level, player, cursor);
            }
        }
        return super.mineBlock(itemStack, level, blockState, blockPos, livingEntity);
    }

    public static void plusShapeBreak(Level level, Player player, BlockPos blockPos) {
        BlockPos.MutableBlockPos cursor = blockPos.mutable();
        Direction up = player.getDirection();
        Direction right = up.getClockWise();
        Direction left = up.getCounterClockWise();
        Direction down = right.getClockWise();

        cursor.move(right);
        breakPollen(level, player, cursor);

        cursor.move(left, 2);
        breakPollen(level, player, cursor);

        cursor.move(up);
        cursor.move(right);
        breakPollen(level, player, cursor);

        cursor.move(down, 2);
        breakPollen(level, player, cursor);
    }

    public static void goldenSawAbility(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, Player player) {
        int blocksBroken = itemStack.getComponents().get(ModComponents.BLOCKS_BROKEN) + 1;
        itemStack.set(ModComponents.BLOCKS_BROKEN, blocksBroken);
        if (blocksBroken >= 15) {
            itemStack.set(ModComponents.BLOCKS_BROKEN, 0);
            if (player instanceof ServerPlayer serverPlayer) {
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.PLAYER_ATTACK_SWEEP), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1, 1, level.random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }

            BlockPos.MutableBlockPos cursor = blockPos.mutable();
            Direction up = player.getDirection();
            Direction right = up.getClockWise();
            Direction left = up.getCounterClockWise();
            Direction down = right.getClockWise();

            breakPollen(level, player, cursor);

            cursor.move(up);
            breakPollen(level, player, cursor);

            cursor.move(up);
            breakPollen(level, player, cursor);

            cursor.move(down, 3);
            breakPollen(level, player, cursor);

            cursor.move(down);
            breakPollen(level, player, cursor);


            cursor.move(right);
            breakPollen(level, player, cursor);

            cursor.move(up);
            breakPollen(level, player, cursor);

            cursor.move(up);
            breakPollen(level, player, cursor);

            cursor.move(up);
            breakPollen(level, player, cursor);

            cursor.move(up);
            breakPollen(level, player, cursor);


            cursor.move(left, 2);
            breakPollen(level, player, cursor);

            cursor.move(down);
            breakPollen(level, player, cursor);

            cursor.move(down);
            breakPollen(level, player, cursor);

            cursor.move(down);
            breakPollen(level, player, cursor);

            cursor.move(down);
            breakPollen(level, player, cursor);
        }
    }

    public static void fryingPanAbility(ItemStack itemStack, Level level, BlockState blockState, BlockPos blockPos, Player player) {
        int blocksBroken = itemStack.getComponents().get(ModComponents.BLOCKS_BROKEN) + 1;
        itemStack.set(ModComponents.BLOCKS_BROKEN, blocksBroken);
        if (blocksBroken >= 15) {
            itemStack.set(ModComponents.BLOCKS_BROKEN, 0);
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 100, 9, false, false, true));

            if (player instanceof ServerPlayer serverPlayer) {
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BELL_RESONATE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1, 1, level.random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }
        }
    }

    public static void breakPollen(Level level, Player player, BlockPos cursor) {
        BlockState glockstate = level.getBlockState(cursor);
        if (glockstate.is(ModBlocks.POLLEN) && glockstate.getValue(PollenBlock.TYPE) != PollenType.YELLOW)
            level.setBlock(cursor, glockstate.getBlock().playerWillDestroy(level, cursor, glockstate, player), Block.UPDATE_ALL);
    }

    public static void redstoneAbilityBreakPollen(Level level, Player player, BlockPos cursor) {
        BlockState glockstate = level.getBlockState(cursor);
        if (glockstate.is(ModBlocks.POLLEN))
            level.setBlock(cursor, glockstate.getBlock().playerWillDestroy(level, cursor, glockstate, player), Block.UPDATE_ALL);
    }
}