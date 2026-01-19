package net.beecraft.client.mixin;

import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.layer.ParaphernaliaLayer;
import net.beecraft.client.renderer.layer.ParaphernaliaModelSet;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin extends LivingEntityRenderer<AbstractClientPlayer, AvatarRenderState, PlayerModel> {
    public AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void addParaphernaliaLayer(EntityRendererProvider.Context context, boolean useSlimModel, CallbackInfo ci) {
        addLayer(
                new ParaphernaliaLayer<>(
                        this,
                        ParaphernaliaModelSet.bake(/*useSlimModel ? ModModelLayers.PLAYER_SLIM_PARAPHERNALIA : */ModModelLayers.PLAYER_PARAPHERNALIA, context.getModelSet(), modelPart -> new PlayerModel(modelPart, false)),
//                        ArmorModelSet.bake(ModelLayers.PLAYER_ARMOR, context.getModelSet(), modelPart -> new PlayerModel(modelPart, false)),
                        context.getEquipmentRenderer()
                )
        );
    }
}
