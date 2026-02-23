package net.beecraft.client.screen.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class IconButton extends AbstractButton {
    public boolean selected = false;
    public final Identifier textureLocation;
    public final int textureWidth;
    public final int textureHeight;
    public final int sourceX;
    public final int sourceY;
    public final int selectedX;
    public final int selectedY;
    public final int iconX;
    public final int iconY;
    public final Consumer<IconButton> onPress;

    public IconButton(Identifier textureLocation, int textureWidth, int textureHeight, int width, int height, int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress) {
        this(textureLocation, textureWidth, textureHeight, width, height, x, y, sourceX, sourceY, selectedX, selectedY, iconX, iconY, onPress, CommonComponents.EMPTY);
    }

    public IconButton(Identifier textureLocation, int textureWidth, int textureHeight, int width, int height, int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress, Component message) {
        super(x, y, width, height, message);
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.textureLocation = textureLocation;
        this.sourceX = sourceX;
        this.sourceY = sourceY;
        this.selectedX = selectedX;
        this.selectedY = selectedY;
        this.iconX = iconX;
        this.iconY = iconY;
        this.onPress = onPress;
    }

    @Override
    public void onPress(InputWithModifiers input) {
        onPress.accept(this);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean isDoubleClick) {
        selected = true;
//        lastClicked = this;
        onPress(event);
    }

    @Override
    public void onRelease(MouseButtonEvent event) {
        selected = false;
    }

    @Override
    public void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        int x, y;
        active = true;
        if (selected) {
            x = selectedX;
            y = selectedY;
        } else {
            x = sourceX;
            y = sourceY;
        }
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, textureLocation, getX(), getY(), x, y, width, height, textureWidth, textureHeight);
        renderIcon(guiGraphics);
    }

    public void renderIcon(GuiGraphics guiGraphics) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, textureLocation, getX(), (selected ? getY() + 1 : getY()), iconX, iconY, width, height, textureWidth, textureHeight);
    }

    @Override
    public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        defaultButtonNarrationText(narrationElementOutput);
    }
}