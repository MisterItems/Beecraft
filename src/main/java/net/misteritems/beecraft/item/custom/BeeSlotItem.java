package net.misteritems.beecraft.item.custom;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;

import java.util.List;

public class BeeSlotItem extends DescriptionItem {
    public final int slot;

    public BeeSlotItem(Properties properties, int slot, List<String> description) {
        super(properties, description);
        this.slot = slot;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            ModPlayer modPlayer = ((ModPlayer) player);
            boolean[] slots = modPlayer.beecraft$getSlots();
            if (!slots[slot]) {
                slots[slot] = true;
                modPlayer.beecraft$setSlots(slots);
            }
            player.getItemInHand(interactionHand).shrink(1);
            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.END_PORTAL_FRAME_FILL), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1, 1, level.random.nextLong());
            serverPlayer.connection.send(soundPacket);
        }
        return super.use(level, player, interactionHand);
    }
}
