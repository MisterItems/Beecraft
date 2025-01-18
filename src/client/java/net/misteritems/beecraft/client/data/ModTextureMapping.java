package net.misteritems.beecraft.client.data;

import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;

public class ModTextureMapping {
    public static final TextureSlot OVERLAY = TextureSlot.create("overlay");

    public static TextureMapping sculkSlime(ResourceLocation all, ResourceLocation overlay) {
        return new TextureMapping().put(TextureSlot.ALL, all).put(OVERLAY, overlay);
    }
}
