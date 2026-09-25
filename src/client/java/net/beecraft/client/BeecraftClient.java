package net.beecraft.client;

import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.client.command.BeecraftClientCommands;
import net.beecraft.client.config.BeecraftConfig;
import net.beecraft.client.mixingainsboro.ModClientLevelData;
import net.beecraft.client.particle.*;
import net.beecraft.client.renderer.ModModelLayers;
import net.beecraft.client.renderer.ModRenderPipelines;
import net.beecraft.client.renderer.ModRenderTypes;
import net.beecraft.client.renderer.entity.bee.BeecraftBeeRenderer;
import net.beecraft.client.renderer.entity.celestialrift.CelestialRiftModel;
import net.beecraft.client.renderer.entity.celestialrift.CelestialRiftRenderer;
import net.beecraft.client.renderer.entity.honeyconverter.HoneyConverterBlockEntityRenderer;
import net.beecraft.client.renderer.mole.MoleRenderer;
import net.beecraft.client.renderer.mole.model.*;
import net.beecraft.client.renderer.piston.PistonParticleModel;
import net.beecraft.client.renderer.sprout.SproutModel;
import net.beecraft.client.renderer.sprout.SproutRenderer;
import net.beecraft.client.renderer.token.TokenBlockEntityRenderer;
import net.beecraft.client.screen.*;
import net.beecraft.entity.ModEntities;
import net.beecraft.menu.ModMenuType;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.ModPackets;
import net.beecraft.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRenderers;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class BeecraftClient implements ClientModInitializer {
    public static BeecraftConfig config = new BeecraftConfig();

    @Override
    public void onInitializeClient() {
        File file = config.defaultPath().toFile();
        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                config.load(reader);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        ModRenderPipelines.init();
        ModRenderTypes.init();
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.TRANSLUCENT,
                ModBlocks.SLIME_LAYER,
                ModBlocks.ATOMIC_LAYER,
                ModBlocks.DENSE_SLIME
        );
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT,
                ModBlocks.REDSTONE_LAYER,
                ModBlocks.BLENDER,
                ModBlocks.POLLEN_SINGLE,
                ModBlocks.POLLEN_DOUBLE,
                ModBlocks.POLLEN_TRIPLE,
                ModBlocks.POLLEN_QUADRUPLE,
                ModBlocks.POLLEN_QUINTUPLE
        );
        MenuScreens.register(ModMenuType.HONEY_PACK, HoneyPackScreen::new);
        MenuScreens.register(ModMenuType.WORMHOLE, ContainerScreen::new);
        MenuScreens.register(ModMenuType.PLATINUM_WORMHOLE, PlatinumWormholeScreen::new);
        MenuScreens.register(ModMenuType.TRADE, TradeScreen::new);
        MenuScreens.register(ModMenuType.HONEY_ATM, HoneyAtmScreen::new);
        MenuScreens.register(ModMenuType.BLENDER, BlenderScreen::new);
        MenuScreens.register(ModMenuType.RUNETABLE, RuneTableScreen::new);
        MenuScreens.register(ModMenuType.BEECRAFTING, BeecraftingScreen::new);
        MenuScreens.register(ModMenuType.BEECRAFTING_RECIPE_BOOK, BeecraftingRecipeBookScreen::new);
        MenuScreens.register(ModMenuType.WEATHER_FORECAST, WeatherForecastScreen::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.REDSTONE, RedstoneParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.ELECTRIC, RedstoneParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.CHARGED_SPARK, RedstoneParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.PLASMA, RedstoneParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.SPARK, SparkParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.BOMB, BombParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.RADIOACTIVE, RadioactiveParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.SLIME, SlimeParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.EXCLAMATION, ExclamationParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.RIFT_AMBIENCE, RiftAmbienceParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.QUASAR, new QuasarParticle.Provider());
        ParticleFactoryRegistry.getInstance().register(ModParticles.REPEATER, new RepeaterParticle.Provider());
        ParticleFactoryRegistry.getInstance().register(ModParticles.BOOM, new BoomParticle.Provider());
        ParticleFactoryRegistry.getInstance().register(ModParticles.RING, new RingParticle.Provider());
        ParticleFactoryRegistry.getInstance().register(ModParticles.PISTON, new PistonParticle.Provider());
        ParticleFactoryRegistry.getInstance().register(ModParticles.SLIME_SUCK, new SlimeSuckParticle.Provider());
        EntityRenderers.register(ModEntities.BEE, BeecraftBeeRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(SproutModel.LAYER_LOCATION, SproutModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.HONEY_CONVERTER, HoneyConverterBlockEntityRenderer.HoneyConverterModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CelestialRiftModel.LAYER_LOCATION, CelestialRiftModel::createBodyLayer);
        EntityRenderers.register(ModEntities.SPROUT, SproutRenderer::new);
        EntityRenderers.register(ModEntities.MOLE, MoleRenderer::new);
        EntityRenderers.register(ModEntities.CELESTIAL_RIFT, CelestialRiftRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.TOKEN, TokenBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.HONEY_CONVERTER, HoneyConverterBlockEntityRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.DEFAULT_MOLE, MoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.BAMBOO_MOLE, BamMoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.MUSHROOM_MOLE, MushroomMoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.VOLCANIC_MOLE, VolcanicMoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.HYPHAE_MOLE, HyphaeMoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ICY_MOLE, IcyMoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.SPIKY_MOLE, SpikyMoleModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.GOLD_MOLE, SpikyMoleModel::createBodyLayer);

        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.PISTON_PARTICLE, PistonParticleModel::createBodyLayer);

        ClientCommandRegistrationCallback.EVENT.register(BeecraftClientCommands::register);

        initNetworking();
    }

    public void initNetworking() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.OPEN_STATS_VIEWER, (payload, context) -> {
            context.client().setScreen(new StatsViewerScreen(context.player()));
        });
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.SET_PARAPHERNALIA, (payload, context) -> {
            if (context.client().level.getEntity(payload.entity()) instanceof ModPlayer player)
                payload.slots().forEach(pair -> player.beecraft$setParaphernalia(pair.getFirst(), pair.getSecond()));
        });
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.SET_WEATHER, (payload, context) -> {
            ((ModClientLevelData) context.player().level().getLevelData()).beecraft$currentWeather(payload.weather());
        });
    }
}
