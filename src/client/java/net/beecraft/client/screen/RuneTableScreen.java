package net.beecraft.client.screen;

import net.beecraft.Beecraft;
import net.beecraft.menu.RuneTableMenu;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class RuneTableScreen extends AbstractContainerScreen<RuneTableMenu> {
    private static final Identifier TEXTURE = Beecraft.id("textures/gui/container/runetable.png");
    
    public RuneTableScreen(RuneTableMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.imageWidth = 176;
        this.imageHeight = 171;
        inventoryLabelY = this.imageHeight - 94;
    }

    protected void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;

        addRenderableWidget(new IconButton(
                leftPos + 37, topPos + 39,
                235, 0,
                235, 21,
                235, 43,
                button -> sendButtonClick(0)
        ));
    }

    private void sendButtonClick(int data) {
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, data);
    }

    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);
        this.renderTooltip(guiGraphics, i, j);
    }

    protected void renderBg(GuiGraphics guiGraphics, float f, int i, int j) {
        int k = (this.width - this.imageWidth) / 2;
        int l = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, k, l, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);
    }

    @Nullable
    private GuiEventListener lastClicked;

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        Optional<GuiEventListener> c = getChildAt(event.x(), event.y());
        if (lastClicked != null && (!(lastClicked instanceof AbstractWidget abstractWidget) || abstractWidget.isValidClickButton(event.buttonInfo())) && (c.isEmpty() || !c.get().equals(lastClicked))) {
            lastClicked.mouseReleased(event);
            lastClicked = null;
        }
        return super.mouseReleased(event);
    }

    @Environment(EnvType.CLIENT)
    public class IconButton extends AbstractButton {
        public boolean selected = false;
        public final int sourceX;
        public final int sourceY;
        public final int selectedX;
        public final int selectedY;
        public final int iconX;
        public final int iconY;
        public final Consumer<IconButton> onPress;

        protected IconButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress) {
            super(x, y, 21, 21, CommonComponents.EMPTY);
            this.sourceX = sourceX;
            this.sourceY = sourceY;
            this.selectedX = selectedX;
            this.selectedY = selectedY;
            this.iconX = iconX;
            this.iconY = iconY;
            this.onPress = onPress;
        }

        protected IconButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress, Component message) {
            super(x, y, 21, 21, message);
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
            lastClicked = this;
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
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, getX(), getY(), x, y, width, height, 256, 256);
            renderIcon(guiGraphics);
        }

        public void renderIcon(GuiGraphics guiGraphics) {
            guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, getX(), (selected ? getY() + 1 : getY()), iconX, iconY, 18, 18, 256, 256);
        }

        @Override
        public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            defaultButtonNarrationText(narrationElementOutput);
        }
    }
}
