package net.beecraft.client.mixin;

import net.beecraft.Beecraft;
import net.beecraft.client.BeecraftClient;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.HoneyUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.profiling.Profiler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Unique
    private static final Identifier HONEY_RESERVE_BG = Beecraft.id("textures/gui/sprites/honey_reserve_bg.png");

    @Shadow
    public abstract Font getFont();

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;renderBossOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V", ordinal = 0))
    private void notPeridotGuiRender(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        renderHoneyOverlay(guiGraphics);
    }

    @Unique
    private void renderHoneyOverlay(GuiGraphics guiGraphics) {
        if (minecraft.player instanceof ModPlayer player) {
            Profiler.get().push("honeyOverlay");

            float scale = 2.5f;
            int bgX = (int) (guiGraphics.guiWidth() / 2.0f), bgY = 0, bgFromX = 0, bgFromY = 0, bgToX = 64, bgToY = 9;
            guiGraphics.pose().pushMatrix();
            guiGraphics.pose().translate(bgX - (bgToX * scale / 2.0f), bgY);
            guiGraphics.pose().scale(scale);
            if (!BeecraftClient.config.invisibleHoneyBackdrop.value)
                guiGraphics.blit(RenderPipelines.GUI_TEXTURED, HONEY_RESERVE_BG, 0, 0, bgFromX, bgFromY, bgToX, bgToY, 64, 64);
            guiGraphics.pose().popMatrix();

            Font font = getFont();
            long honey = player.beecraft$getHoney();
            String honeyString = HoneyUtils.HONEY_FORMAT.format(honey);
            guiGraphics.pose().pushMatrix();
            guiGraphics.pose().translate((float) (guiGraphics.guiWidth() / 2), 16);
            Component component = Component.literal("Honey: ").withStyle(ChatFormatting.WHITE).append(Component.literal(honeyString).withStyle(honey < 0 ? ChatFormatting.RED : ChatFormatting.YELLOW));
            int k = font.width(component);
            guiGraphics.drawStringWithBackdrop(font, component, -k / 2, -8, k, -1);
            guiGraphics.pose().popMatrix();
            Profiler.get().pop();
        }
    }
}
