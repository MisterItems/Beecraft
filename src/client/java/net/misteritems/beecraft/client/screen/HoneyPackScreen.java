package net.misteritems.beecraft.client.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.menu.HoneyPackMenu;

import java.util.Optional;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class HoneyPackScreen extends AbstractContainerScreen<HoneyPackMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/gui/container/honeypack.png");

    public HoneyPackScreen(HoneyPackMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.imageWidth = 288;
        this.imageHeight = 188;
        inventoryLabelY = this.imageHeight - 9500;
    }

    private void sendButtonClick(int data) {
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, data);
    }

    private GuiEventListener lastClicked;

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        Optional<GuiEventListener> c = getChildAt(mouseX, mouseY);
        if (lastClicked != null && (!(lastClicked instanceof AbstractWidget abstractWidget) || abstractWidget.isValidClickButton(button)) && (c.isEmpty() || !c.get().equals(lastClicked))) {
            lastClicked.mouseReleased(mouseX, mouseY, button);
            lastClicked = null;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    protected void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
        addRenderableWidget(new EvictButton(
                leftPos + 36, topPos + 36,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(0)));
        addRenderableWidget(new EvictButton(
                leftPos + 36, topPos + 54,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(4)));
        addRenderableWidget(new EvictButton(
                leftPos + 36, topPos + 72,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(8)));

        addRenderableWidget(new EvictButton(
                leftPos + 90, topPos + 36,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(1)));
        addRenderableWidget(new EvictButton(
                leftPos + 90, topPos + 54,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(5)));
        addRenderableWidget(new EvictButton(
                leftPos + 90, topPos + 72,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(9)));

        addRenderableWidget(new EvictButton(
                leftPos + 144, topPos + 36,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(2)));
        addRenderableWidget(new EvictButton(
                leftPos + 144, topPos + 54,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(6)));
        addRenderableWidget(new EvictButton(
                leftPos + 144, topPos + 72,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(10)));

        addRenderableWidget(new EvictButton(
                leftPos + 198, topPos + 36,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(3)));
        addRenderableWidget(new EvictButton(
                leftPos + 198, topPos + 54,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(7)));
        addRenderableWidget(new EvictButton(
                leftPos + 198, topPos + 72,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(11)));

        addRenderableWidget(new EvictButton(
                leftPos + 252, topPos + 72,
                302, 0,
                302, 18,
                302, 36,
                evictButton -> sendButtonClick(12)));
    }

    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);
        this.renderTooltip(guiGraphics, i, j);
    }

    protected void renderBg(GuiGraphics guiGraphics, float f, int i, int j) {
        int k = (this.width - this.imageWidth) / 2;
        int l = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(RenderType::guiTextured, TEXTURE, k, l, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 512, 512);
    }

    @Environment(EnvType.CLIENT)
    public class EvictButton extends AbstractButton {
        public boolean selected = false;
        public final int sourceX;
        public final int sourceY;
        public final int selectedX;
        public final int selectedY;
        public final int iconX;
        public final int iconY;
        public final Consumer<EvictButton> onPress;

        protected EvictButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<EvictButton> onPress) {
            super(x, y, 18, 18, CommonComponents.EMPTY);
            this.sourceX = sourceX;
            this.sourceY = sourceY;
            this.selectedX = selectedX;
            this.selectedY = selectedY;
            this.iconX = iconX;
            this.iconY = iconY;
            this.onPress = onPress;
        }

        protected EvictButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<EvictButton> onPress, Component message) {
            super(x, y, 18, 18, message);
            this.sourceX = sourceX;
            this.sourceY = sourceY;
            this.selectedX = selectedX;
            this.selectedY = selectedY;
            this.iconX = iconX;
            this.iconY = iconY;
            this.onPress = onPress;
        }

        @Override
        public void onPress() {
            onPress.accept(this);
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
            selected = true;
            lastClicked = this;
            onPress();
        }

        @Override
        public void onRelease(double mouseX, double mouseY) {
            selected = false;
        }

        @Override
        public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            int x, y;
            active = true;
            if (selected) {
                x = selectedX;
                y = selectedY;
            } else {
                x = sourceX;
                y = sourceY;
            }
            guiGraphics.blit(RenderType::guiTextured, TEXTURE, getX(), getY(), x, y, width, height, 512, 512);
            renderIcon(guiGraphics);
        }

        public void renderIcon(GuiGraphics guiGraphics) {
            guiGraphics.blit(RenderType::guiTextured, TEXTURE, getX(), (selected ? getY() + 1 : getY()), iconX, iconY, 18, 18, 512, 512);
        }

        @Override
        public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            defaultButtonNarrationText(narrationElementOutput);
        }
    }
}
