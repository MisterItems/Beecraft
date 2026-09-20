package net.beecraft.client.renderer.entity.bee;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.client.BeecraftClient;
import net.beecraft.entity.BeeType;
import net.beecraft.entity.custom.BeecraftBee;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.resources.Identifier;

import java.util.EnumMap;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class BeecraftBeeRenderer extends AgeableMobRenderer<BeecraftBee, BeecraftBeeRenderState, BeecraftBeeModel> {
    private final Map<BeeType, Identifier> textures;

    public BeecraftBeeRenderer(EntityRendererProvider.Context context) {
        super(context, new BeecraftBeeModel(context.bakeLayer(ModelLayers.BEE)), new BeecraftBeeModel(context.bakeLayer(ModelLayers.BEE_BABY)), 0.4F);
        textures = createTextureMap();
    }

    public static EnumMap<BeeType, Identifier> createTextureMap() {
        EnumMap<BeeType, Identifier> map = new EnumMap<>(BeeType.class);
        for (BeeType type : BeeType.values()) map.put(type, Beecraft.id("textures/entity/bee/" + type.getSerializedName() + "_bee.png"));
        return map;
    }

    public Identifier getTextureLocation(BeecraftBeeRenderState renderState) {
        return textures.get(renderState.beeType);
    }

    @Override
    public void extractRenderState(BeecraftBee entity, BeecraftBeeRenderState gig, float f) {
        super.extractRenderState(entity, gig, f);
        gig.beeType = entity.getBeeType();
    }

    @Override
    public void submit(BeecraftBeeRenderState livingEntityRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        float beeScale = BeecraftClient.config.beeScale.value;
        poseStack.scale(beeScale, beeScale, beeScale);
        super.submit(livingEntityRenderState, poseStack, submitNodeCollector, cameraRenderState);
        poseStack.popPose();
    }

    public BeecraftBeeRenderState createRenderState() {
        return new BeecraftBeeRenderState();
    }
}

