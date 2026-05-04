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
            registerRuneSimple(RuneType.CLEMTANE, i);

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
            registerRuneComplex(RuneType.QUANTAMETHES, i);
            registerRuneComplex(RuneType.RAREX, i);
            registerRuneComplex(RuneType.LIMITATIONS, i);
            registerRuneComplex(RuneType.HYDRO, i);
            registerRuneComplex(RuneType.MISSING, i);
            registerRuneComplex(RuneType.FALSE, i);
        }
    }

    public static BlenderRecipe registerRuneSimple(RuneType runeType, int tier) {
        BlenderRecipe.Builder builder = BlenderRecipe.builder(
                        () -> {
                            ItemStack itemStack = new ItemStack(ModItems.RUNE);
                            itemStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, tier));
                            return itemStack;
                        })
                .add(runeType.jam.get().left().orElseThrow(), getJamCountFromRune(tier));

        if (tier >= 5)
            builder.add(ModItems.RARIUM_HYPERMIX, 1);
        if (tier > 1)
            builder.add(ModItems.RUNE, 1, itemStack -> {
                RuneEntry entry = itemStack.get(ModComponents.RUNE_ENTRY);
                return entry != null && entry.type() == runeType && entry.tier() == tier - 1;
            });

        return register(runeType.getSerializedName() + "_" + tier, builder.build());
    }

    public static BlenderRecipe registerRuneComplex(RuneType runeType, int tier) {
        Pair<Item, Item> pair = runeType.jam.get().right().orElseThrow();

        BlenderRecipe.Builder builder = BlenderRecipe.builder(
                        () -> {
                            ItemStack itemStack = new ItemStack(ModItems.RUNE);
                            itemStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, tier));
                            return itemStack;
                        })
                .add(pair.getFirst(), getJamCountFromRune(tier) / 2)
                .add(pair.getSecond(), getJamCountFromRune(tier) / 2);

        if (tier >= 5)
            builder.add(ModItems.RARIUM_HYPERMIX, 1);
        if (tier > 1)
            builder.add(ModItems.RUNE, 1, itemStack -> {
                RuneEntry entry = itemStack.get(ModComponents.RUNE_ENTRY);
                return entry != null && entry.type() == runeType && entry.tier() == tier - 1;
            });

        return register(runeType.getSerializedName() + "_" + tier, builder.build());
    }

    public static int getJamCountFromRune(int tier) {
        return switch (tier) {
            case 1 -> 2;
            case 2 -> 4;
            case 3 -> 8;
            default -> 16;
        };
    }

    private static BlenderRecipe register(String name, BlenderRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }
}
