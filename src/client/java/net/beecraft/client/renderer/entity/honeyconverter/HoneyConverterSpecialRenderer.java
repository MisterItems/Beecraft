package net.beecraft.client.renderer.entity.honeyconverter;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.beecraft.Beecraft;
import net.beecraft.client.renderer.ModModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Vector3fc;

import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class HoneyConverterSpecialRenderer implements NoDataSpecialModelRenderer {
    public static final Identifier TEXTURE = Beecraft.id("textures/entity/honey_converter/honey_converter.png");
    private final HoneyConverterBlockEntityRenderer.HoneyConverterModel model;

    public HoneyConverterSpecialRenderer(SpecialModelRenderer.BakingContext context) {
        model = new HoneyConverterBlockEntityRenderer.HoneyConverterModel(context.entityModelSet().bakeLayer(ModModelLayers.HONEY_CONVERTER));
    }

    @Override
    public void submit(
            ItemDisplayContext displayContext,
            PoseStack poseStack,
            SubmitNodeCollector nodeCollector,
            int packedLight,
            int packedOverlay,
            boolean hasFoil,
            int outlineColor
    ) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);
        poseStack.translate(0.0F, -1.0F, 0.0F);
        nodeCollector.submitModel(
                model,
                Unit.INSTANCE,
                poseStack,
                model.renderType(TEXTURE),
                packedLight,
                packedOverlay,
                outlineColor,
                null
        );
        poseStack.popPose();
    }

    @Override
    public void getExtents(Consumer<Vector3fc> consumer) {
        PoseStack poseStack = new PoseStack();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);
        poseStack.translate(0.0F, -1.0F, 0.0F);
        model.root().getExtentsForGui(poseStack, consumer);
    }

    @Environment(EnvType.CLIENT)
    public record Unbaked() implements SpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new Unbaked());

        @Override
        public MapCodec<HoneyConverterSpecialRenderer.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakingContext context) {
            return new HoneyConverterSpecialRenderer(context);
        }
    }
}
