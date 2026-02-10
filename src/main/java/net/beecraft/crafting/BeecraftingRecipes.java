package net.beecraft.crafting;

import net.beecraft.Beecraft;
import net.beecraft.item.ModItems;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;

public class BeecraftingRecipes {
    public static final ResourceKey<Registry<BeecraftingRecipe>> REGISTRY_KEY = ResourceKey
            .createRegistryKey(Beecraft.id("beecrafting_recipes"));
    public static final MappedRegistry<BeecraftingRecipe> REGISTRY = FabricRegistryBuilder
            .createSimple(REGISTRY_KEY)
            .attribute(RegistryAttribute.SYNCED)
            .buildAndRegister();

    public static final BeecraftingRecipe REN_RENCIPE = register("ren_rencipe", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ATOMIC_BEE_ICON))
            .define('X', ModItems.BEE_SLOT_13, 6)
            .define('B', ModItems.GOLD_TALISMAN, 1)
            .pattern(" X ")
            .pattern("XBX")
            .pattern(" X ")
            .build()
    );
    public static final BeecraftingRecipe BLUE_RENCIPE = register("blue_rencipe", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BLUE_POWDER))
            .define('#', ModItems.BLUE_POWDER, 6)
            .define('$', ModItems.BLUE_POWDER, 1)
            .pattern("$ ")
            .pattern(" #")
            .build()
    );
    public static final BeecraftingRecipe YELLOW_RENCIPE = register("yellow_rencipe", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.YELLOW_POWDER))
            .define('#', ModItems.YELLOW_POWDER, 6)
            .define('$', ModItems.YELLOW_POWDER, 1)
            .pattern("$ ")
            .pattern(" #")
            .pattern("# ")
            .build()
    );
    public static final BeecraftingRecipe LONG_RENCIPE = register("long_rencipe", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_BLOCK_QUINTUPLE))
            .define('E', ModItems.BEE_SLOT_11, 6)
            .define('V', ModItems.BEE_SLOT_1, 1)
            .pattern("EEV")
            .build()
    );

    private static BeecraftingRecipe register(String name, BeecraftingRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }
}
