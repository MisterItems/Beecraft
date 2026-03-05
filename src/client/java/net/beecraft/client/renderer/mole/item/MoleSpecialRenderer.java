package net.beecraft.client.renderer.mole.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.mole.MoleRenderer;
import net.beecraft.client.renderer.mole.model.MoleModel;
import net.beecraft.item.component.ModComponents;
import net.beecraft.util.MoleType;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.entity.variant.ModelAndTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class MoleSpecialRenderer implements SpecialModelRenderer<MoleType> {
    private final Map<MoleType, ModelAndTexture<MoleModel>> models;

    public MoleSpecialRenderer(SpecialModelRenderer.BakingContext context) {
        this.models = bakeModels(context);
    }

    public static Map<MoleType, ModelAndTexture<MoleModel>> bakeModels(SpecialModelRenderer.BakingContext context) {
        EntityModelSet entityModelSet = context.entityModelSet();
        return MoleRenderer.bakeModels(
                entityModelSet.bakeLayer(ModModelLayers.DEFAULT_MOLE),
                entityModelSet.bakeLayer(ModModelLayers.BAMBOO_MOLE),
                entityModelSet.bakeLayer(ModModelLayers.MUSHROOM_MOLE),
                entityModelSet.bakeLayer(ModModelLayers.VOLCANIC_MOLE),
                entityModelSet.bakeLayer(ModModelLayers.HYPHAE_MOLE),
                entityModelSet.bakeLayer(ModModelLayers.ICY_MOLE),
                entityModelSet.bakeLayer(ModModelLayers.SPIKY_MOLE)
        );
    }

    @Override
    public void submit(@Nullable MoleType argument, ItemDisplayContext displayContext, PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 1.75F, 0.5F);
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        ModelAndTexture<MoleModel> modelAndTexture = models.get(argument != null ? argument : MoleType.GRASSLANDS);
        MoleModel model = modelAndTexture.model();
        nodeCollector.submitModelPart(model.root(), poseStack, model.renderType(modelAndTexture.asset().texturePath()), packedLight, packedOverlay, null, false, hasFoil, -1, null, outlineColor);
        poseStack.popPose();
    }

//    @Override
//    public void getExtents(Consumer<Vector3fc> consumer) {
//        PoseStack poseStack = new PoseStack();
//        poseStack.translate(0.0F, 1.0F, 0.0F);
//        poseStack.scale(1.0F, -1.0F, -1.0F);
//        MoleModel grasslandsModel = models.get(MoleType.GRASSLANDS).model();
//        grasslandsModel.root().getExtentsForGui(poseStack, consumer);
//    }

    @Override
    public void getExtents(Consumer<Vector3fc> consumer) {
        PoseStack poseStack = new PoseStack();
        poseStack.translate(0.5F, 3.0F, 0.5F);
        poseStack.scale(-2.0F, -2.0F, 2.0F);
        MoleModel grasslandsModel = models.get(MoleType.GRASSLANDS).model();
        grasslandsModel.root().getExtentsForGui(poseStack, consumer);
    }

    @Override
    @Nullable
    public MoleType extractArgument(ItemStack stack) {
        return stack.get(ModComponents.MOLE_TYPE);
    }

    @Environment(EnvType.CLIENT)
    public record Unbaked() implements SpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new MoleSpecialRenderer.Unbaked());

        @Override
        public MapCodec<MoleSpecialRenderer.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakingContext context) {
            return new MoleSpecialRenderer(context);
        }
    }
}
