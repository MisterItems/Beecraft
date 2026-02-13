package net.beecraft.crafting;

import net.beecraft.Beecraft;
import net.beecraft.item.ModItems;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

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
    
    public static final List<Holder<BeecraftingRecipe>> JAMS = new ArrayList<>();
    public static final List<Holder<BeecraftingRecipe>> POWDERS = new ArrayList<>();

    // MILL
    static {
        registerJam(ModItems.OAK_APPLE, ModItems.OAK_APPLE_JAM);
        registerJam(ModItems.APRICOT, ModItems.APRICOT_JAM);
        registerJam(ModItems.ELDERBERRIES, ModItems.ELDERBERRY_JAM);
        registerJam(ModItems.GRAPES, ModItems.GRAPE_JAM);
        registerJam(ModItems.OLIVE, ModItems.OLIVE_JAM);
        registerJam(ModItems.BANANA, ModItems.BANANA_JAM);
        registerJam(ModItems.FIG, ModItems.FIG_JAM);
        registerJam(ModItems.CHERRIES, ModItems.CHERRIES_JAM);
        registerJam(ModItems.AVOCADO, ModItems.AVOCADO_JAM);
        registerJam(ModItems.RAISINS, ModItems.RAISIN_JAM);
        registerJam(ModItems.SQUASH, ModItems.SQUASH_JAM);
        registerJam(ModItems.GUAVA, ModItems.GUAVA_JAM);
        registerJam(ModItems.MULTI_HYPHAE, ModItems.MULTI_HYPHAE_JAM);
        registerJam(ModItems.PEAR, ModItems.PEAR_JAM);
        registerJam(ModItems.PLUM, ModItems.PLUM_JAM);
        registerJam(ModItems.BEANS, ModItems.BEANS_JAM);
        registerJam(ModItems.PICKLE, ModItems.PICKLE_JAM);
        registerJam(ModItems.AUBERGINE, ModItems.AUBERGINE_JAM);
        registerJam(ModItems.CAYENNE_PEPPER, ModItems.CAYENNE_PEPPER_JAM);
        registerJam(ModItems.HABANERO_PEPPER, ModItems.HABANERO_PEPPER_JAM);

        registerJam(ModItems.SLIME_WAD, ModItems.UNUSUALLY_LARGE_SLIME_CHUNK);

        registerJam(ModItems.POMEGRANATE, ModItems.POMEGRANATE_JAM);
        registerJam(ModItems.PAPAYA, ModItems.PAPAYA_JAM);
        registerJam(ModItems.DRAGONFRUIT, ModItems.DRAGONFRUIT_JAM);
        registerJam(ModItems.STARFRUIT, ModItems.STARFRUIT_JAM);
        registerJam(ModItems.RAMBUTAN, ModItems.RAMBUTAN_JAM);
        registerJam(ModItems.DURIAN, ModItems.DURIAN_JAM);
    }

    static {
        registerPowder(ModItems.OAK_APPLE_JAM, ModItems.WHITE_POWDER);
        registerPowder(ModItems.APRICOT_JAM, ModItems.WHITE_POWDER);
        registerPowder(ModItems.ELDERBERRY_JAM, ModItems.WHITE_POWDER);

        registerPowder(ModItems.GRAPE_JAM, ModItems.YELLOW_POWDER);
        registerPowder(ModItems.OLIVE_JAM, ModItems.YELLOW_POWDER);
        registerPowder(ModItems.FIG_JAM, ModItems.YELLOW_POWDER);

        registerPowder(ModItems.BANANA_JAM, ModItems.GREEN_POWDER);
        registerPowder(ModItems.AVOCADO_JAM, ModItems.GREEN_POWDER);
        registerPowder(ModItems.RAISIN_JAM, ModItems.GREEN_POWDER);

        registerPowder(ModItems.GUAVA_JAM, ModItems.PINK_POWDER);
        registerPowder(ModItems.CHERRIES_JAM, ModItems.PINK_POWDER);

        registerPowder(ModItems.SQUASH_JAM, ModItems.PURPLE_POWDER);
        registerPowder(ModItems.MULTI_HYPHAE_JAM, ModItems.PURPLE_POWDER);

        registerPowder(ModItems.PEAR_JAM, ModItems.BLUE_POWDER);
        registerPowder(ModItems.BEANS_JAM, ModItems.BLUE_POWDER);
        registerPowder(ModItems.PLUM_JAM, ModItems.BLUE_POWDER);
    }

    public static final BeecraftingRecipe MAGIC_SPROUT = register("magic_sprout", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MAGIC_SPROUT))
            .define('X', ModItems.SPROUT_MATTER, 4)
            .pattern("X")
            .build()
    );
    public static final BeecraftingRecipe SLIME_DROPS = register("slime_drops", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SLIME_DROPS, 10))
            .define('X', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 3)
            .pattern("X")
            .build()
    );
    public static final BeecraftingRecipe EVIL_MIX = register("evil_mix", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.EVIL_MIX))
            .define('B', ModItems.LARGE_BONE, 5)
            .define('M', ModItems.MUTATED_SPIDER_EYE, 5)
            .define('P', ModItems.PUTRID_FLESH, 5)
            .pattern("B")
            .pattern("M")
            .pattern("P")
            .build()
    );
    public static final BeecraftingRecipe DASTARDLY_DAQUIRI = register("dastardly_daquiri", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.DASTARDLY_DAIQUIRI))
            .define('E', ModItems.EVIL_MIX, 1)
            .define('P', ModItems.PLATINUM_INGOT, 2)
            .define('W', ModItems.WITHER_REMAINS, 8)
            .pattern("E")
            .pattern("P")
            .pattern("W")
            .build()
    );

    // GRINDER

    public static final BeecraftingRecipe SUPER_EVIL_MIX = register("super_evil_mix", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SUPER_EVIL_MIX))
            .define('1', ModItems.WITHER_REMAINS, 15)
            .define('2', ModItems.EVIL_MIX, 5)
            .define('3', ModItems.PLAGUED_SPIDER_EYE, 15)
            .pattern("1")
            .pattern("2")
            .pattern("3")
            .build()
    );
    public static final BeecraftingRecipe VIAL_OF_UNSTABLE_SLIME = register("vial_of_unstable_slime", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.VIAL_OF_UNSTABLE_SLIME))
            .define('1', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 10)
            .define('2', ModItems.PURPLE_POWDER, 2)
            .pattern("1")
            .pattern("2")
            .build()
    );
    public static final BeecraftingRecipe RAINBOW_SMOOTHIE = register("rainbow_smoothie", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.RAINBOW_SMOOTHIE))
            .define('1', ModItems.WHITE_POWDER, 5)
            .define('2', ModItems.YELLOW_POWDER, 5)
            .define('3', ModItems.GREEN_POWDER, 5)
            .define('4', ModItems.PINK_POWDER, 5)
            .define('5', ModItems.PURPLE_POWDER, 5)
            .pattern("1 5")
            .pattern("234")
            .build()
    );
    public static final BeecraftingRecipe ZENITH_MIX = register("zenith_mix", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ZENITH_MIX))
            .define('1', ModItems.VIAL_OF_UNSTABLE_SLIME, 5)
            .define('2', ModItems.BLUE_POWDER, 16)
            .define('3', ModItems.RAINBOW_SMOOTHIE, 10)
            .define('4', ModItems.SUPER_EVIL_MIX, 10)
            .pattern(" 1 ")
            .pattern("234")
            .build()
    );


    private static BeecraftingRecipe register(String name, BeecraftingRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }

    public static BeecraftingRecipe registerJam(Item froot, Item jam) {
        BeecraftingRecipe recipe = register(BuiltInRegistries.ITEM.getKey(jam).getPath(), BeecraftingRecipe.builder(
                        () -> new ItemStack(jam))
                .define('f', froot, 64)
                .pattern("f")
                .build()
        );
        JAMS.add(REGISTRY.wrapAsHolder(recipe));
        return recipe;
    }

    public static BeecraftingRecipe registerPowder(Item jam, Item powder) {
        BeecraftingRecipe recipe = register(BuiltInRegistries.ITEM.getKey(jam).getPath() + "_" + BuiltInRegistries.ITEM.getKey(powder).getPath(), BeecraftingRecipe.builder(
                        () -> new ItemStack(powder))
                .define('f', jam, 5)
                .pattern("f")
                .build()
        );
        POWDERS.add(REGISTRY.wrapAsHolder(recipe));
        return recipe;
    }
}
