package net.beecraft.client.screen;

import net.beecraft.Beecraft;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.client.screen.widget.IconTooltipWidget;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.function.Function;

@Environment(EnvType.CLIENT)
public class StatsViewerScreen extends Screen {
    private static final Identifier TEXTURE = Beecraft.id("textures/gui/screen/stats_viewer.png");
    private final Player player;
    private float oMouseX;
    private float oMouseY;
    private int leftPos;
    private int topPos;
    private int imageWidth = 208;
    private int imageHeight = 123;

    public static final NumberFormat DECIMAL_FORMAT = new DecimalFormat("#,###");

    static {
        DECIMAL_FORMAT.setMinimumFractionDigits(0);
        DECIMAL_FORMAT.setMaximumFractionDigits(2);
    }

    public StatsViewerScreen(Player player) {
        super(Component.literal("Stats"));
        this.player = player;
    }

    @Override
    protected void init() {
        this.leftPos = (this.width - this.imageWidth) / 2;
        this.topPos = (this.height - this.imageHeight) / 2;

        addRenderableWidget(new IconTooltipWidget(leftPos + 85, topPos + 20, 16, 16, TEXTURE, 256, 256, 0, 192,
                () -> textForAttribute(ModAttributes.POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("The sinister description!").withStyle(ChatFormatting.GRAY)
                )));
    }

    public static MutableComponent textForAttribute(Holder<Attribute> attribute, Function<Holder<Attribute>, MutableComponent> formatValue) {
        return Component.translatable(attribute.value().getDescriptionId()).append(": ").append(formatValue.apply(attribute).withStyle(ChatFormatting.YELLOW));
    }

    public MutableComponent formatAdditivePercentage(Holder<Attribute> attribute) {
        return Component.literal("+").append(DECIMAL_FORMAT.format(player.getAttributes().getValue(attribute) * 100.0)).append("%");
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
        int startX = left + 8;
        int startY = top + 17;
        int endX = left + 77;
        int endY = top + 115;
        InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics, startX, startY, endX, endY, 40, 0.0625F, this.oMouseX, this.oMouseY, player);
    }
}
