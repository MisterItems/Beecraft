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

@Environment(EnvType.CLIENT)
public class IconTooltipWidget extends AbstractWidget {
    public final Identifier textureLocation;
    public final int textureWidth;
    public final int textureHeight;
    public final int sourceX;
    public final int sourceY;
    public final Component text;
    private final Minecraft minecraft;

    public IconTooltipWidget(int x, int y, int width, int height, Component message, Identifier textureLocation, int textureWidth, int textureHeight, int sourceX, int sourceY, Component text) {
        super(x, y, width, height, message);
        this.textureLocation = textureLocation;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.sourceX = sourceX;
        this.sourceY = sourceY;
        this.text = text;
        minecraft = Minecraft.getInstance();
    }

    public IconTooltipWidget(int x, int y, int width, int height, Component text, Identifier textureLocation, int textureWidth, int textureHeight, int sourceX, int sourceY) {
        this(x, y, width, height, CommonComponents.EMPTY, textureLocation, sourceX, sourceY, textureWidth, textureHeight, text);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, textureLocation, getX(), getY(), sourceX, sourceY, width, height, textureWidth, textureHeight);
        if (mouseX >= getX() && mouseX <= getX() + width && mouseY >= getY() && mouseY <= getY() + height)
            guiGraphics.setTooltipForNextFrame(minecraft.font, text, mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean isDoubleClick) {
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }
}