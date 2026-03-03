package net.beecraft.client.screen;

import net.beecraft.client.screen.widget.IconTooltipWidget;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

@Environment(EnvType.CLIENT)
public class StatsViewerScreen extends Screen {
    private static final Identifier TEXTURE = Identifier.withDefaultNamespace("textures/gui/container/crafting_table.png");
    private final Player player;
    private float oMouseX;
    private float oMouseY;
    private int leftPos;
    private int topPos;
    private int imageWidth = 176;
    private int imageHeight = 166;

    public StatsViewerScreen(Player player) {
        super(Component.literal("Stats"));
        this.player = player;
    }

    @Override
    protected void init() {
        this.leftPos = (this.width - this.imageWidth) / 2;
        this.topPos = (this.height - this.imageHeight) / 2;

        addRenderableWidget(new IconTooltipWidget(leftPos + 46, topPos + 15, 22, 22,
                Component.literal("Huge Rens"), TEXTURE, 256, 256, 234, 0));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.oMouseX = mouseX;
        this.oMouseY = mouseY;
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        int left = this.leftPos;
        int top = this.topPos;
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, left, top, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
        int startX = left + imageWidth / 2;
        int startY = top + imageHeight / 2;
        int modelWidth = 49;
        int modelHeight = 70;
        InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics, startX - modelWidth / 2, startY - modelHeight / 2, startX + modelWidth / 2, startY + modelHeight / 2, 30, 0.0625F, this.oMouseX, this.oMouseY, player);
    }
}
