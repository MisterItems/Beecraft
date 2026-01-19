package net.beecraft.client.renderer;

import net.beecraft.Beecraft;
import net.beecraft.client.renderer.layer.ParaphernaliaModelSet;
import net.fabricmc.fabric.mixin.client.rendering.ModelLayersAccessor;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class ModModelLayers {
    public static final ParaphernaliaModelSet<ModelLayerLocation> PLAYER_PARAPHERNALIA = registerParaphernaliaSet("player");
    public static final ModelLayerLocation HONEY_CONVERTER = register("honey_converter");
//    public static final ParaphernaliaModelSet<ModelLayerLocation> PLAYER_SLIM_PARAPHERNALIA = registerParaphernaliaSet("player_slim");

    private static ModelLayerLocation register(String path) {
        return register(path, "main");
    }

    private static ModelLayerLocation register(String path, String model) {
        ModelLayerLocation location = createLocation(path, model);
        if (!ModelLayersAccessor.getLayers().add(location))
            throw new IllegalStateException("Duplicate registration for " + location);
        else return location;
    }

    private static ModelLayerLocation createLocation(String path, String model) {
        return new ModelLayerLocation(Beecraft.id(path), model);
    }

    private static ParaphernaliaModelSet<ModelLayerLocation> registerParaphernaliaSet(String path) {
        return new ParaphernaliaModelSet<>(register(path, "belt"), register(path, "gloves"));
    }
}
