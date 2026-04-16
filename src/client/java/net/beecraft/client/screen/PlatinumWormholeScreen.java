package net.beecraft.client.screen;

import net.beecraft.Beecraft;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;

@Environment(EnvType.CLIENT)
public class PlatinumWormholeScreen extends ContainerScreen {
    private static final Identifier TEXTURE = Beecraft.id("textures/gui/container/platinum_wormhole.png");

    public PlatinumWormholeScreen(ChestMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.imageHeight = 114 + menu.getRowCount() * 18;
        imageWidth = 248;
        this.inventoryLabelY = this.imageHeight - 94;
        this.inventoryLabelX += 36;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, i, j, 0.0F, 0.0F, this.imageWidth, menu.getRowCount() * 18 + 17, 256, 256);
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, i, j + menu.getRowCount() * 18 + 17, 0.0F, 126.0F, this.imageWidth, 96, 256, 256);
    }
}
