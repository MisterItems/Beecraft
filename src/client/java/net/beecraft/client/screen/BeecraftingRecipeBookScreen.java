package net.beecraft.client.screen;

import net.beecraft.Beecraft;
import net.beecraft.client.screen.widget.IconButton;
import net.beecraft.menu.BeecraftingRecipeBookMenu;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

@Environment(EnvType.CLIENT)
public class BeecraftingRecipeBookScreen extends AbstractContainerScreen<BeecraftingRecipeBookMenu> {
    private static final Identifier TEXTURE_LOCATION = Beecraft.id("textures/gui/container/beecrafting_recipe_book.png");

    public BeecraftingRecipeBookScreen(BeecraftingRecipeBookMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        imageHeight = 202;
        inventoryLabelY = imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(new IconButton(TEXTURE_LOCATION, 256, 256, 22, 22,
                leftPos + 46, topPos + 15,
                234, 0,
                234, 22,
                234, 44,
                button -> sendButtonClick(0)));
        addRenderableWidget(new IconButton(TEXTURE_LOCATION, 256, 256, 22, 22,
                leftPos + 108, topPos + 15,
                234, 0,
                234, 22,
                234, 66,
                button -> sendButtonClick(1)));
    }

    private void sendButtonClick(int data) {
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, data);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
        guiGraphics.drawString(this.font, "Page " + (menu.currentPageData.get() + 1), leftPos + titleLabelX, topPos + 42, 0xff404040, false);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int left = leftPos;
        int halfHeight = (height - imageHeight) / 2;
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE_LOCATION, left, halfHeight, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
    }
}