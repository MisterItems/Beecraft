package net.misteritems.beecraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.animal.Bee;
import net.misteritems.beecraft.block.ModBlocks;
import net.misteritems.beecraft.block.entity.ModBlockEntities;
import net.misteritems.beecraft.command.TradeCommand;
import net.misteritems.beecraft.effect.ModMobEffects;
import net.misteritems.beecraft.entity.ModEntities;
import net.misteritems.beecraft.entity.ModEntityDataSerializers;
import net.misteritems.beecraft.item.ModCreativeModeTabs;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.menu.ModMenuType;
import net.misteritems.beecraft.networking.ModPackets;
import net.misteritems.beecraft.particle.ModParticles;
import net.misteritems.beecraft.sound.ModSounds;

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
}
