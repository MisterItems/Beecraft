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
import net.minecraft.world.level.ItemLike;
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
                condenseAmount(payload.amount(), player);
            }
        });
        ServerPlayNetworking.registerGlobalReceiver(ModPackets.ATM_LIQUIFY, (payload, context) -> {
            ServerPlayer player = context.player();
            if (player.containerMenu instanceof HoneyAtmMenu) {
                liquifyAmount(payload.amount(), player);
            }
        });
    }

    private static void condenseAmount(long amount, ServerPlayer player) {
        if (amount < 0) {
            liquifyAmount(-amount, player);
            return;
        }
        if (amount == 0) return;

        ModPlayer modPlayer = (ModPlayer) player;
        long honey = modPlayer.beecraft$getHoney();

        long toCondense = Math.min(amount, Math.max(0L, honey));
        if (toCondense < 50L) return;

        int requiredSpace = countRequiredSlots(toCondense);
        if (requiredSpace <= 0) return;

        Inventory inventory = player.getInventory();
        for (ItemStack itemStack : inventory.getNonEquipmentItems()) {
            if (itemStack.isEmpty() && --requiredSpace <= 0) {
                break;
            }
        }

        if (requiredSpace > 0) return;

        long condensed = addCondensedItems(toCondense, inventory);
        if (condensed > 0) {
            modPlayer.beecraft$setHoney(honey - condensed);
        }
    }

    private static void liquifyAmount(long amount, ServerPlayer player) {
        if (amount < 0) {
            condenseAmount(-amount, player);
            return;
        }
        if (amount == 0) return;

        Inventory inventory = player.getInventory();
        long inventoryTotal = clearCondensedHoney(inventory);
        if (inventoryTotal <= 0) return;

        long toLiquify = Math.min(amount, inventoryTotal);
        long remainder = inventoryTotal - toLiquify;

        ModPlayer modPlayer = (ModPlayer) player;
        modPlayer.beecraft$setHoney(modPlayer.beecraft$getHoney() + toLiquify);

        addCondensedItems(remainder, inventory);
    }

    private static long clearCondensedHoney(Inventory inventory) {
        long total = 0L;

        for (ItemStack itemStack : inventory.getNonEquipmentItems()) {
            if (itemStack.is(ModItems.CONDENSED_ONE_BILLION)) {
                total += 1_000_000_000L * itemStack.getCount();
                itemStack.setCount(0);
            } else if (itemStack.is(ModItems.CONDENSED_FIFTY_MILLION)) {
                total += 50_000_000L * itemStack.getCount();
                itemStack.setCount(0);
            } else if (itemStack.is(ModItems.CONDENSED_ONE_MILLION)) {
                total += 1_000_000L * itemStack.getCount();
                itemStack.setCount(0);
            } else if (itemStack.is(ModItems.CONDENSED_FIFTY_THOUSAND)) {
                total += 50_000L * itemStack.getCount();
                itemStack.setCount(0);
            } else if (itemStack.is(ModItems.CONDENSED_ONE_THOUSAND)) {
                total += 1_000L * itemStack.getCount();
                itemStack.setCount(0);
            } else if (itemStack.is(ModItems.CONDENSED_FIFTY)) {
                total += 50L * itemStack.getCount();
                itemStack.setCount(0);
            }
        }

        return total;
    }

    private static int countRequiredSlots(long amount) {
        int slots = 0;

        int oneB = (int) (amount / 1_000_000_000L);
        amount %= 1_000_000_000L;
        slots += Mth.positiveCeilDiv(oneB, 64);

        int fiftyM = (int) (amount / 50_000_000L);
        amount %= 50_000_000L;
        slots += Mth.positiveCeilDiv(fiftyM, 64);

        int oneM = (int) (amount / 1_000_000L);
        amount %= 1_000_000L;
        slots += Mth.positiveCeilDiv(oneM, 64);

        int fiftyK = (int) (amount / 50_000L);
        amount %= 50_000L;
        slots += Mth.positiveCeilDiv(fiftyK, 64);

        int oneK = (int) (amount / 1_000L);
        amount %= 1_000L;
        slots += Mth.positiveCeilDiv(oneK, 64);

        int fifty = (int) (amount / 50L);
        slots += Mth.positiveCeilDiv(fifty, 64);

        return slots;
    }

    private static long addCondensedItems(long amount, Inventory inventory) {
        if (amount <= 0) return 0L;

        int oneB = (int) (amount / 1_000_000_000L);
        amount %= 1_000_000_000L;

        int fiftyM = (int) (amount / 50_000_000L);
        amount %= 50_000_000L;

        int oneM = (int) (amount / 1_000_000L);
        amount %= 1_000_000L;

        int fiftyK = (int) (amount / 50_000L);
        amount %= 50_000L;

        int oneK = (int) (amount / 1_000L);
        amount %= 1_000L;

        int fifty = (int) (amount / 50L);

        addItemStacks(inventory, ModItems.CONDENSED_ONE_BILLION, oneB);
        addItemStacks(inventory, ModItems.CONDENSED_FIFTY_MILLION, fiftyM);
        addItemStacks(inventory, ModItems.CONDENSED_ONE_MILLION, oneM);
        addItemStacks(inventory, ModItems.CONDENSED_FIFTY_THOUSAND, fiftyK);
        addItemStacks(inventory, ModItems.CONDENSED_ONE_THOUSAND, oneK);
        addItemStacks(inventory, ModItems.CONDENSED_FIFTY, fifty);

        return oneB * 1_000_000_000L
                + fiftyM * 50_000_000L
                + oneM * 1_000_000L
                + fiftyK * 50_000L
                + oneK * 1_000L
                + fifty * 50L;
    }

    private static void addItemStacks(Inventory inventory, ItemLike item, int count) {
        while (count > 0) {
            int stackSize = Math.min(count, 64);
            inventory.add(new ItemStack(item, stackSize));
            count -= stackSize;
        }
    }
}
