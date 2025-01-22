package net.misteritems.beecraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.entity.ModBlockEntities;
import net.misteritems.beecraft.client.particle.*;
import net.misteritems.beecraft.client.renderer.ModShaders;
import net.misteritems.beecraft.client.renderer.bee.BeecraftBeeRenderer;
import net.misteritems.beecraft.client.renderer.blockentity.TokenBlockEntityRenderer;
import net.misteritems.beecraft.client.renderer.sprout.SproutModel;
import net.misteritems.beecraft.client.renderer.sprout.SproutRenderer;
import net.misteritems.beecraft.client.screen.HoneyPackScreen;
import net.misteritems.beecraft.client.screen.TradeScreen;
import net.misteritems.beecraft.entity.ModEntities;
import net.misteritems.beecraft.menu.ModMenuType;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;
import net.misteritems.beecraft.networking.ModPackets;
import net.misteritems.beecraft.particle.ModParticles;

public class BeecraftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModShaders.init();
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.translucent(),
                ModBlocks.SLIME_LAYER,
                ModBlocks.ATOMIC_LAYER
        );
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.REDSTONE_LAYER, RenderType.cutout());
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
        EntityRendererRegistry.register(ModEntities.BEE, BeecraftBeeRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(SproutModel.LAYER_LOCATION, SproutModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.SPROUT, SproutRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.TOKEN, TokenBlockEntityRenderer::new);
        initNetworking();
    }

    public void initNetworking() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.SET_PARAPHERNALIA, (payload, context) -> {
            if (context.client().level.getEntity(payload.entity()) instanceof ModPlayer player)
                payload.slots().forEach(pair -> player.beecraft$setParaphernalia(pair.getFirst(), pair.getSecond()));
        });
    }
}
