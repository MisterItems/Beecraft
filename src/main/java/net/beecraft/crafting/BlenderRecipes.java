package net.beecraft.crafting;

import com.mojang.datafixers.util.Pair;
import net.beecraft.Beecraft;
import net.beecraft.item.ModItems;
import net.beecraft.item.RuneEntry;
import net.beecraft.item.RuneType;
import net.beecraft.item.component.ModComponents;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class BlenderRecipes {
    public static final ResourceKey<Registry<BlenderRecipe>> REGISTRY_KEY = ResourceKey
            .createRegistryKey(Beecraft.id("blender_recipes"));
    public static final MappedRegistry<BlenderRecipe> REGISTRY = FabricRegistryBuilder
            .createSimple(REGISTRY_KEY)
            .attribute(RegistryAttribute.OPTIONAL)
            .buildAndRegister();

//    public static final BlenderRecipe REN_RENCIPE = register("ren_rencipe", BlenderRecipe.builder(
//                    () -> new ItemStack(ModItems.RARIUM_HYPERMIX))
//            .add(ModItems.BEE_SLOT_13, 6)
//            .add(ModItems.GOLD_TALISMAN, 2)
//            .add(ModItems.YELLOW_POWDER, 118)
//            .build()
//    );
//    public static final BlenderRecipe BLUE_RENCIPE = register("blue_rencipe", BlenderRecipe.builder(
//                    () -> new ItemStack(ModItems.STRENGTH_TALISMAN))
//            .add(ModItems.BLUE_POWDER, 8)
//            .add(ModItems.PLATINUM_INGOT, 12)
//            .add(ModItems.YELLOW_POWDER, 16)
//            .build()
//    );


    static {
        for (int i = 1; i <= 5; i++) {
            registerRuneSimple(RuneType.TRIGGERING, i);
            registerRuneSimple(RuneType.GATHERER, i);
            registerRuneSimple(RuneType.TOKENIZING, i);
            registerRuneSimple(RuneType.PHOTOSYNTHESIS, i);
            registerRuneSimple(RuneType.WELL_ROUNDED, i);
            registerRuneSimple(RuneType.STANK, i);

            registerRuneComplex(RuneType.FRUITSPLOSION, i);
            registerRuneComplex(RuneType.TOOLIGHT, i);
            registerRuneComplex(RuneType.TOOLON, i);
            registerRuneComplex(RuneType.MITOSIS, i);
            registerRuneComplex(RuneType.FRUITOS, i);
            registerRuneComplex(RuneType.LOW_HANGING, i);
            registerRuneComplex(RuneType.COAGEXCHANGE, i);
            registerRuneComplex(RuneType.WELL_TAKEN, i);
            registerRuneComplex(RuneType.SLIMEIFICATION, i);
            registerRuneComplex(RuneType.HEAVENLY, i);
            registerRuneComplex(RuneType.BLOWTHROUGH, i);
        }
    }

    public static BlenderRecipe registerRuneSimple(RuneType runeType, int tier) {
        ItemStack runeStack = new ItemStack(ModItems.RUNE);
        runeStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, tier - 1));
        ItemStack runeUpgrader = runeStack;

        Item rarium = ModItems.RARIUM_HYPERMIX;

        BlenderRecipe.Builder builder = BlenderRecipe.builder(
                        () -> {
                            ItemStack itemStack = new ItemStack(ModItems.RUNE);
                            itemStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, tier));
                            return itemStack;
                        })
                .add(getJamEquivalentToRune(runeType), getJamCountFromRuneSingle(tier));

        if (tier >= 5)
            builder.add(rarium, 32);
        if (tier > 1)
            builder.add(runeUpgrader);

        return register(runeType.getSerializedName() + "_" + tier, builder.build());
    }

    public static BlenderRecipe registerRuneComplex(RuneType runeType, int tier) {
        ItemStack runeStack = new ItemStack(ModItems.RUNE);
        runeStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, tier - 1));
        ItemStack runeUpgrader = runeStack;

        Item rarium = ModItems.RARIUM_HYPERMIX;

        Pair<RuneType, RuneType> pair = getRuneTypeDecomposition(runeType);

        BlenderRecipe.Builder builder = BlenderRecipe.builder(
                        () -> {
                            ItemStack itemStack = new ItemStack(ModItems.RUNE);
                            itemStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, tier));
                            return itemStack;
                        })
                .add(getJamEquivalentToRune(pair.getFirst()), getJamCountFromRuneDouble(tier))
                .add(getJamEquivalentToRune(pair.getSecond()), getJamCountFromRuneDouble(tier));

        if (tier >= 5)
            builder.add(rarium, 32);
        if (tier > 1)
            builder.add(runeUpgrader);

        return register(runeType.getSerializedName() + "_" + tier, builder.build());
    }

    public static Item getJamEquivalentToRune(RuneType runeType) {
        return switch (runeType) {
            case TRIGGERING -> ModItems.POMEGRANATE_JAM;
            case GATHERER -> ModItems.PAPAYA_JAM;
            case TOKENIZING -> ModItems.DRAGONFRUIT_JAM;
            case PHOTOSYNTHESIS -> ModItems.STARFRUIT_JAM;
            case WELL_ROUNDED -> ModItems.RAMBUTAN_JAM;
            case STANK -> ModItems.DURIAN_JAM;

            default -> ModItems.RARIUM_HYPERMIX; // iono
        };
    }

    public static Pair<RuneType, RuneType> getRuneTypeDecomposition(RuneType runeType) {
        return switch (runeType) {
            case FRUITSPLOSION -> Pair.of(RuneType.TRIGGERING, RuneType.GATHERER);
            case TOOLIGHT -> Pair.of(RuneType.TRIGGERING, RuneType.PHOTOSYNTHESIS);
            case TOOLON -> Pair.of(RuneType.TRIGGERING, RuneType.WELL_ROUNDED);
            case MITOSIS -> Pair.of(RuneType.TRIGGERING, RuneType.STANK);

            case FRUITOS -> Pair.of(RuneType.GATHERER, RuneType.TOKENIZING);
            case LOW_HANGING -> Pair.of(RuneType.GATHERER, RuneType.WELL_ROUNDED);
            case COAGEXCHANGE -> Pair.of(RuneType.GATHERER, RuneType.STANK);

            case WELL_TAKEN -> Pair.of(RuneType.TOKENIZING, RuneType.WELL_ROUNDED);
            case SLIMEIFICATION -> Pair.of(RuneType.TOKENIZING, RuneType.STANK);

            case HEAVENLY -> Pair.of(RuneType.PHOTOSYNTHESIS, RuneType.WELL_ROUNDED);

            case BLOWTHROUGH -> Pair.of(RuneType.WELL_ROUNDED, RuneType.STANK);

            default -> Pair.of(RuneType.TRIGGERING, RuneType.TRIGGERING);
        };
    }

    public static int getJamCountFromRuneSingle(int tier) {
        return switch (tier) {
            case 1 -> 4;
            case 2 -> 32;
            case 3 -> 96;
            case 4 -> 256;
            case 5 -> 256;
            default -> 256;
        };
    }

    public static int getJamCountFromRuneDouble(int tier) {
        return switch (tier) {
            case 1 -> 2;
            case 2 -> 16;
            case 3 -> 48;
            case 4 -> 128;
            case 5 -> 128;
            default -> 128;
        };
    }

    private static BlenderRecipe register(String name, BlenderRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }
}
