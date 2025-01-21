package net.misteritems.beecraft.client.renderer.bee;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.entity.custom.BeecraftBee;
import org.jetbrains.annotations.NotNull;

@Environment(EnvType.CLIENT)
public class BeecraftBeeRenderer extends AgeableMobRenderer<BeecraftBee, BeecraftBeeRenderState, BeecraftBeeModel> {
    private static final ResourceLocation BASIC = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/basic_bee.png");
    private static final ResourceLocation HANK = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/hank_bee.png");
    private static final ResourceLocation SLIME = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/slime_bee.png");
    private static final ResourceLocation BOOST = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/boost_bee.png");
    private static final ResourceLocation SPEED = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/speed_bee.png");
    private static final ResourceLocation REDSTONE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/redstone_bee.png");
    private static final ResourceLocation DEMO = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/demo_bee.png");
    private static final ResourceLocation REPEATER = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/repeater_bee.png");
    private static final ResourceLocation FLOWER = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/flower_bee.png");
    private static final ResourceLocation COAGULATED = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/coagulated_bee.png");
    private static final ResourceLocation KAMIKAZE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/kamikaze_bee.png");
    private static final ResourceLocation TURBO = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/turbo_bee.png");
    private static final ResourceLocation MANLY = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/manly_bee.png");
    private static final ResourceLocation COMPARATOR = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/comparator_bee.png");

    private static final ResourceLocation ATOMIC = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/atomic_bee.png");
    private static final ResourceLocation MISSING_TEXTURE = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/missing_texture_bee.png");
    private static final ResourceLocation FORMIDI_BOMB = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/formidi_bomb_bee.png");
    private static final ResourceLocation CRYSTAL = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/crystal_bee.png");
    private static final ResourceLocation OOZED = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/oozed_bee.png");

    private static final ResourceLocation MONSOON = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/monsoon_bee.png");
    private static final ResourceLocation METALLIC = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/note_block_bee.png");
    private static final ResourceLocation CLOCKWORK = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/clockwork_bee.png");
    private static final ResourceLocation MICROWAVED = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/microwaved_bee.png");

    private static final ResourceLocation SCULK = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/sculk_bee.png");
    private static final ResourceLocation BOTE_BLOOST = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/bote_bloost_bee.png");
    private static final ResourceLocation POWER_ROD = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/power_rod_bee.png");
    private static final ResourceLocation QUASAR = ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "textures/entity/bee/quasar_bee.png");

    public BeecraftBeeRenderer(EntityRendererProvider.Context context) {
        super(context, new BeecraftBeeModel(context.bakeLayer(ModelLayers.BEE)), new BeecraftBeeModel(context.bakeLayer(ModelLayers.BEE_BABY)), 0.4F);
    }

    @NotNull
    public ResourceLocation getTextureLocation(BeecraftBeeRenderState renderState) {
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
        };
    }

    @Override
    public void extractRenderState(BeecraftBee entity, BeecraftBeeRenderState gig, float f) {
        super.extractRenderState(entity, gig, f);
        gig.beeType = entity.getBeeType();
    }

    @NotNull
    public BeecraftBeeRenderState createRenderState() {
        return new BeecraftBeeRenderState();
    }
}

