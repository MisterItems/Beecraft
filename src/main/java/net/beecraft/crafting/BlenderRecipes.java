package net.beecraft.crafting;

import net.beecraft.Beecraft;
import net.beecraft.item.ModItems;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;

public class BlenderRecipes {
    public static final ResourceKey<Registry<BlenderRecipe>> REGISTRY_KEY = ResourceKey
            .createRegistryKey(Beecraft.id("blender_recipes"));
    public static final MappedRegistry<BlenderRecipe> REGISTRY = FabricRegistryBuilder
            .createSimple(REGISTRY_KEY)
            .attribute(RegistryAttribute.OPTIONAL)
            .buildAndRegister();

    public static final BlenderRecipe REN_RENCIPE = register("ren_rencipe", BlenderRecipe.builder(
                    () -> new ItemStack(ModItems.RARIUM_HYPERMIX))
            .add(ModItems.BEE_SLOT_13, 6)
            .add(ModItems.GOLD_TALISMAN, 2)
            .add(ModItems.YELLOW_POWDER, 118)
            .build()
    );
    public static final BlenderRecipe BLUE_RENCIPE = register("blue_rencipe", BlenderRecipe.builder(
                    () -> new ItemStack(ModItems.STRENGTH_TALISMAN))
            .add(ModItems.BLUE_POWDER, 8)
            .add(ModItems.PLATINUM_INGOT, 12)
            .add(ModItems.YELLOW_POWDER, 16)
            .build()
    );

    private static BlenderRecipe register(String name, BlenderRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }
}
