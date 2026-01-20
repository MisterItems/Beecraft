package net.beecraft.client;

import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.client.particle.*;
import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.ModRenderPipelines;
import net.beecraft.client.renderer.ModRenderTypes;
import net.beecraft.client.renderer.bee.BeecraftBeeRenderer;
import net.beecraft.client.renderer.honeyconverter.HoneyConverterBlockEntityRenderer;
import net.beecraft.client.renderer.honeyconverter.TokenBlockEntityRenderer;
import net.beecraft.client.renderer.sprout.SproutModel;
import net.beecraft.client.renderer.sprout.SproutRenderer;
import net.beecraft.client.screen.HoneyPackScreen;
import net.beecraft.client.screen.TradeScreen;
import net.beecraft.entity.ModEntities;
import net.beecraft.menu.ModMenuType;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.ModPackets;
import net.beecraft.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class BeecraftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModRenderPipelines.init();
        ModRenderTypes.init();
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.TRANSLUCENT,
                ModBlocks.SLIME_LAYER,
                ModBlocks.ATOMIC_LAYER
        );
        BlockRenderLayerMap.putBlock(ModBlocks.REDSTONE_LAYER, ChunkSectionLayer.CUTOUT);
        MenuScreens.register(ModMenuType.HONEY_PACK, HoneyPackScreen::new);
        MenuScreens.register(ModMenuType.WORMHOLE, ContainerScreen::new);
        MenuScreens.register(ModMenuType.TRADE, TradeScreen::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.REDSTONE, RedstoneParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.ELECTRIC, ElectricParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.BOMB, BombParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.RADIOACTIVE, RadioactiveParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.SLIME, SlimeParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.EXCLAMATION, ExclamationParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.QUASAR, new QuasarParticle.Provider());
        EntityRenderers.register(ModEntities.BEE, BeecraftBeeRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(SproutModel.LAYER_LOCATION, SproutModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.HONEY_CONVERTER, HoneyConverterBlockEntityRenderer.HoneyConverterModel::createBodyLayer);
        EntityRenderers.register(ModEntities.SPROUT, SproutRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.TOKEN, TokenBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.HONEY_CONVERTER, HoneyConverterBlockEntityRenderer::new);

//        ParaphernaliaModelSet<LayerDefinition> set = createParaphernaliaMeshSet(HumanoidModel::createBaseArmorMesh, PARAPHERNALIA_DEFORMATION).map(meshDefinition -> LayerDefinition.create(meshDefinition, 64, 32));
//        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.PLAYER_PARAPHERNALIA.belt(), set::belt);
//        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.PLAYER_PARAPHERNALIA.gloves(), set::gloves);

        initNetworking();
    }

    public void initNetworking() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.SET_PARAPHERNALIA, (payload, context) -> {
            if (context.client().level.getEntity(payload.entity()) instanceof ModPlayer player)
                payload.slots().forEach(pair -> player.beecraft$setParaphernalia(pair.getFirst(), pair.getSecond()));
        });
    }
}
