package net.beecraft.crafting;

import net.beecraft.Beecraft;
import net.beecraft.item.ModItems;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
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

    // BASIC SHOP: TOOLS
    public static final BeecraftingRecipe RAKE = register("rake", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.RAKE))
            .define('h', ModItems.CONDENSED_FIFTY, 1)
            .pattern("h")
            .build()
    );
    public static final BeecraftingRecipe MAGNET = register("magnet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MAGNET))
            .define('h', ModItems.CONDENSED_FIFTY, 3)
            .pattern("h")
            .build()
    );
    public static final BeecraftingRecipe SWORD = register("sword", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SWORD_COLLECTOR))
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("h")
            .build()
    );
    public static final BeecraftingRecipe BROOM = register("broom", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BROOM))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 1)
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("Hh")
            .build()
    );

    // BASIC SHOP: BEE STUFF
    public static final BeecraftingRecipe ROYAL_JELLY = register("royal_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ROYAL_JELLY))
            .define('h', ModItems.CONDENSED_FIFTY, 2)
            .pattern("h")
            .build()
    );
    public static final BeecraftingRecipe FIRST_BEE_SLOT = register("first_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_1))
            .define('h', ModItems.CONDENSED_FIFTY, 3)
            .pattern("h")
            .build()
    );
    public static final BeecraftingRecipe SECOND_BEE_SLOT = register("second_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_2))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 1)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe THIRD_BEE_SLOT = register("third_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_3))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 2)
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("Hh")
            .build()
    );

    // GRINDER
    static {
        registerJam(ModItems.OAK_APPLE, ModItems.OAK_APPLE_JAM);
        registerJam(ModItems.APRICOT, ModItems.APRICOT_JAM);
        registerJam(ModItems.ELDERBERRIES, ModItems.ELDERBERRY_JAM);
    }


    private static BeecraftingRecipe register(String name, BeecraftingRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }

    public static BeecraftingRecipe registerJam(Item froot, Item jam) {
        return register(BuiltInRegistries.ITEM.getKey(jam).getPath(), BeecraftingRecipe.builder(
                        () -> new ItemStack(jam))
                .define('f', froot, 64)
                .pattern("f")
                .build()
        );
    }
}
