package net.beecraft.client.renderer.layer;

import com.google.common.collect.ImmutableMap;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.util.function.Function;

@Environment(EnvType.CLIENT)
public record ParaphernaliaModelSet<T>(T belt, T gloves) {
    public T get(ParaphernaliaSlot slot) {
        return switch (slot) {
            case BELT -> belt;
            case GLOVES -> gloves;
        };
    }

    public <U> ParaphernaliaModelSet<U> map(Function<? super T, ? extends U> mapper) {
        return new ParaphernaliaModelSet<>(mapper.apply(belt), mapper.apply(gloves));
    }

    public void putFrom(ParaphernaliaModelSet<LayerDefinition> other, ImmutableMap.Builder<T, LayerDefinition> builder) {
        builder.put(belt, other.belt);
        builder.put(gloves, other.gloves);
    }

    public static <M extends HumanoidModel<?>> ParaphernaliaModelSet<M> bake(ParaphernaliaModelSet<ModelLayerLocation> paraphernaliaModelSet, EntityModelSet entityModelSet, Function<ModelPart, M> baker) {
        return paraphernaliaModelSet.map(modelLayerLocation -> baker.apply(entityModelSet.bakeLayer(modelLayerLocation)));
    }
}
