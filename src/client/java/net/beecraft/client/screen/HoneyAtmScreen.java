package net.beecraft.client.screen;

import net.beecraft.Beecraft;
import net.beecraft.menu.HoneyAtmMenu;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.payload.AtmCondensePayload;
import net.beecraft.networking.payload.AtmLiquifyPayload;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

@Environment(EnvType.CLIENT)
public class HoneyAtmScreen extends AbstractContainerScreen<HoneyAtmMenu> {
    private static final Identifier TEXTURE = Beecraft.id("textures/gui/screen/honey_atm.png");
    public static final Component CONDENSE = Component.literal("Condense");
    public static final Component LIQUIFY = Component.literal("Liquify");
    public static final Component CONDENSE_ALL = Component.literal("Condense All");
    public static final Component LIQUIFY_ALL = Component.literal("Liquify All");
    public static final Component ADD_UP = Component.literal("Add up Honey");

    public HoneyAtmScreen(HoneyAtmMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageHeight = 126;
        this.imageWidth = 226;
        this.inventoryLabelY = this.imageHeight - 94;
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

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, -12566464, false);
    }

    private EditBox toCondense;
    private EditBox toLiquify;

    @Override
    protected void init() {
        super.init();

        addRenderableWidget(Button.builder(CONDENSE, button -> {
                    String value = toCondense.getValue();
                    if (!value.isEmpty()) ClientPlayNetworking.send(new AtmCondensePayload(Integer.parseInt(value)));
                })
                .bounds(leftPos + 8, topPos + 24, 80, 16)
                .build());

        toCondense = new EditBox(font, leftPos + 96, topPos + 24, 64, 16, Component.literal("Condense"));
        toCondense.setFilter(s -> s.isEmpty() || s.matches("[0-9]+\\d*$"));
        toCondense.setTextColor(-1);
        toCondense.setTextColorUneditable(-1);
        toCondense.setInvertHighlightedTextColor(false);
        toCondense.setBordered(true);
        toCondense.setMaxLength(9);
        toCondense.setValue("");
        addRenderableWidget(toCondense);

        addRenderableWidget(Button.builder(LIQUIFY, button -> {
                    String value = toLiquify.getValue();
                    if (!value.isEmpty()) ClientPlayNetworking.send(new AtmLiquifyPayload(Integer.parseInt(value)));
                })
                .bounds(leftPos + 8, topPos + 63, 80, 16)
                .build());

        toLiquify = new EditBox(font, leftPos + 96, topPos + 63, 64, 16, Component.literal("Liquify"));
        toLiquify.setFilter(s -> s.isEmpty() || s.matches("[0-9]+\\d*$"));
        toLiquify.setTextColor(-1);
        toLiquify.setTextColorUneditable(-1);
        toLiquify.setInvertHighlightedTextColor(false);
        toLiquify.setBordered(true);
        toLiquify.setMaxLength(9);
        toLiquify.setValue("");
        addRenderableWidget(toLiquify);


        addRenderableWidget(Button.builder(CONDENSE_ALL, button -> {
                    ClientPlayNetworking.send(new AtmCondensePayload(Integer.MAX_VALUE));

                })
                .bounds(leftPos + 8, topPos + 40, 80, 16)
                .build());
        addRenderableWidget(Button.builder(LIQUIFY_ALL, button -> {
                    ClientPlayNetworking.send(new AtmLiquifyPayload(Integer.MAX_VALUE));
                })
                .bounds(leftPos + 8, topPos + 79, 80, 16)
                .build());


        addRenderableWidget(Button.builder(ADD_UP, button -> {
//                    ClientPlayNetworking.send(new AtmLiquifyPayload(Integer.MAX_VALUE));
                })
                .bounds(leftPos + 8, topPos + 102, 80, 16)
                .build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);
        renderTooltip(guiGraphics, i, j);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float f, int i, int j) {
        int k = leftPos;
        int l = topPos;
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, k, l, 0, 0, imageWidth, imageHeight, 256, 256);
    }
}