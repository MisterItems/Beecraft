package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.HoneyUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @WrapOperation(method = "render", at = @At(value = "NEW", target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay$ScoreDisplayEntry;"))
    private PlayerTabOverlay.ScoreDisplayEntry renderHoney(Component name, int score, Component formattedScore, int scoreWidth, Operation<PlayerTabOverlay.ScoreDisplayEntry> original, @Local(ordinal = 0) PlayerInfo playerInfo, @Local(ordinal = 1) int i, @Local(ordinal = 3) LocalIntRef kRef) {
        Player player = minecraft.level.getPlayerInAnyDimension(playerInfo.getProfile().id());
        if (player != null) {
            long honey = ((ModPlayer) player).beecraft$getHoney();
            Component formattedHoney = Component.literal(HoneyUtils.HONEY_FORMAT.format(honey)).withStyle(ChatFormatting.YELLOW);
            int m = minecraft.font.width(formattedHoney);
            kRef.set(Math.max(kRef.get(), m > 0 ? i + m : 0));
            return original.call(name, score, formattedHoney, m);
        }
        return original.call(name, score, formattedScore, scoreWidth);
    }
}
