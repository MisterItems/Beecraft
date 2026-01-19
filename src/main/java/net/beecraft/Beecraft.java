package net.beecraft;

import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.command.TradeCommand;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.entity.ModEntities;
import net.beecraft.entity.ModEntityDataSerializers;
import net.beecraft.item.ModCreativeModeTabs;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.menu.ModMenuType;
import net.beecraft.networking.ModPackets;
import net.beecraft.particle.ModParticles;
import net.beecraft.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.bee.Bee;

public class Beecraft implements ModInitializer {
    public static final String MOD_ID = "beecraft";

    @Override
    public void onInitialize() {
        ModBlocks.init();
        ModBlockEntities.init();
        ModItems.init();
        ModCreativeModeTabs.init();
        ModComponents.init();
        ModMobEffects.init();
        ModEntityDataSerializers.init();
        ModMenuType.init();
        ModEntities.init();
        ModParticles.init();
        ModPackets.init();
        ModSounds.init();
        FabricDefaultAttributeRegistry.register(ModEntities.BEE, Bee.createAttributes());
        CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> TradeCommand.register(dispatcher));
    }

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }
}
