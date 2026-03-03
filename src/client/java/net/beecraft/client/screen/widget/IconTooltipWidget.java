package net.beecraft.client.screen.widget;

import com.google.common.collect.ImmutableList;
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
import java.util.function.Supplier;

@Environment(EnvType.CLIENT)
public class IconTooltipWidget extends AbstractWidget {
    public final Identifier textureLocation;
    public final int textureWidth;
    public final int textureHeight;
    public final int sourceX;
    public final int sourceY;
    public final Supplier<Component> text;
    public final List<Component> description;
    private final Minecraft minecraft;

    public IconTooltipWidget(int x, int y, int width, int height, Component message, Identifier textureLocation, int textureWidth, int textureHeight, int sourceX, int sourceY, Supplier<Component> text, List<Component> description) {
        super(x, y, width, height, message);
        this.textureLocation = textureLocation;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.sourceX = sourceX;
        this.sourceY = sourceY;
        this.text = text;
        this.description = description;
        minecraft = Minecraft.getInstance();
    }

    public IconTooltipWidget(int x, int y, int width, int height, Identifier textureLocation, int textureWidth, int textureHeight, int sourceX, int sourceY, Supplier<Component> text, List<Component> description) {
        this(x, y, width, height, CommonComponents.EMPTY, textureLocation, textureWidth, textureHeight, sourceX, sourceY, text, description);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, textureLocation, getX(), getY(), sourceX, sourceY, width, height, textureWidth, textureHeight);
        if (mouseX >= getX() && mouseX <= getX() + width && mouseY >= getY() && mouseY <= getY() + height)
            guiGraphics.setTooltipForNextFrame(minecraft.font, ImmutableList.<Component>builderWithExpectedSize(description.size() + 1).add(text.get()).addAll(description).build(), Optional.empty(), mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean isDoubleClick) {
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }
}