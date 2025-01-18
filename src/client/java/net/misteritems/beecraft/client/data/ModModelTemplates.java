package net.misteritems.beecraft.client.data;

import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;
import net.misteritems.beecraft.Beecraft;

import java.util.Optional;

public class ModModelTemplates {
    public static final ModelTemplate POLLEN_1 = create("template_pollen_1", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_2 = create("template_pollen_2", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_3 = create("template_pollen_3", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_4 = create("template_pollen_4", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_5 = create("template_pollen_5", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_6 = create("template_pollen_6", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_7 = create("template_pollen_7", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_8 = create("template_pollen_8", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_9 = create("template_pollen_9", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_10 = create("template_pollen_10", TextureSlot.TOP, TextureSlot.SIDE);

    public static final ModelTemplate[] POLLEN_TEMPLATES = new ModelTemplate[]{
            POLLEN_1,
            POLLEN_2,
            POLLEN_3,
            POLLEN_4,
            POLLEN_5,
            POLLEN_6,
            POLLEN_7,
            POLLEN_8,
            POLLEN_9,
            POLLEN_10
    };

    public static final ModelTemplate SLIME_LAYER_1 = create("template_slime_layer_1", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_2 = create("template_slime_layer_2", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_3 = create("template_slime_layer_3", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_4 = create("template_slime_layer_4", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_5 = create("template_slime_layer_5", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_6 = create("template_slime_layer_6", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_7 = create("template_slime_layer_7", TextureSlot.ALL);
    public static final ModelTemplate SLIME_LAYER_8 = create("template_slime_layer_8", TextureSlot.ALL);

    public static final ModelTemplate OVERLAY_SLIME_LAYER_1 = create("template_overlay_slime_layer_1", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_2 = create("template_overlay_slime_layer_2", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_3 = create("template_overlay_slime_layer_3", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_4 = create("template_overlay_slime_layer_4", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_5 = create("template_overlay_slime_layer_5", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_6 = create("template_overlay_slime_layer_6", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_7 = create("template_overlay_slime_layer_7", TextureSlot.ALL, ModTextureMapping.OVERLAY);
    public static final ModelTemplate OVERLAY_SLIME_LAYER_8 = create("template_overlay_slime_layer_8", TextureSlot.ALL, ModTextureMapping.OVERLAY);

    public static final ModelTemplate[] SLIME_LAYERS = new ModelTemplate[]{
            SLIME_LAYER_1,
            SLIME_LAYER_2,
            SLIME_LAYER_3,
            SLIME_LAYER_4,
            SLIME_LAYER_5,
            SLIME_LAYER_6,
            SLIME_LAYER_7,
            SLIME_LAYER_8
    };
    public static final ModelTemplate[] OVERLAY_SLIME_LAYERS = new ModelTemplate[]{
            OVERLAY_SLIME_LAYER_1,
            OVERLAY_SLIME_LAYER_2,
            OVERLAY_SLIME_LAYER_3,
            OVERLAY_SLIME_LAYER_4,
            OVERLAY_SLIME_LAYER_5,
            OVERLAY_SLIME_LAYER_6,
            OVERLAY_SLIME_LAYER_7,
            OVERLAY_SLIME_LAYER_8
    };

    public static final ModelTemplate LARGE_HANDHELD_ITEM = createItem("large_handheld", TextureSlot.LAYER0);

    public static final ModelTemplate REDSTONE_LAYER = create("template_redstone_layer", TextureSlot.ALL);

    public static final ModelTemplate ATOMIC_LAYER = create("template_atomic_layer", TextureSlot.ALL);

    public static final ModelTemplate SEEDLING = create("template_seedling", TextureSlot.ALL);

    public static final ModelTemplate TOKEN = create("template_token", TextureSlot.ALL);

    private static ModelTemplate create(TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.empty(), Optional.empty(), textureSlots);
    }

    private static ModelTemplate create(String string, TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "block/" + string)), Optional.empty(), textureSlots);
    }

    private static ModelTemplate createItem(String string, TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "item/" + string)), Optional.empty(), textureSlots);
    }

    private static ModelTemplate create(String string, String string2, TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "block/" + string)), Optional.of(string2), textureSlots);
    }
}
