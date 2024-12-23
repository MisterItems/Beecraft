package net.misteritems.beecraft.menu;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.misteritems.beecraft.Beecraft;

public class ModMenuType {
    public static final MenuType<HoneyPackMenu> HONEY_PACK = register("honeypack", HoneyPackMenu::new);

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier) {
        return Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), new MenuType<>(menuSupplier, FeatureFlags.VANILLA_SET));
    }

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier, FeatureFlag... featureFlags) {
        return Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name), new MenuType<>(menuSupplier, FeatureFlags.REGISTRY.subset(featureFlags)));
    }

    public static void init() {
    }
}