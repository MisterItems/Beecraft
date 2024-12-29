package net.misteritems.beecraft.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.block.TokenType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SlimeDropItem extends DescriptionItem {
    public SlimeDropItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @NotNull
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SLIME_BLOCK_PLACE, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F)
        );
        if (level instanceof ServerLevel serverLevel) {
            if (!player.getCooldowns().isOnCooldown(itemStack)) {
                player.getCooldowns().addCooldown(itemStack, 100);
                TokenType.slimeLayersSpawn(serverLevel, player.blockPosition(), 40, true, false);
            }
        }


        player.awardStat(Stats.ITEM_USED.get(this));
        itemStack.consume(1, player);
        return InteractionResult.SUCCESS;
    }
}
