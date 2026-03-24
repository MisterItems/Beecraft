package net.beecraft.client.renderer;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import java.util.function.BiFunction;
import java.util.function.Function;

public class ModRenderTypes {
    public static final Function<Identifier, RenderType> BOOM = Util.memoize(
            identifier -> {
                RenderSetup renderSetup = RenderSetup.builder(ModRenderPipelines.BOOM)
                        .withTexture("Sampler0", identifier)
                        .sortOnUpload()
                        .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                        .createRenderSetup();
                return RenderType.create("beecraft:boom", renderSetup);
            }
    );
    public static final Function<Identifier, RenderType> QUASAR = Util.memoize(
            identifier -> {
                RenderSetup renderSetup = RenderSetup.builder(ModRenderPipelines.QUASAR)
                        .withTexture("Sampler0", identifier)
                        .sortOnUpload()
                        .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                        .createRenderSetup();
                return RenderType.create("beecraft:quasar", renderSetup);
            }
    );
    public static final Function<Identifier, RenderType> SPROUT_BORDER = Util.memoize(
            identifier -> {
                RenderSetup renderSetup = RenderSetup.builder(ModRenderPipelines.SPROUT_BORDER)
                        .withTexture("Sampler0", identifier)
                        .sortOnUpload()
                        .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                        .createRenderSetup();
                return RenderType.create("beecraft:sprout_border", renderSetup);
            }
    );
    public static final BiFunction<Identifier, Identifier, RenderType> CELESTIAL = Util.memoize(
            (tex0, tex1) -> {
                RenderSetup renderSetup = RenderSetup.builder(ModRenderPipelines.CELESTIAL)
                        .withTexture("Sampler0", tex0)
                        .withTexture("Sampler1", tex1)
                        .sortOnUpload()
                        .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                        .createRenderSetup();
                return RenderType.create("beecraft:celestial", renderSetup);
            }
    );

    public static void init() {
    }
}
