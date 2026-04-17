package net.beecraft.client.renderer;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.beecraft.Beecraft;
import net.minecraft.client.renderer.RenderPipelines;

public class ModRenderPipelines {
    public static final VertexFormat POSITION_NORMAL = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV0)
            .add("Normal", VertexFormatElement.NORMAL)
            .build();

    public static final RenderPipeline.Snippet CELESTIAL_SNIPPET =
            RenderPipeline.builder(RenderPipelines.ENTITY_SNIPPET)
                    .withVertexShader(Beecraft.id("celestial"))
                    .withFragmentShader(Beecraft.id("celestial"))
                    .withSampler("Sampler0")
                    .withSampler("Sampler1")
                    .withCull(false)
                    .buildSnippet();

    public static final RenderPipeline BOOM = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
                    .withLocation(Beecraft.id("pipeline/boom"))
                    .withVertexShader("core/position_tex_color")
                    .withFragmentShader("core/position_tex_color")
                    .withSampler("Sampler0")
                    .withBlend(BlendFunction.OVERLAY)
                    .withCull(false)
                    .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
                    .withDepthBias(-1.0F, -10.0F)
                    .withDepthWrite(false)
                    .build()
    );

    public static final RenderPipeline QUASAR = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
                    .withLocation(Beecraft.id("pipeline/quasar"))
                    .withVertexShader(Beecraft.id("sprout_border"))
                    .withFragmentShader(Beecraft.id("sprout_border"))
                    .withSampler("Sampler0")
                    .withBlend(BlendFunction.OVERLAY)
                    .withCull(false)
                    .withVertexFormat(DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS)
                    .withDepthBias(-1.0F, -10.0F)
                    .withDepthWrite(false)
                    .build()
    );

    public static final RenderPipeline SPROUT_BORDER = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
                    .withLocation(Beecraft.id("pipeline/sprout_border"))
                    .withVertexShader(Beecraft.id("sprout_border"))
                    .withFragmentShader(Beecraft.id("sprout_border"))
                    .withSampler("Sampler0")
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withCull(false)
                    .withVertexFormat(DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS)
                    .withDepthBias(-1.0F, -10.0F)
                    .withDepthWrite(false)
                    .build()
    );

    public static final RenderPipeline CELESTIAL = RenderPipelines.register(
            RenderPipeline.builder(CELESTIAL_SNIPPET)
                    .withLocation(Beecraft.id("pipeline/celestial"))
                    .withCull(false)
                    .build()
    );
    public static final RenderPipeline CELESTIAL_CULL = RenderPipelines.register(
            RenderPipeline.builder(CELESTIAL_SNIPPET)
                    .withLocation(Beecraft.id("pipeline/celestial_cull"))
                    .withCull(true)
                    .build()
    );

    public static void init() {
    }
}
