package net.beecraft.client.renderer;

import net.beecraft.Beecraft;
import net.beecraft.client.renderer.layer.ParaphernaliaModelSet;
import net.fabricmc.fabric.mixin.client.rendering.ModelLayersAccessor;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class ModModelLayers {
    public static final ParaphernaliaModelSet<ModelLayerLocation> PLAYER_PARAPHERNALIA = registerParaphernaliaSet("player");
    public static final ModelLayerLocation HONEY_CONVERTER = register("honey_converter");
    public static final ModelLayerLocation DEFAULT_MOLE = register("mole");
    public static final ModelLayerLocation BAMBOO_MOLE = register("bamboo_mole");
    public static final ModelLayerLocation MUSHROOM_MOLE = register("mushroom_mole");
    public static final ModelLayerLocation VOLCANIC_MOLE = register("volcanic_mole");
    public static final ModelLayerLocation HYPHAE_MOLE = register("hyphae_mole");
    public static final ModelLayerLocation ICY_MOLE = register("icy_mole");
    public static final ModelLayerLocation SPIKY_MOLE = register("spiky_mole");
    public static final ModelLayerLocation GOLD_MOLE = register("gold_mole");
    public static final ModelLayerLocation PISTON_PARTICLE = register("piston_particle");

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
