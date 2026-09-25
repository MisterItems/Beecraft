package net.beecraft.menu;

import net.beecraft.Beecraft;
import net.beecraft.item.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

public class ModMenuType {
    public static final MenuType<HoneyPackMenu> HONEY_PACK = register("honey_pack", HoneyPackMenu::new);
    public static final MenuType<WormholeMenu> WORMHOLE = register("wormhole", (i, inventory) -> {
        ItemStack mainHand = inventory.player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = inventory.player.getItemInHand(InteractionHand.OFF_HAND);
        return new WormholeMenu(i, inventory, new SimpleContainer(54), 6, mainHand.is(ModItems.HONEY_WORMHOLE) ? mainHand : (offHand.is(ModItems.HONEY_WORMHOLE) ? offHand : null));
    });
    public static final MenuType<PlatinumWormholeMenu> PLATINUM_WORMHOLE = register("platinum_wormhole", (i, inventory) -> {
        ItemStack mainHand = inventory.player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack offHand = inventory.player.getItemInHand(InteractionHand.OFF_HAND);
        return new PlatinumWormholeMenu(i, inventory, new SimpleContainer(78), 6, mainHand.is(ModItems.PLATINUM_WORMHOLE) ? mainHand : (offHand.is(ModItems.PLATINUM_WORMHOLE) ? offHand : null));
    });
    public static final MenuType<TradeMenu> TRADE = register("trade", TradeMenu::new);

    public static final MenuType<HoneyAtmMenu> HONEY_ATM = register("honey_atm", HoneyAtmMenu::new);
    public static final MenuType<BlenderMenu> BLENDER = register("blender", BlenderMenu::new);
    public static final MenuType<RuneTableMenu> RUNETABLE = register("runetable", RuneTableMenu::new);
    public static final MenuType<BeecraftingMenu> BEECRAFTING = register("beecrafting", BeecraftingMenu::new);
    public static final MenuType<BeecraftingRecipeBookMenu> BEECRAFTING_RECIPE_BOOK = register("beecrafting_recipe_book", BeecraftingRecipeBookMenu::new);
    public static final MenuType<WeatherForecastMenu> WEATHER_FORECAST = register("weather_forecast", (i, inventory) -> new WeatherForecastMenu(i, ContainerLevelAccess.NULL));

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier) {
        return Registry.register(BuiltInRegistries.MENU, Beecraft.id(name), new MenuType<>(menuSupplier, FeatureFlags.VANILLA_SET));
    }

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier, FeatureFlag... featureFlags) {
        return Registry.register(BuiltInRegistries.MENU, Beecraft.id(name), new MenuType<>(menuSupplier, FeatureFlags.REGISTRY.subset(featureFlags)));
    }

    public static void init() {
    }
}