package net.misteritems.beecraft.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.custom.SlimeLayerBlock;
import net.misteritems.beecraft.particle.ModParticles;

import java.util.List;

public class SlimeDropItem extends DescriptionItem {
    public SlimeDropItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SLIME_BLOCK_PLACE, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F)
        );
        if (!level.isClientSide) {
            if (!player.getCooldowns().isOnCooldown(itemStack)) {
                player.getCooldowns().addCooldown(itemStack, 100);
                BlockPos pos = player.blockPosition();
                BlockPos.MutableBlockPos cursor = pos.mutable();
                RandomSource random = level.getRandom();
                for (int i = 0; i < 10; i++) {
                    cursor.setX(pos.getX() + random.nextIntBetweenInclusive(-3, 3));
                    cursor.setY(pos.getY());
                    cursor.setZ(pos.getZ() + random.nextIntBetweenInclusive(-3, 3));

                    BlockState cursorState = level.getBlockState(cursor);
                    boolean spawn = false;
                    if (cursorState.isAir())
                        for (int i1 = 0; i1 < 2; i1++) {
                            cursor.move(Direction.DOWN);
                            BlockState glockstate = level.getBlockState(cursor);

                            if (glockstate.is(ModBlocks.SLIME_LAYER)) {
                                spawn = true;
                                break;
                            }
                            if (glockstate.is(ModBlocks.POLLEN)) {
                                cursor.move(Direction.UP);
                                spawn = true;
                                break;
                            }
                        }
                    else
                        for (int i1 = 0; i1 < 2; i1++) {
                            cursor.move(Direction.UP);
                            BlockState glockstate = level.getBlockState(cursor);
                            if ((glockstate.isAir() && level.getBlockState(cursor.below()).is(ModBlocks.POLLEN)) || glockstate.is(ModBlocks.SLIME_LAYER)) {
                                spawn = true;
                                break;
                            }
                        }
                    if (spawn) {
                        BlockState glurgstate = level.getBlockState(cursor);
                        if (level instanceof ServerLevel serverLevel) {
                            BlockPos above = cursor.above();
                            if (glurgstate.isAir()) {
                                level.setBlock(cursor, ModBlocks.SLIME_LAYER.defaultBlockState(), Block.UPDATE_ALL);
                                serverLevel.sendParticles(ModParticles.SLIME,
                                        above.getX() + 0.5, above.getY() - 0.25, above.getZ() + 0.5,
                                        10, 0.25, 0, 0.25, 1);
                            } else if (glurgstate.is(ModBlocks.SLIME_LAYER)) {
                                level.setBlock(cursor, ModBlocks.SLIME_LAYER.defaultBlockState().setValue(SlimeLayerBlock.HEIGHT, Math.min(glurgstate.getValue(SlimeLayerBlock.HEIGHT) + 1, SlimeLayerBlock.HEIGHT.max)), Block.UPDATE_ALL);
                                serverLevel.sendParticles(ModParticles.SLIME,
                                        above.getX() + 0.5, above.getY(), above.getZ() + 0.5,
                                        10, 0.25, 0, 0.25, 1);
                            }
                        }
                    }
                }
            }
        }


        player.awardStat(Stats.ITEM_USED.get(this));
        itemStack.consume(1, player);
        return InteractionResult.SUCCESS;
    }
}
