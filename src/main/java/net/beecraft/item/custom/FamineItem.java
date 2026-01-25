package net.beecraft.item.custom;

import net.beecraft.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Consumer;

public class FamineItem extends DescriptionItem {

    public FamineItem(Properties properties, List<String> description) {
        super(properties, description);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        if (!level.isClientSide()){
            ItemStack itemInHand = player.getItemInHand(hand);
            if (itemInHand.is(ModItems.IRISH_FAMINE_TALISMAN_OFF))
                player.setItemInHand(hand, new ItemStack(ModItems.IRISH_FAMINE_TALISMAN));
            else if (itemInHand.is(ModItems.IRISH_FAMINE_TALISMAN))
                player.setItemInHand(hand, new ItemStack(ModItems.IRISH_FAMINE_TALISMAN_ALL));
            else if (itemInHand.is(ModItems.IRISH_FAMINE_TALISMAN_ALL))
                player.setItemInHand(hand, new ItemStack(ModItems.IRISH_FAMINE_TALISMAN_OFF));

            ClientboundSoundEntityPacket soundPacket = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.LEVER_CLICK), SoundSource.PLAYERS, player, 0.5F, 1.0F, level.random.nextLong());
            ((ServerPlayer) player).connection.send(soundPacket);
        }

        return InteractionResult.SUCCESS;
    }
}
