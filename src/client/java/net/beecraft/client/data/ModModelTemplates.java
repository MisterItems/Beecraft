package net.beecraft.client.data;

import net.beecraft.Beecraft;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;

import java.util.Optional;

public class ModModelTemplates {
    public static final ModelTemplate[] POLLEN_TEMPLATES = new ModelTemplate[]{
            create("template_pollen_1", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_2", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_3", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_4", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_5", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_6", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_7", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_8", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_9", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_10", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_11", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_12", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_13", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_14", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_15", TextureSlot.TOP, TextureSlot.SIDE),
            create("template_pollen_16", TextureSlot.TOP, TextureSlot.SIDE)
    };

    public static final ModelTemplate[] OVERLAY_POLLEN_TEMPLATES = new ModelTemplate[]{
            create("template_pollen_1_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_2_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_3_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_4_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_5_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_6_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_7_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_8_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_9_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_10_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_11_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_12_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_13_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_14_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_15_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_16_overlay", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY)
    };

    public static final ModelTemplate[] OVERLAY_POLLEN_TEMPLATES_EMISSIVE = new ModelTemplate[]{
            create("template_pollen_1_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_2_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_3_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_4_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_5_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_6_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_7_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_8_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_9_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_10_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_11_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_12_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_13_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_14_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_15_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY),
            create("template_pollen_16_overlay_emissive", TextureSlot.TOP, TextureSlot.SIDE, ModTextureMapping.OVERLAY)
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

    public static final ModelTemplate HONEY_CONVERTER = create("template_honey_converter", TextureSlot.PARTICLE);

    public static final ModelTemplate HONEY_ATM_TOP = create("template_honey_atm_top", TextureSlot.TEXTURE, TextureSlot.PARTICLE);
    public static final ModelTemplate HONEY_ATM_BOTTOM = create("template_honey_atm_bottom", TextureSlot.TEXTURE, TextureSlot.PARTICLE);
    public static final ModelTemplate HONEY_ATM_SIDE = create("template_honey_atm_side", TextureSlot.TEXTURE, TextureSlot.PARTICLE);

    public static final ModelTemplate BLENDER_BOTTOM = create("template_blender_bottom", TextureSlot.TEXTURE, TextureSlot.PARTICLE);
    public static final ModelTemplate BLENDER_SIDE = create("template_blender_side", TextureSlot.TEXTURE, TextureSlot.PARTICLE);

    public static final ModelTemplate RUNE_TABLE = create("template_rune_table", TextureSlot.TEXTURE, TextureSlot.PARTICLE);

    public static final ModelTemplate BEECRAFTING_RECIPE_BOOK_BLOCK = create("template_beecrafting_recipe_book", TextureSlot.TEXTURE, TextureSlot.PARTICLE);

    public static final ModelTemplate MOLEHILL_FRESH = create("template_molehill_fresh", TextureSlot.TEXTURE);

    public static final ModelTemplate MOLEHILL_DISAPPEARING = create("template_molehill_disappearing", TextureSlot.TEXTURE);

    public static final ModelTemplate WEATHER_FORECAST = create("template_weather_forecast", TextureSlot.TEXTURE);

    public static final ModelTemplate MOLE = createItem("template_mole");

    private static ModelTemplate create(TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.empty(), Optional.empty(), textureSlots);
    }

    private static ModelTemplate create(String string, TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.of(Beecraft.id("block/" + string)), Optional.empty(), textureSlots);
    }

    private static ModelTemplate createItem(String string, TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.of(Beecraft.id("item/" + string)), Optional.empty(), textureSlots);
    }

    private static ModelTemplate create(String string, String string2, TextureSlot... textureSlots) {
        return new ModelTemplate(Optional.of(Beecraft.id("block/" + string)), Optional.of(string2), textureSlots);
    }
}
