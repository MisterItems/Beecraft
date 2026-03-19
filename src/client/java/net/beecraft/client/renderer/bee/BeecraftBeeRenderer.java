package net.beecraft.client.renderer.bee;

import com.mojang.blaze3d.vertex.PoseStack;
import net.beecraft.Beecraft;
import net.beecraft.client.BeecraftClient;
import net.beecraft.entity.custom.BeecraftBee;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
public class BeecraftBeeRenderer extends AgeableMobRenderer<BeecraftBee, BeecraftBeeRenderState, BeecraftBeeModel> {
    private static final Identifier BASIC = Beecraft.id("textures/entity/bee/basic_bee.png");
    private static final Identifier HANK = Beecraft.id("textures/entity/bee/hank_bee.png");
    private static final Identifier SLIME = Beecraft.id("textures/entity/bee/slime_bee.png");
    private static final Identifier BOOST = Beecraft.id("textures/entity/bee/boost_bee.png");
    private static final Identifier SPEED = Beecraft.id("textures/entity/bee/speed_bee.png");
    private static final Identifier REDSTONE = Beecraft.id("textures/entity/bee/redstone_bee.png");
    private static final Identifier DEMO = Beecraft.id("textures/entity/bee/demo_bee.png");
    private static final Identifier REPEATER = Beecraft.id("textures/entity/bee/repeater_bee.png");
    private static final Identifier FLOWER = Beecraft.id("textures/entity/bee/flower_bee.png");
    private static final Identifier COAGULATED = Beecraft.id("textures/entity/bee/coagulated_bee.png");
    private static final Identifier KAMIKAZE = Beecraft.id("textures/entity/bee/kamikaze_bee.png");
    private static final Identifier TURBO = Beecraft.id("textures/entity/bee/turbo_bee.png");
    private static final Identifier MANLY = Beecraft.id("textures/entity/bee/manly_bee.png");
    private static final Identifier COMPARATOR = Beecraft.id("textures/entity/bee/comparator_bee.png");

    private static final Identifier ATOMIC = Beecraft.id("textures/entity/bee/atomic_bee.png");
    private static final Identifier MISSING_TEXTURE = Beecraft.id("textures/entity/bee/missing_texture_bee.png");
    private static final Identifier FORMIDI_BOMB = Beecraft.id("textures/entity/bee/formidi_bomb_bee.png");
    private static final Identifier CRYSTAL = Beecraft.id("textures/entity/bee/crystal_bee.png");
    private static final Identifier OOZED = Beecraft.id("textures/entity/bee/oozed_bee.png");

    private static final Identifier MONSOON = Beecraft.id("textures/entity/bee/monsoon_bee.png");
    private static final Identifier METALLIC = Beecraft.id("textures/entity/bee/note_block_bee.png");
    private static final Identifier CLOCKWORK = Beecraft.id("textures/entity/bee/clockwork_bee.png");
    private static final Identifier MICROWAVED = Beecraft.id("textures/entity/bee/microwaved_bee.png");

    private static final Identifier SCULK = Beecraft.id("textures/entity/bee/sculk_bee.png");
    private static final Identifier BOTE_BLOOST = Beecraft.id("textures/entity/bee/bote_bloost_bee.png");
    private static final Identifier POWER_ROD = Beecraft.id("textures/entity/bee/power_rod_bee.png");
    private static final Identifier QUASAR = Beecraft.id("textures/entity/bee/quasar_bee.png");
    private static final Identifier SLUDGE = Beecraft.id("textures/entity/bee/sludge_bee.png");

    public BeecraftBeeRenderer(EntityRendererProvider.Context context) {
        super(context, new BeecraftBeeModel(context.bakeLayer(ModelLayers.BEE)), new BeecraftBeeModel(context.bakeLayer(ModelLayers.BEE_BABY)), 0.4F);
    }

    public Identifier getTextureLocation(BeecraftBeeRenderState renderState) {
        return switch (renderState.beeType) {
            case BASIC -> BASIC;
            case HANK -> HANK;
            case SLIME -> SLIME;
            case BOOST -> BOOST;
            case SPEED -> SPEED;
            case REDSTONE -> REDSTONE;
            case DEMO -> DEMO;
            case REPEATER -> REPEATER;
            case FLOWER -> FLOWER;
            case COAGULATED -> COAGULATED;
            case KAMIKAZE -> KAMIKAZE;
            case TURBO -> TURBO;
            case MANLY -> MANLY;
            case COMPARATOR -> COMPARATOR;

            case ATOMIC -> ATOMIC;
            case NOTE_BLOCK -> METALLIC;
            case FORMIDI_BOMB -> FORMIDI_BOMB;
            case CRYSTAL -> CRYSTAL;
            case OOZED -> OOZED;

            case MONSOON -> MONSOON;
            case MISSING_TEXTURE -> MISSING_TEXTURE;
            case CLOCKWORK -> CLOCKWORK;
            case MICROWAVED -> MICROWAVED;

            case SCULK -> SCULK;
            case BOTE_BLOOST -> BOTE_BLOOST;
            case POWER_ROD -> POWER_ROD;
            case QUASAR -> QUASAR;
            case SLUDGE -> SLUDGE;
        };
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

