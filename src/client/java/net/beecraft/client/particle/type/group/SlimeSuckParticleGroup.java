package net.beecraft.client.particle.type.group;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.client.particle.SlimeSuckParticle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.state.ParticleGroupRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Objects;

@Environment(EnvType.CLIENT)
public class SlimeSuckParticleGroup extends ParticleGroup<SlimeSuckParticle> {
    public SlimeSuckParticleGroup(ParticleEngine particleEngine) {
        super(particleEngine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTick) {
        return new SlimeSuckParticleGroup.State(
                particles
                        .stream()
                        .map(particle -> SlimeSuckParticleRenderState.fromParticle(particle, camera, partialTick))
                        .toList()
        );
    }

    @Environment(EnvType.CLIENT)
    public record SlimeSuckParticleRenderState(BlockState blockState, PoseStack poseStack, float partialTick, float lifetime, float maxLifetime, double x, double y, double z, int packedLight, Vec3 cameraPos) {
        public static SlimeSuckParticleRenderState fromParticle(SlimeSuckParticle particle, Camera camera, float partialTick) {
            return particle.extractRenderState(camera, partialTick);
        }
    }

    @Environment(EnvType.CLIENT)
    public static final class State implements ParticleGroupRenderState {
        private final List<SlimeSuckParticleRenderState> states;

        public State(List<SlimeSuckParticleRenderState> states) {
            this.states = states;
        }

        @Override
        public void submit(SubmitNodeCollector nodeCollector, CameraRenderState camera) {
            for (SlimeSuckParticleRenderState renderState : states) {
                PoseStack poseStack = renderState.poseStack;
                poseStack.pushPose();
                Vec3 cameraPos = renderState.cameraPos;
                poseStack.translate(renderState.x - cameraPos.x - 0.5F, renderState.y - cameraPos.y - 0.5F, renderState.z - cameraPos.z - 0.5F);
                nodeCollector.submitBlock(
                        renderState.poseStack,
                        renderState.blockState,
                        renderState.packedLight,
                        OverlayTexture.NO_OVERLAY,
                        0
                );
                poseStack.popPose();
            }
        }

        public List<SlimeSuckParticleRenderState> states() {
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