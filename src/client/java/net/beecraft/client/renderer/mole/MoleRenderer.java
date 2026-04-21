package net.beecraft.client.renderer.mole;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.mole.model.MoleModel;
import net.beecraft.entity.custom.mole.Mole;
import net.beecraft.entity.custom.mole.MoleAi;
import net.beecraft.util.MoleType;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.variant.ModelAndTexture;

import java.util.EnumMap;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class MoleRenderer extends MobRenderer<Mole, MoleRenderState, MoleModel> {
    private final Map<MoleType, ModelAndTexture<MoleModel>> models;

    public MoleRenderer(EntityRendererProvider.Context context) {
        super(context, new MoleModel(context.bakeLayer(ModModelLayers.DEFAULT_MOLE)), 0.25F);
        this.models = bakeModels(context);
    }

    private static Map<MoleType, ModelAndTexture<MoleModel>> bakeModels(EntityRendererProvider.Context context) {
        return bakeModels(
                context.bakeLayer(ModModelLayers.DEFAULT_MOLE),
                context.bakeLayer(ModModelLayers.BAMBOO_MOLE),
                context.bakeLayer(ModModelLayers.MUSHROOM_MOLE),
                context.bakeLayer(ModModelLayers.VOLCANIC_MOLE),
                context.bakeLayer(ModModelLayers.HYPHAE_MOLE),
                context.bakeLayer(ModModelLayers.ICY_MOLE),
                context.bakeLayer(ModModelLayers.SPIKY_MOLE),
                context.bakeLayer(ModModelLayers.GOLD_MOLE)
        );
    }

    public static Map<MoleType, ModelAndTexture<MoleModel>> bakeModels(ModelPart modelPart, ModelPart modelPart2, ModelPart modelPart3, ModelPart modelPart4, ModelPart modelPart5, ModelPart modelPart6, ModelPart modelPart7, ModelPart modelPart8) {
        return new EnumMap<>(
                Map.of(
                        MoleType.GRASSLANDS, new ModelAndTexture<>(new MoleModel(modelPart), Beecraft.id("entity/mole/grasslands")),
                        MoleType.BAMBOO, new ModelAndTexture<>(new MoleModel(modelPart2), Beecraft.id("entity/mole/bamboo")),
                        MoleType.MUSHROOM, new ModelAndTexture<>(new MoleModel(modelPart3), Beecraft.id("entity/mole/mushroom")),
                        MoleType.VOLCANIC, new ModelAndTexture<>(new MoleModel(modelPart4), Beecraft.id("entity/mole/volcanic")),
                        MoleType.HYPHAE, new ModelAndTexture<>(new MoleModel(modelPart5), Beecraft.id("entity/mole/hyphae")),
                        MoleType.ICY, new ModelAndTexture<>(new MoleModel(modelPart6), Beecraft.id("entity/mole/icy")),
                        MoleType.SPIKY, new ModelAndTexture<>(new MoleModel(modelPart7), Beecraft.id("entity/mole/spiky")),
                        MoleType.YIN, new ModelAndTexture<>(new MoleModel(modelPart), Beecraft.id("entity/mole/yin")),
                        MoleType.YANG, new ModelAndTexture<>(new MoleModel(modelPart), Beecraft.id("entity/mole/yang")),
                        MoleType.GOLD, new ModelAndTexture<>(new MoleModel(modelPart), Beecraft.id("entity/mole/gold"))
                )
        );
    }

    public Identifier getTextureLocation(MoleRenderState renderState) {
        return renderState.moleType == null ? MissingTextureAtlasSprite.getLocation() : models.get(renderState.moleType).asset().texturePath();
    }

    public MoleRenderState createRenderState() {
        return new MoleRenderState();
    }

    public void extractRenderState(Mole mole, MoleRenderState renderState, float partialTick) {
        super.extractRenderState(mole, renderState, partialTick);
        renderState.moleType = mole.getMoleType();
        long diggingStart = mole.getDiggingStart();
        long pickupTime = mole.getPickupTime();
        renderState.temperature = pickupTime == Long.MAX_VALUE ? 1.0F : Math.clamp((pickupTime - mole.level().getGameTime() - partialTick) / Mole.PICKUP_TIME, 0.0F, 1.0F);
        renderState.digTime = diggingStart == Long.MAX_VALUE ? 0 : (mole.level().getGameTime() - diggingStart + partialTick);
    }

    public void submit(MoleRenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        if (renderState.moleType != null) {
            this.model = this.models.get(renderState.moleType).model();
            poseStack.pushPose();
            poseStack.translate(0, -renderState.digTime / MoleAi.DIG_DURATION, 0);
            super.submit(renderState, poseStack, submitNodeCollector, cameraRenderState);
            poseStack.popPose();
        }
    }

    @Override
    protected int getBlockLightLevel(Mole entity, BlockPos pos) {
        int blockLightLevel = super.getBlockLightLevel(entity, pos);
        float gameTime = entity.level().getGameTime();
        long pickupTime = entity.getPickupTime();
        float temperature = pickupTime == Long.MAX_VALUE ? 1.0F : Math.clamp((pickupTime - gameTime) / Mole.PICKUP_TIME, 0.0F, 1.0F);
        return Mth.ceil(Mth.lerp(temperature, 15, blockLightLevel));
    }

    @Override
    protected int getModelTint(MoleRenderState renderState) {
        float coldness = 1.0F - renderState.temperature;
        return coldness >= 1.0F ? -1 : ARGB.colorFromFloat(1.0F, Mth.lerp(coldness, 1.0F, 1.0F), Mth.lerp(coldness, 0.5F, 1.0F), Mth.lerp(coldness, 0.25F, 1.0F));
    }
}
