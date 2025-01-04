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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.menu.TradeMenu;

import java.util.Optional;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class TradeScreen extends AbstractContainerScreen<TradeMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/gui/container/trade.png");

    public TradeScreen(TradeMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageHeight = 222;
        this.inventoryLabelY = this.imageHeight - 94;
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

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(new IconButton(
                leftPos + 7, topPos + 107,
                238, 0,
                238, 18,
                238, 36,
                button -> minecraft.player.closeContainer()));
        addRenderableWidget(new TradeAcceptButton(
                leftPos + 61, topPos + 107,
                238, 0,
                238, 18,
                238, 54,
                button -> sendButtonClick(0)));
        addRenderableWidget(new IsAcceptedButton(
                leftPos + 97, topPos + 107,
                238, 0,
                238, 18,
                238, 54,
                button -> {
                }));
    }

    private void sendButtonClick(int data) {
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, data);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        renderBackground(guiGraphics, i, j, f);
        super.render(guiGraphics, i, j, f);
        renderTooltip(guiGraphics, i, j);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float f, int i, int j) {
        int k = leftPos;
        int l = topPos;
        guiGraphics.blit(RenderType::guiTextured, TEXTURE, k, l, 0, 0, imageWidth, imageHeight, 256, 256);
    }

    @Environment(EnvType.CLIENT)
    public class IsAcceptedButton extends IconButton {
        protected IsAcceptedButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress) {
            super(x, y, sourceX, sourceY, selectedX, selectedY, iconX, iconY, onPress);
        }

        protected IsAcceptedButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress, Component message) {
            super(x, y, sourceX, sourceY, selectedX, selectedY, iconX, iconY, onPress, message);
        }

        @Override
        public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
//            active = menu.tradeTime() >= menu.maxTradeTime();
            selected = menu.isSelf() ? menu.otherConfirm() : menu.selfConfirm();
            if (active) super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
//            else guiGraphics.drawString(font, Component.literal(String.valueOf(Mth.ceil(menu.tradeTime() * 0.05F))), getX() + 6, getY() + 6, 0x404040, false);
        }

        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            return false;
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
        }

        @Override
        public void onRelease(double mouseX, double mouseY) {
        }
    }

    @Environment(EnvType.CLIENT)
    public class TradeAcceptButton extends IconButton {
        protected TradeAcceptButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress) {
            super(x, y, sourceX, sourceY, selectedX, selectedY, iconX, iconY, onPress);
        }

        protected TradeAcceptButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress, Component message) {
            super(x, y, sourceX, sourceY, selectedX, selectedY, iconX, iconY, onPress, message);
        }

        @Override
        public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            active = menu.tradeTime() >= menu.maxTradeTime();
            selected = menu.isSelf() ? menu.selfConfirm() : menu.otherConfirm();
            if (active) super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
            else guiGraphics.drawString(font, Component.literal(String.valueOf(Mth.ceil(menu.tradeTime() * 0.05F))), getX() + 6, getY() + 6, 0x404040, false);
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
            lastClicked = this;
            onPress();
        }

        @Override
        public void onRelease(double mouseX, double mouseY) {
        }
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
            this(x, y, sourceX, sourceY, selectedX, selectedY, iconX, iconY, onPress, CommonComponents.EMPTY);
        }

        protected IconButton(int x, int y, int sourceX, int sourceY, int selectedX, int selectedY, int iconX, int iconY, Consumer<IconButton> onPress, Component message) {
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
            guiGraphics.blit(RenderType::guiTextured, TEXTURE, getX(), getY(), x, y, width, height, 256, 256);
            renderIcon(guiGraphics);
        }

        public void renderIcon(GuiGraphics guiGraphics) {
            guiGraphics.blit(RenderType::guiTextured, TEXTURE, getX(), (selected ? getY() + 1 : getY()), iconX, iconY, 18, 18, 256, 256);
        }

        @Override
        public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
            defaultButtonNarrationText(narrationElementOutput);
        }
    }
}