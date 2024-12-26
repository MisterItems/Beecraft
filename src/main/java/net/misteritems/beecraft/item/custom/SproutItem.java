package net.misteritems.beecraft.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.block.TokenType;
import net.misteritems.beecraft.entity.ModEntities;
import net.misteritems.beecraft.entity.SproutRarity;
import net.misteritems.beecraft.entity.custom.Sprout;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SproutItem extends DescriptionItem {
    public SproutItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @NotNull
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!player.getCooldowns().isOnCooldown(itemStack) && level instanceof ServerLevel serverLevel) {
            BlockPos pos = TokenType.findFirstPollenBelow(serverLevel, player.blockPosition(), 8);
            if (pos == null) {
                player.displayClientMessage(Component.literal("Cannot place that here"), true);
                return super.use(level, player, hand);
            }
            for (String tag : player.getTags()) {
                if (SproutRarity.BASIC.lootTables.containsKey(tag)) {
                    player.getCooldowns().addCooldown(itemStack, 100);
                    Sprout sprout = ModEntities.SPROUT.create(serverLevel, EntitySpawnReason.SPAWN_ITEM_USE);
                    sprout.setMaxHealth(500);
                    sprout.time = 5000;
                    sprout.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
                    sprout.addTag(tag);
                    level.addFreshEntity(sprout);
                    itemStack.consume(1, player);
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
            player.displayClientMessage(Component.literal("Cannot place that here"), true);
        }
        return super.use(level, player, hand);
    }
}
