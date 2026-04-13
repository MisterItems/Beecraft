package net.beecraft;

import net.beecraft.ability.BeecraftAbilities;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.command.BeecraftCommands;
import net.beecraft.command.TradeCommand;
import net.beecraft.crafting.BeecraftingRecipes;
import net.beecraft.crafting.BlenderRecipes;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.entity.ModEntities;
import net.beecraft.entity.ModEntityDataSerializers;
import net.beecraft.entity.custom.mole.Mole;
import net.beecraft.item.ModCreativeModeTabs;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.menu.HoneyAtmMenu;
import net.beecraft.menu.ModMenuType;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.ModPackets;
import net.beecraft.particle.ModParticles;
import net.beecraft.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Beecraft implements ModInitializer {
    public static final String MOD_ID = "beecraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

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
        ModAttributes.init();
        BeecraftingRecipes.init();
        BlenderRecipes.init();
        BeecraftAbilities.init();
        FabricDefaultAttributeRegistry.register(ModEntities.BEE, Bee.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.MOLE, Mole.createAttributes());
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) -> {
            BeecraftCommands.register(dispatcher, buildContext);
            TradeCommand.register(dispatcher);
        });

        initNetworking();
    }

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    public void initNetworking() {
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ATM_CONDENSE, (payload, context) -> {
            ServerPlayer player = context.player();
            if (player.containerMenu instanceof HoneyAtmMenu) {
                long amount = payload.amount();
                condenseAmount(amount, player);
            }
        });
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ATM_LIQUIFY, (payload, context) -> {
            ServerPlayer player = context.player();
            if (player.containerMenu instanceof HoneyAtmMenu) {
                long amount = payload.amount();

                long inventoryTotal = 0L;
                for (ItemStack itemStack : player.getInventory().getNonEquipmentItems()) {
                    if (itemStack.is(ModItems.CONDENSED_ONE_BILLION)) {
                        inventoryTotal += 1_000_000_000L * itemStack.getCount();
                        itemStack.setCount(0);
                    } else if (itemStack.is(ModItems.CONDENSED_FIFTY_MILLION)) {
                        inventoryTotal += 50_000_000L * itemStack.getCount();
                        itemStack.setCount(0);
                    } else if (itemStack.is(ModItems.CONDENSED_ONE_MILLION)) {
                        inventoryTotal += 1_000_000L * itemStack.getCount();
                        itemStack.setCount(0);
                    } else if (itemStack.is(ModItems.CONDENSED_FIFTY_THOUSAND)) {
                        inventoryTotal += 50_000L * itemStack.getCount();
                        itemStack.setCount(0);
                    } else if (itemStack.is(ModItems.CONDENSED_ONE_THOUSAND)) {
                        inventoryTotal += 1_000L * itemStack.getCount();
                        itemStack.setCount(0);
                    } else if (itemStack.is(ModItems.CONDENSED_FIFTY)) {
                        inventoryTotal += 50L * itemStack.getCount();
                        itemStack.setCount(0);
                    }
                }

                amount = Math.min(amount, inventoryTotal);

                long newInvAmount = inventoryTotal - amount;

                ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + amount + newInvAmount);

                condenseAmount(newInvAmount, player);
            }
        });
    }

    private static void condenseAmount(long amount, ServerPlayer player) {
        amount = Math.min(amount, ((ModPlayer) player).beecraft$getHoney());
        int requiredSpace = 0;

        int oneB = (int) Math.floorDiv(amount, 1_000_000_000L);
        amount -= oneB * 1_000_000_000L;
        requiredSpace += Mth.positiveCeilDiv(oneB, 64);

        int fiftyM = (int) Math.floorDiv(amount, 50_000_000L);
        amount -= fiftyM * 50_000_000L;
        requiredSpace += Mth.positiveCeilDiv(fiftyM, 64);

        int oneM = (int) Math.floorDiv(amount, 1_000_000L);
        amount -= oneM * 1_000_000L;
        requiredSpace += Mth.positiveCeilDiv(oneM, 64);

        int fiftyK = (int) Math.floorDiv(amount, 50_000L);
        amount -= fiftyK * 50_000L;
        requiredSpace += Mth.positiveCeilDiv(fiftyK, 64);

        int oneK = (int) Math.floorDiv(amount, 1_000L);
        amount -= oneK * 1_000L;
        requiredSpace += Mth.positiveCeilDiv(oneK, 64);

        int fifty = (int) Math.floorDiv(amount, 50L);
        requiredSpace += Mth.positiveCeilDiv(fifty, 64);

        if (requiredSpace <= 0) return;

        Inventory inventory = player.getInventory();
        for (ItemStack itemStack : inventory.getNonEquipmentItems())
            if (itemStack.isEmpty() && --requiredSpace <= 0)
                break;

        if (requiredSpace > 0) return;

        long total = oneB * 1_000_000_000L
                + fiftyM * 50_000_000L
                + oneM * 1_000_000L
                + fiftyK * 50_000L
                + oneK * 1_000L
                + fifty * 50L;

        ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() - total);

        if (oneB > 0) inventory.add(new ItemStack(ModItems.CONDENSED_ONE_BILLION, oneB));
        if (fiftyM > 0) inventory.add(new ItemStack(ModItems.CONDENSED_FIFTY_MILLION, fiftyM));
        if (oneM > 0) inventory.add(new ItemStack(ModItems.CONDENSED_ONE_MILLION, oneM));
        if (fiftyK > 0) inventory.add(new ItemStack(ModItems.CONDENSED_FIFTY_THOUSAND, fiftyK));
        if (oneK > 0) inventory.add(new ItemStack(ModItems.CONDENSED_ONE_THOUSAND, oneK));
        if (fifty > 0) inventory.add(new ItemStack(ModItems.CONDENSED_FIFTY, fifty));
    }
}
