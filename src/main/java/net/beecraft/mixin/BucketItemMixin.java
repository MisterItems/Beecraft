package net.beecraft.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BucketItem.class)
public abstract class BucketItemMixin {
    @WrapMethod(method = "use")
    private InteractionResult tryMix(Level level, Player player, InteractionHand hand, Operation<InteractionResult> original) {
        if (player instanceof ServerPlayer serverPlayer) {
            ModPlayer modPlayer = (ModPlayer) player;
            ItemStack myMix = modPlayer.beecraft$getMix();
            if (!myMix.isEmpty()) {
                long mixTimestamp = modPlayer.beecraft$getNextMixTime();
                long currentTime = System.currentTimeMillis();
                if (mixTimestamp <= currentTime) {
                    modPlayer.beecraft$setNextMixTime(currentTime + 20 * 3600000);
                    player.setItemInHand(hand, myMix.copy());
                    ClientboundSoundEntityPacket soundPacket = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.CHICKEN_EGG), SoundSource.PLAYERS, player, 1.0F, 1.0F, player.level().random.nextLong());
                    serverPlayer.connection.send(soundPacket);
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
        }
        return original.call(level, player, hand);
    }
}
