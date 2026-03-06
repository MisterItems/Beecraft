package net.beecraft.client.data;

import net.beecraft.Beecraft;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;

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
    public static final ModelTemplate POLLEN_11 = create("template_pollen_11", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_12 = create("template_pollen_12", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_13 = create("template_pollen_13", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_14 = create("template_pollen_14", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_15 = create("template_pollen_15", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLLEN_16 = create("template_pollen_16", TextureSlot.TOP, TextureSlot.SIDE);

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
            POLLEN_10,
            POLLEN_11,
            POLLEN_12,
            POLLEN_13,
            POLLEN_14,
            POLLEN_15,
            POLLEN_16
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
