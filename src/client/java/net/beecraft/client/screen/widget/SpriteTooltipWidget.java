package net.beecraft.client.screen.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Optional;

@Environment(EnvType.CLIENT)
public class SpriteTooltipWidget extends AbstractWidget {
    public final Identifier textureLocation;
    public final List<Component> tooltip;
    private final Minecraft minecraft;

    public SpriteTooltipWidget(int x, int y, int width, int height, Component message, Identifier textureLocation, List<Component> tooltip) {
        super(x, y, width, height, message);
        this.textureLocation = textureLocation;
        this.tooltip = tooltip;
        minecraft = Minecraft.getInstance();
    }

    public SpriteTooltipWidget(int x, int y, int width, int height, Identifier textureLocation, List<Component> tooltip) {
        this(x, y, width, height, CommonComponents.EMPTY, textureLocation, tooltip);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, textureLocation, getX(), getY(), width, height);
        if (mouseX >= getX() && mouseX <= getX() + width && mouseY >= getY() && mouseY <= getY() + height)
            guiGraphics.setTooltipForNextFrame(minecraft.font, tooltip, Optional.empty(), mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean isDoubleClick) {
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }
}