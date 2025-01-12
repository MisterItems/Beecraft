package net.misteritems.beecraft.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.misteritems.beecraft.item.component.ModComponents;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class WarpWandItem extends DescriptionItem {
    public WarpWandItem(Properties properties, List<String> description) {
        super(properties.component(ModComponents.TELEPORT_POS, new BlockPos(0, 0, 0)), description);
    }

    @NotNull
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        if (!player.getCooldowns().isOnCooldown(itemStack)) {
            player.getCooldowns().addCooldown(itemStack, 20);
            player.setPos(Vec3.atBottomCenterOf(player.getItemInHand(interactionHand).get(ModComponents.TELEPORT_POS)));

            if (player instanceof ServerPlayer serverPlayer) {
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ENDERMAN_TELEPORT), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1, 1, level.random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }
        }
        return super.use(level, player, interactionHand);
    }
}
