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
import net.minecraft.client.input.KeyEvent;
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
        super(Component.literal("Your Stats"));
        this.player = player;
    }

    @Override
    protected void init() {
        this.leftPos = (this.width - this.imageWidth) / 2;
        this.topPos = (this.height - this.imageHeight) / 2;

        addRenderableWidget(new IconTooltipWidget(leftPos + 85, topPos + 20, 16, 16, TEXTURE, 256, 256, 0, 192,
                () -> textForAttribute(ModAttributes.POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from any flower").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 103, topPos + 20, 16, 16, TEXTURE, 256, 256, 16, 192,
                () -> textForAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants the chance to double collected pollen").withStyle(ChatFormatting.GRAY),
                        Component.literal("(Caps at +100%)").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 85, topPos + 38, 16, 16, TEXTURE, 256, 256, 32, 192,
                () -> textForAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants the chance to instantly convert pollen").withStyle(ChatFormatting.GRAY),
                        Component.literal("into honey").withStyle(ChatFormatting.GRAY),
                        Component.literal("(Caps at +100%)").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 103, topPos + 38, 16, 16, TEXTURE, 256, 256, 48, 192,
                () -> textForAttribute(ModAttributes.HONEY_FROM_SLIME, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants the chance to get more honey from").withStyle(ChatFormatting.GRAY),
                        Component.literal("breaking slime layers").withStyle(ChatFormatting.GRAY)
                )));

        addRenderableWidget(new IconTooltipWidget(leftPos + 130, topPos + 20, 16, 16, TEXTURE, 256, 256, 0, 208,
                () -> textForAttribute(ModAttributes.WHITE_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from white flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 148, topPos + 20, 16, 16, TEXTURE, 256, 256, 16, 208,
                () -> textForAttribute(ModAttributes.YELLOW_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from yellow flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 166, topPos + 20, 16, 16, TEXTURE, 256, 256, 32, 208,
                () -> textForAttribute(ModAttributes.GREEN_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from green flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 184, topPos + 20, 16, 16, TEXTURE, 256, 256, 48, 208,
                () -> textForAttribute(ModAttributes.PINK_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from pink flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 130, topPos + 38, 16, 16, TEXTURE, 256, 256, 64, 208,
                () -> textForAttribute(ModAttributes.PURPLE_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from purple flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 148, topPos + 38, 16, 16, TEXTURE, 256, 256, 80, 208,
                () -> textForAttribute(ModAttributes.BLUE_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from blue flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 166, topPos + 38, 16, 16, TEXTURE, 256, 256, 96, 208,
                () -> textForAttribute(ModAttributes.RED_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from red flowers").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 184, topPos + 38, 16, 16, TEXTURE, 256, 256, 112, 208,
                () -> textForAttribute(ModAttributes.ORANGE_POLLEN, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants bonus pollen from orange flowers").withStyle(ChatFormatting.GRAY)
                )));

        addRenderableWidget(new IconTooltipWidget(leftPos + 85, topPos + 65, 16, 16, TEXTURE, 256, 256, 0, 224,
                () -> textForAttribute(ModAttributes.FRUIT_CHANCE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a higher chance to drop fruits").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 103, topPos + 65, 16, 16, TEXTURE, 256, 256, 16, 224,
                () -> textForAttribute(ModAttributes.RARE_FRUIT_CHANCE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a higher chance to drop rare fruits").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 121, topPos + 65, 16, 16, TEXTURE, 256, 256, 32, 224,
                () -> textForAttribute(ModAttributes.SEEDLING_CHANCE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a higher chance to spawn seedlings").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 85, topPos + 83, 16, 16, TEXTURE, 256, 256, 48, 224,
                () -> textForAttribute(ModAttributes.SEEDLING_BONUS, this::formatAdditive),
                List.of(
                        Component.literal("Grants more drops from seedlings").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 103, topPos + 83, 16, 16, TEXTURE, 256, 256, 64, 224,
                () -> textForAttribute(ModAttributes.SEEDLING_DUPE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a chance to duplicate a seedling").withStyle(ChatFormatting.GRAY),
                        Component.literal("(Caps at +100%)").withStyle(ChatFormatting.GRAY)
                )));

        addRenderableWidget(new IconTooltipWidget(leftPos + 148, topPos + 65, 16, 16, TEXTURE, 256, 256, 0, 240,
                () -> textForAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a chance to trigger tokens multiple times").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 166, topPos + 65, 16, 16, TEXTURE, 256, 256, 16, 240,
                () -> textForAttribute(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a chance to trigger redstone tokens").withStyle(ChatFormatting.GRAY),
                        Component.literal("multiple times").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 182, topPos + 65, 16, 16, TEXTURE, 256, 256, 32, 240,
                () -> textForAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants a chance to trigger tool breaking twice").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 148, topPos + 83, 16, 16, TEXTURE, 256, 256, 48, 240,
                () -> textForAttribute(ModAttributes.REPEATER_ABILITY_BONUS, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Improves how much more pollen the repeater").withStyle(ChatFormatting.GRAY),
                        Component.literal("token collects").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 166, topPos + 83, 16, 16, TEXTURE, 256, 256, 64, 240,
                () -> textForAttribute(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Improves the multiplier of redstone layers").withStyle(ChatFormatting.GRAY),
                        Component.literal("on the pollen below them").withStyle(ChatFormatting.GRAY)
                )));
        addRenderableWidget(new IconTooltipWidget(leftPos + 184, topPos + 83, 16, 16, TEXTURE, 256, 256, 80, 240,
                () -> textForAttribute(ModAttributes.BOMB_ABILITY_BONUS, this::formatAdditivePercentage),
                List.of(
                        Component.literal("Grants extra pollen from bomb tokens").withStyle(ChatFormatting.GRAY)
                )));
    }

    public static MutableComponent textForAttribute(Holder<Attribute> attribute, Function<Holder<Attribute>, MutableComponent> formatValue) {
        return Component.translatable(attribute.value().getDescriptionId()).append(": ").append(formatValue.apply(attribute).withStyle(ChatFormatting.YELLOW));
    }

    public MutableComponent formatAdditivePercentage(Holder<Attribute> attribute) {
        return Component.literal("+").append(DECIMAL_FORMAT.format(player.getAttributes().getValue(attribute) * 100.0)).append("%");
    }

    public MutableComponent formatAdditive(Holder<Attribute> attribute) {
        return Component.literal("+").append(DECIMAL_FORMAT.format(player.getAttributes().getValue(attribute)));
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (minecraft.options.keyInventory.matches(event)) {
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.oMouseX = mouseX;
        this.oMouseY = mouseY;
        guiGraphics.drawString(this.font, this.title, leftPos + 8, topPos + 6, -12566464, false);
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
