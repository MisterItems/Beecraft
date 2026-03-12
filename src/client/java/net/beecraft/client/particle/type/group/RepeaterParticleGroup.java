package net.beecraft.client.particle.type.group;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.beecraft.client.particle.RepeaterParticle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.state.ParticleGroupRenderState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Objects;

@Environment(EnvType.CLIENT)
public class RepeaterParticleGroup extends ParticleGroup<RepeaterParticle> {
    public RepeaterParticleGroup(ParticleEngine particleEngine) {
        super(particleEngine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTick) {
        return new RepeaterParticleGroup.State(
                particles
                        .stream()
                        .map(particle -> RepeaterParticleRenderState.fromParticle(particle, camera, partialTick))
                        .toList()
        );
    }

    @Environment(EnvType.CLIENT)
    public record RepeaterParticleRenderState(RenderType renderType, PoseStack poseStack, float partialTick, float lifetime, float maxLifetime, double x, double y, double z) {
        public static RepeaterParticleRenderState fromParticle(RepeaterParticle particle, Camera camera, float partialTick) {
            return particle.extractRenderState(camera, partialTick);
        }
    }

    @Environment(EnvType.CLIENT)
    public static final class State implements ParticleGroupRenderState {
        private final List<RepeaterParticleRenderState> states;

        public State(List<RepeaterParticleRenderState> states) {
            this.states = states;
        }

        @Override
        public void submit(SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
            for (RepeaterParticleRenderState renderState : states) {
                submitNodeCollector.submitCustomGeometry(
                        renderState.poseStack,
                        renderState.renderType,
                        new SubmitNodeCollector.CustomGeometryRenderer() {
                            @Override
                            public void render(PoseStack.Pose pose, VertexConsumer vertexConsumer) {
                                Vec3 cameraPos = camera.pos;
                                float xOffset = (float) (renderState.x - cameraPos.x());
                                float yOffset = (float) (renderState.y - cameraPos.y());
                                float zOffset = (float) (renderState.z - cameraPos.z());
                                float fraction = renderState.lifetime / renderState.maxLifetime;
                                AABB bog = new AABB(-0.4, 0, -0.4, 0.4, fraction * 2.0, 0.4);
                                float minX = (float) (bog.minX + xOffset);
                                float minY = (float) (bog.minY + yOffset);
                                float minZ = (float) (bog.minZ + zOffset);
                                float maxX = (float) (bog.maxX + xOffset);
                                float maxY = (float) (bog.maxY + yOffset);
                                float maxZ = (float) (bog.maxZ + zOffset);
                                quad(vertexConsumer, pose, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, minY, maxZ, minX, minY, maxZ, fraction);
                                quad(vertexConsumer, pose, minX, maxY, minZ, maxX, maxY, minZ, maxX, minY, minZ, minX, minY, minZ, fraction);
                                quad(vertexConsumer, pose, maxX, maxY, minZ, maxX, maxY, maxZ, maxX, minY, maxZ, maxX, minY, minZ, fraction);
                                quad(vertexConsumer, pose, minX, maxY, minZ, minX, maxY, maxZ, minX, minY, maxZ, minX, minY, minZ, fraction);
                            }

                            public static void quad(VertexConsumer consumer, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, float boing) {
                                vertex(consumer, pose, x1, y1, z1, 0.0F, 0.0F);
                                vertex(consumer, pose, x2, y2, z2, 1.0F, 0.0F);
                                vertex(consumer, pose, x3, y3, z3, 1.0F, boing);
                                vertex(consumer, pose, x4, y4, z4, 0.0F, boing);
                            }

                            private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v) {
                                consumer.addVertex(pose, x, y, z).setUv(u, v);
                            }
                        }
                );
            }
        }

        public List<RepeaterParticleRenderState> states() {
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