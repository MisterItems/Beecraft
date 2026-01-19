package net.misteritems.beecraft.menu;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.item.ModItems;

public class ModMenuType {
    public static final MenuType<HoneyPackMenu> HONEY_PACK = register("honeypack", HoneyPackMenu::new);
    public static final MenuType<WormholeMenu> WORMHOLE = register("wormhole", (i, inventory) -> {
        ItemStack mainHand = inventory.player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = inventory.player.getItemInHand(InteractionHand.OFF_HAND);
        return new WormholeMenu(i, inventory, new SimpleContainer(54), 6, mainHand.is(ModItems.HONEY_WORMHOLE) ? mainHand : (offHand.is(ModItems.HONEY_WORMHOLE) ? offHand : null));
    });
    public static final MenuType<MuseumTalismanMenu> MUSEUM_TALISMAN = register("museum_talisman", (i, inventory) -> {
        ItemStack mainHand = inventory.player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = inventory.player.getItemInHand(InteractionHand.OFF_HAND);
        return new MuseumTalismanMenu(i, inventory, new SimpleContainer(54), 6, mainHand.is(ModItems.HONEY_WORMHOLE) ? mainHand : (offHand.is(ModItems.HONEY_WORMHOLE) ? offHand : null));
    });
    public static final MenuType<TradeMenu> TRADE = register("trade", TradeMenu::new);

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier) {
        return Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), new MenuType<>(menuSupplier, FeatureFlags.VANILLA_SET));
    }

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier, FeatureFlag... featureFlags) {
        return Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), new MenuType<>(menuSupplier, FeatureFlags.REGISTRY.subset(featureFlags)));
    }

    public static void init() {
    }
}