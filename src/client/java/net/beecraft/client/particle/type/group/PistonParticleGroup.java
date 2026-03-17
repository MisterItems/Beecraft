package net.beecraft.client.particle.type.group;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.client.particle.PistonParticle;
import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.piston.PistonParticleModel;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.state.ParticleGroupRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Objects;

@Environment(EnvType.CLIENT)
public class PistonParticleGroup extends ParticleGroup<PistonParticle> {
    private final PistonParticleModel model;

    public PistonParticleGroup(ParticleEngine particleEngine) {
        super(particleEngine);
        model = new PistonParticleModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModModelLayers.PISTON_PARTICLE));
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTick) {
        return new PistonParticleGroup.State(model,
                particles
                        .stream()
                        .map(particle -> PistonParticleRenderState.fromParticle(particle, camera, partialTick))
                        .toList()
        );
    }

    @Environment(EnvType.CLIENT)
    public record PistonParticleRenderState(RenderType renderType, PoseStack poseStack, float partialTick, float lifetime, float maxLifetime, double x, double y, double z, int packedLight, Vec3 cameraPos) {
        public static PistonParticleRenderState fromParticle(PistonParticle particle, Camera camera, float partialTick) {
            return particle.extractRenderState(camera, partialTick);
        }
    }

    @Environment(EnvType.CLIENT)
    public static final class State implements ParticleGroupRenderState {
        private final PistonParticleModel model;
        private final List<PistonParticleRenderState> states;

        public State(PistonParticleModel model, List<PistonParticleRenderState> states) {
            this.model = model;
            this.states = states;
        }

        @Override
        public void submit(SubmitNodeCollector nodeCollector, CameraRenderState camera) {
            for (PistonParticleRenderState renderState : states) {
                PoseStack poseStack = renderState.poseStack;
                poseStack.pushPose();
                Vec3 cameraPos = renderState.cameraPos;
                poseStack.translate(renderState.x - cameraPos.x, renderState.y - cameraPos.y, renderState.z - cameraPos.z);
                poseStack.scale(1.0F, -1.0F, -1.0F);
                poseStack.translate(0.0F, -1.0F, 0.0F);
                model.setupAnim(renderState);
                nodeCollector.submitModel(
                        model,
                        renderState,
                        poseStack,
                        renderState.renderType,
                        renderState.packedLight,
                        OverlayTexture.NO_OVERLAY,
                        0,
                        null
                );
                poseStack.popPose();
            }
        }

        public List<PistonParticleRenderState> states() {
            return states;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (State) obj;
            return Objects.equals(this.states, that.states);
        }

        @Override
        public int hashCode() {
            return Objects.hash(states);
        }

        @Override
        public String toString() {
            return "State[" +
                    "states=" + states + ']';
        }

    }
}