package net.beecraft.crafting;

import net.beecraft.Beecraft;
import net.beecraft.item.JellyBias;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.util.MoleType;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class BeecraftingRecipes {
    public static final ResourceKey<Registry<BeecraftingRecipe>> REGISTRY_KEY = ResourceKey
            .createRegistryKey(Beecraft.id("beecrafting_recipes"));
    public static final MappedRegistry<BeecraftingRecipe> REGISTRY = FabricRegistryBuilder
            .createSimple(REGISTRY_KEY)
            .attribute(RegistryAttribute.OPTIONAL)
            .buildAndRegister();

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
    public static final List<Holder<BeecraftingRecipe>> JELLY_INFUSIONS = new ArrayList<>();

    // MILL
    static {
        registerJam(ModItems.OAK_APPLE, ModItems.OAK_APPLE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.APRICOT, ModItems.APRICOT_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.ELDERBERRIES, ModItems.ELDERBERRY_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.GRAPES, ModItems.GRAPE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.OLIVE, ModItems.OLIVE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.BANANA, ModItems.BANANA_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.FIG, ModItems.FIG_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.CHERRIES, ModItems.CHERRIES_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.AVOCADO, ModItems.AVOCADO_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.RAISINS, ModItems.RAISIN_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.SQUASH, ModItems.SQUASH_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.GUAVA, ModItems.GUAVA_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.MULTI_HYPHAE, ModItems.MULTI_HYPHAE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.PEAR, ModItems.PEAR_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.PLUM, ModItems.PLUM_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.BEANS, ModItems.BEANS_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.PICKLE, ModItems.PICKLE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.AUBERGINE, ModItems.AUBERGINE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.CAYENNE_PEPPER, ModItems.CAYENNE_PEPPER_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.HABANERO_PEPPER, ModItems.HABANERO_PEPPER_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.TANGERINE, ModItems.TANGERINE_JAM, SoundEvents.HONEY_BLOCK_STEP);

        registerJam(ModItems.SLIME_WAD, ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, SoundEvents.HONEY_BLOCK_STEP);

        registerJam(ModItems.POMEGRANATE, ModItems.POMEGRANATE_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.PAPAYA, ModItems.PAPAYA_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.DRAGONFRUIT, ModItems.DRAGONFRUIT_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.STARFRUIT, ModItems.STARFRUIT_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.RAMBUTAN, ModItems.RAMBUTAN_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.DURIAN, ModItems.DURIAN_JAM, SoundEvents.HONEY_BLOCK_STEP);
        registerJam(ModItems.PASSIONFRUIT, ModItems.PASSIONFRUIT_JAM, SoundEvents.HONEY_BLOCK_STEP);
    }

    static {
        registerPowder(ModItems.OAK_APPLE_JAM, ModItems.WHITE_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.APRICOT_JAM, ModItems.WHITE_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.ELDERBERRY_JAM, ModItems.WHITE_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.GRAPE_JAM, ModItems.YELLOW_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.OLIVE_JAM, ModItems.YELLOW_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.FIG_JAM, ModItems.YELLOW_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.BANANA_JAM, ModItems.GREEN_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.AVOCADO_JAM, ModItems.GREEN_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.RAISIN_JAM, ModItems.GREEN_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.GUAVA_JAM, ModItems.PINK_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.CHERRIES_JAM, ModItems.PINK_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.SQUASH_JAM, ModItems.PURPLE_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.MULTI_HYPHAE_JAM, ModItems.PURPLE_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.PEAR_JAM, ModItems.BLUE_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.BEANS_JAM, ModItems.BLUE_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.PLUM_JAM, ModItems.BLUE_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.PICKLE_JAM, ModItems.YELLOW_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.AUBERGINE_JAM, ModItems.YELLOW_POWDER, SoundEvents.POWDER_SNOW_BREAK);

        registerPowder(ModItems.CAYENNE_PEPPER_JAM, ModItems.RED_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.HABANERO_PEPPER_JAM, ModItems.RED_POWDER, SoundEvents.POWDER_SNOW_BREAK);
        registerPowder(ModItems.TANGERINE_JAM, ModItems.ORANGE_POWDER, SoundEvents.POWDER_SNOW_BREAK);
    }

    public static final BeecraftingRecipe MAGIC_SPROUT = register("magic_sprout", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MAGIC_SPROUT))
            .define('X', ModItems.SPROUT_MATTER, 4)
            .pattern("X")
            .build()
    );
    public static final BeecraftingRecipe SPROUT_MATTER = register("sprout_matter", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SPROUT_MATTER, 4))
            .define('X', ModItems.MAGIC_SPROUT, 1)
            .pattern("X")
            .build()
    );
    public static final BeecraftingRecipe SLIME_DROPS = register("slime_drops", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SLIME_DROPS, 10))
            .define('X', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 1)
            .pattern("X")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.HONEY_BLOCK_STEP), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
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
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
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
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe VIAL_OF_UNSTABLE_SLIME = register("vial_of_unstable_slime", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.VIAL_OF_UNSTABLE_SLIME))
            .define('1', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 10)
            .define('2', ModItems.PURPLE_POWDER, 2)
            .pattern("1")
            .pattern("2")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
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
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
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
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe TREACHEROUS_TONIC = register("treacherous_tonic", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.TREACHEROUS_TONIC))
            .define('d', ModItems.DASTARDLY_DAIQUIRI, 3)
            .define('f', ModItems.FROZEN_FEMUR, 16)
            .define('r', ModItems.RAINBOW_SMOOTHIE, 1)
            .pattern("d")
            .pattern("f")
            .pattern("r")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );

    // SHOP 2
    public static final BeecraftingRecipe SHEARS = register("shears", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SHEARS_COLLECTOR))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 4)
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("Hh")
            .build()
    );
    public static final BeecraftingRecipe SCYTHE = register("scythe", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SCYTHE))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 7)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe LARGE_MALLET = register("large_mallet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.LARGE_MALLET))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 10)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe HONEY_SCEPTRE = register("honey_sceptre", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HONEY_SCEPTRE))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 1)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 5)
            .pattern("fH")
            .build()
    );

    public static final BeecraftingRecipe POLLEN_HELMET = register("pollen_helmet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_HELMET))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 6)
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("Hh")
            .build()
    );
    public static final BeecraftingRecipe POLLEN_CHESTPLATE = register("pollen_chestplate", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_CHESTPLATE))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 15)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe POLLEN_LEGGINGS = register("pollen_leggings", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_LEGGINGS))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 1)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 10)
            .pattern("fH")
            .build()
    );
    public static final BeecraftingRecipe POLLEN_BOOTS = register("pollen_boots", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_BOOTS))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 45)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe POLLEN_GLOVES = register("pollen_gloves", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_GLOVES))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 44)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe POLLEN_BELT = register("pollen_belt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_BELT))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 32)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe POLLEN_CHARM = register("pollen_charm", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_CHARM))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 22)
            .pattern("H")
            .build()
    );

    public static final BeecraftingRecipe POLLEN_COMPRESSOR = register("pollen_compressor", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.POLLEN_COMPRESSOR))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 7)
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("Hh")
            .build()
    );
    public static final BeecraftingRecipe HONEY_WORMHOLE = register("honey_wormhole", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HONEY_WORMHOLE))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 5)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe ACACIA_WARP_WAND = register("acacia_warp_wand", BeecraftingRecipe.builder(
                    () -> {
                        ItemStack f4 = new ItemStack(ModItems.WARP_WAND);
                        f4.set(ModComponents.TELEPORT_POS, new BlockPos(-40, -48, -56));
                        f4.set(DataComponents.ITEM_NAME, Component.literal("Acacia Warp Wand"));
                        return f4;
                    })
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 1)
            .pattern("H")
            .build()
    );

    public static final BeecraftingRecipe MAJESTIC_JELLY = register("majestic_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MAJESTIC_JELLY))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 1)
            .define('h', ModItems.CONDENSED_FIFTY, 10)
            .pattern("Hh")
            .build()
    );
    public static final BeecraftingRecipe FOURTH_BEE_SLOT = register("fourth_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_4))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 11)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe FIFTH_BEE_SLOT = register("fifth_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_5))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 1)
            .pattern("f")
            .build()
    );
    public static final BeecraftingRecipe SIXTH_BEE_SLOT = register("sixth_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_6))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 3)
            .pattern("f")
            .build()
    );


    // hive shop

    public static final BeecraftingRecipe GOLDEN_SAW = register("golden_saw", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_SAW))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 4)
            .pattern("f")
            .build()
    );
    public static final BeecraftingRecipe FRYING_PAN = register("frying_pan", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.FRYING_PAN))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 8)
            .pattern("f")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_SCEPTRE = register("platinum_sceptre", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_SCEPTRE))
            .define('1', ModItems.WHITE_POWDER, 5)
            .define('2', ModItems.YELLOW_POWDER, 5)
            .define('3', ModItems.GREEN_POWDER, 5)
            .define('4', ModItems.PINK_POWDER, 5)
            .define('5', ModItems.EVIL_MIX, 5)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 1)
            .pattern("1 4")
            .pattern(" F ")
            .pattern("253")
            .build()
    );

    public static final BeecraftingRecipe FRUIT_JAMMER = register("fruit_jammer", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.FRUIT_JAMMER))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 2)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 25)
            .pattern("fH")
            .build()
    );
    public static final BeecraftingRecipe SUPER_POLLEN_COMPRESSOR = register("super_pollen_compressor", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SUPER_POLLEN_COMPRESSOR))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 6)
            .pattern("f")
            .build()
    );
    public static final BeecraftingRecipe HONEY_CONDENSER = register("honey_condenser", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HONEY_CONDENSER))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 25)
            .pattern("H")
            .build()
    );

    public static final BeecraftingRecipe SACRILEGIOUS_JELLY = register("sacrilegious_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SACRILEGIOUS_JELLY))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 15)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe EVENT_JELLY = register("event_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.EVENTS_JELLY))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 10)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe SEVENTH_BEE_SLOT = register("seventh_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_7))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 5)
            .pattern("f")
            .build()
    );
    public static final BeecraftingRecipe EIGHT_BEE_SLOT = register("eight_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_8))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 13)
            .pattern("f")
            .build()
    );
    public static final BeecraftingRecipe NINTH_BEE_SLOT = register("ninth_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_9))
            .define('F', ModItems.CONDENSED_ONE_MILLION, 1)
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 5)
            .pattern("Ff")
            .build()
    );
    public static final BeecraftingRecipe EVENT_BEE_SLOT = register("event_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_13))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 10)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 25)
            .pattern("fH")
            .build()
    );

    public static final BeecraftingRecipe GOLDEN_HONEY_CHARM = register("golden_honey_charm", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_CHARM))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 5)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 25)
            .define('e', ModItems.POLLEN_CHARM, 1)
            .pattern("fHe")
            .build()
    );
    public static final BeecraftingRecipe GOLDEN_HONEY_HELMET = register("golden_honey_helmet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_HELMET))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 3)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 15)
            .define('e', ModItems.POLLEN_HELMET, 1)
            .pattern("fHe")
            .build()
    );
    public static final BeecraftingRecipe GOLDEN_HONEY_CHESTPLATE = register("golden_honey_chestplate", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_CHESTPLATE))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 6)
            .define('e', ModItems.POLLEN_CHESTPLATE, 1)
            .pattern("fe")
            .build()
    );
    public static final BeecraftingRecipe GOLDEN_HONEY_LEGGINGS = register("golden_honey_leggings", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_LEGGINGS))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 15)
            .define('e', ModItems.POLLEN_LEGGINGS, 1)
            .pattern("fe")
            .build()
    );
    public static final BeecraftingRecipe GOLDEN_HONEY_BOOTS = register("golden_honey_boots", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_BOOTS))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 10)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 15)
            .define('e', ModItems.POLLEN_BOOTS, 1)
            .pattern("fHe")
            .build()
    );
    public static final BeecraftingRecipe GOLDEN_HONEY_BELT = register("golden_honey_belt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_BELT))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 9)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 5)
            .define('e', ModItems.POLLEN_BELT, 1)
            .pattern("fHe")
            .build()
    );
    public static final BeecraftingRecipe GOLDEN_HONEY_GLOVES = register("golden_honey_gloves", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GOLDEN_HONEY_GLOVES))
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 12)
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 35)
            .define('e', ModItems.POLLEN_GLOVES, 1)
            .pattern("fHe")
            .build()
    );

    // top shop

    public static final BeecraftingRecipe BLASPHEMOUS_JELLY = register("blasphemous_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BLASPHEMOUS_JELLY))
            .define('H', ModItems.CONDENSED_ONE_THOUSAND, 25)
            .pattern("H")
            .build()
    );
    public static final BeecraftingRecipe TENTH_BEE_SLOT = register("tenth_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_10))
            .define('F', ModItems.CONDENSED_ONE_MILLION, 3)
            .pattern("F")
            .build()
    );
    public static final BeecraftingRecipe ELEVENTH_BEE_SLOT = register("eleventh_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_11))
            .define('F', ModItems.CONDENSED_ONE_MILLION, 6)
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 10)
            .pattern("Ff")
            .build()
    );
    public static final BeecraftingRecipe TWELFTH_BEE_SLOT = register("twelfth_bee_slot", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BEE_SLOT_12))
            .define('F', ModItems.CONDENSED_ONE_MILLION, 10)
            .pattern("F")
            .build()
    );

    public static final BeecraftingRecipe TRAJECTORIAL_NEWTON_SCOOPER = register("trajectorial_newton_scooper", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER))
            .define('F', ModItems.CONDENSED_ONE_MILLION, 5)
            .pattern("F")
            .build()
    );

    public static final BeecraftingRecipe PLATINUM_HONEY_CHARM = register("platinum_honey_charm", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_CHARM))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 4)
            .define('e', ModItems.GOLDEN_HONEY_CHARM, 1)
            .pattern("ppp")
            .pattern("epF")
            .pattern("ppp")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_HONEY_BOOTS = register("platinum_honey_boots", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_BOOTS))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 7)
            .define('e', ModItems.GOLDEN_HONEY_BOOTS, 1)
            .pattern("pep")
            .pattern("pFp")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_HONEY_LEGGINGS = register("platinum_honey_leggings", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_LEGGINGS))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 10)
            .define('e', ModItems.GOLDEN_HONEY_LEGGINGS, 1)
            .pattern("ppp")
            .pattern("pFp")
            .pattern("pep")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_HONEY_CHESTPLATE = register("platinum_honey_chestplate", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_CHESTPLATE))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 5)
            .define('e', ModItems.GOLDEN_HONEY_CHESTPLATE, 1)
            .pattern("pep")
            .pattern("pFp")
            .pattern("ppp")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_HONEY_HELMET = register("platinum_honey_helmet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_HELMET))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 3)
            .define('e', ModItems.GOLDEN_HONEY_HELMET, 1)
            .pattern("ppp")
            .pattern("pFp")
            .pattern(" e ")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_HONEY_BELT = register("platinum_honey_belt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_BELT))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 6)
            .define('e', ModItems.GOLDEN_HONEY_BELT, 1)
            .pattern(" F ")
            .pattern("pep")
            .pattern("ppp")
            .build()
    );
    public static final BeecraftingRecipe PLATINUM_HONEY_GLOVES = register("platinum_honey_gloves", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_HONEY_GLOVES))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 2)
            .define('e', ModItems.GOLDEN_HONEY_GLOVES, 1)
            .pattern("epp")
            .pattern("   ")
            .pattern("Fpp")
            .build()
    );

    public static final BeecraftingRecipe PLATINUM_WORMHOLE = register("platinum_wormhole", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PLATINUM_WORMHOLE))
            .define('p', ModItems.PLATINUM_INGOT, 1)
            .define('f', ModItems.CONDENSED_FIFTY_THOUSAND, 10)
            .pattern("ppp")
            .pattern("pfp")
            .pattern("ppp")
            .build()
    );

    public static final BeecraftingRecipe EXPLOSCYTHE = register("exploscythe", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.EXPLOSCYTHE))
            .define('p', ModItems.PLATINUM_INGOT, 64)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 25)
            .define('j', ModItems.POMEGRANATE_JAM, 2)
            .define('J', ModItems.DRAGONFRUIT_JAM, 2)
            .pattern("jJ")
            .pattern(" F")
            .pattern(" p")
            .build()
    );
    public static final BeecraftingRecipe COAGO_BALLER = register("coago_baller", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.COAGO_BALLER))
            .define('p', ModItems.PLATINUM_INGOT, 64)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 25)
            .define('s', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 64)
            .define('j', ModItems.PAPAYA_JAM, 2)
            .define('J', ModItems.DRAGONFRUIT_JAM, 2)
            .pattern("sss")
            .pattern("sFs")
            .pattern("jpJ")
            .build()
    );
    public static final BeecraftingRecipe REDSTONE_DOOHICKEY = register("redstone_doohickey", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.REDSTONE_DOOHICKEY))
            .define('p', ModItems.PLATINUM_INGOT, 64)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 25)
            .define('j', ModItems.PAPAYA_JAM, 2)
            .define('J', ModItems.STARFRUIT_JAM, 2)
            .pattern("j J")
            .pattern(" F ")
            .pattern(" p ")
            .build()
    );

    public static final BeecraftingRecipe MULTI_PURPOSE_COMPRESSOR = register("multi_purpose_compressor", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MULTI_PURPOSE_COMPRESSOR))
            .define('F', ModItems.CONDENSED_ONE_MILLION, 1)
            .define('1', ModItems.POLLEN_COMPRESSOR, 1)
            .define('2', ModItems.SUPER_POLLEN_COMPRESSOR, 1)
            .define('3', ModItems.FRUIT_JAMMER, 1)
            .define('4', ModItems.HONEY_CONDENSER, 1)
            .pattern(" 1 ")
            .pattern("2F3")
            .pattern(" 4 ")
            .build()
    );

    // top top shop
    public static final BeecraftingRecipe ULTIMATE_TALISMAN_MKINF = register("ultimate_talisman_mkinf", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ULTIMATE_TALISMAN_MKINF))
            .define('s', ModItems.STRENGTH_TALISMAN, 1)
            .define('w', ModItems.WEST_TALISMAN_MK3, 1)
            .define('m', ModItems.MAD_SCIENTIST_TALISMAN_MK3, 1)
            .define('c', ModItems.COLLECTION_TALISMAN_MK3, 1)
            .pattern(" s ")
            .pattern("w m")
            .pattern(" c ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe ALL_PURPOSE_COMPRESSOR = register("all_purpose_compressor", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ALL_PURPOSE_COMPRESSOR))
            .define('m', ModItems.MULTI_PURPOSE_COMPRESSOR, 1)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 15)
            .define('r', ModItems.RAINBOW_SMOOTHIE, 5)
            .define('s', ModItems.MAGIC_SPROUT, 32)
            .pattern(" m ")
            .pattern("sFr")
            .build()
    );
    public static final BeecraftingRecipe EVOLVED_JELLY = register("evolved_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.EVOLVED_JELLY))
            .define('r', ModItems.ROYAL_JELLY, 8)
            .define('m', ModItems.MAJESTIC_JELLY, 8)
            .define('s', ModItems.SACRILEGIOUS_JELLY, 8)
            .define('e', ModItems.EVENTS_JELLY, 8)
            .define('b', ModItems.BLASPHEMOUS_JELLY, 8)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 1)
            .pattern("rms")
            .pattern("eFb")
            .build()
    );

    public static final BeecraftingRecipe PRISMATIC_WAX_HELMET = register("prismatic_wax_helmet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_HELMET))
            .define('e', ModItems.PLATINUM_HONEY_HELMET, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('F', ModItems.CONDENSED_ONE_MILLION, 64)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern("pdp")
            .pattern("Fer")
            .build()
    );
    public static final BeecraftingRecipe PRISMATIC_WAX_CHESTPLATE = register("prismatic_wax_chestplate", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_CHESTPLATE))
            .define('e', ModItems.PLATINUM_HONEY_CHESTPLATE, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 7)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern("pep")
            .pattern("drd")
            .pattern("pmp")
            .build()
    );
    public static final BeecraftingRecipe PRISMATIC_WAX_LEGGINGS = register("prismatic_wax_leggings", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_LEGGINGS))
            .define('e', ModItems.PLATINUM_HONEY_LEGGINGS, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 5)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern("pep")
            .pattern("r m")
            .pattern("d d")
            .build()
    );
    public static final BeecraftingRecipe PRISMATIC_WAX_BOOTS = register("prismatic_wax_boots", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_BOOTS))
            .define('e', ModItems.PLATINUM_HONEY_BOOTS, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 2)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern("r m")
            .pattern("d d")
            .pattern("pep")
            .build()
    );
    public static final BeecraftingRecipe PRISMATIC_WAX_CHARM = register("prismatic_wax_charm", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_CHARM))
            .define('e', ModItems.PLATINUM_HONEY_CHARM, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 3)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern(" p ")
            .pattern("rem")
            .pattern(" d ")
            .build()
    );
    public static final BeecraftingRecipe PRISMATIC_WAX_BELT = register("prismatic_wax_belt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_BELT))
            .define('e', ModItems.PLATINUM_HONEY_BELT, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 4)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern("pep")
            .pattern("rdm")
            .build()
    );
    public static final BeecraftingRecipe PRISMATIC_WAX_GLOVES = register("prismatic_wax_gloves", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PRISMATIC_WAX_GLOVES))
            .define('e', ModItems.PLATINUM_HONEY_GLOVES, 1)
            .define('p', ModItems.PLATINUM_INGOT, 32)
            .define('d', ModItems.DRIED_CLOTH, 64)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 3)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .pattern(" pm")
            .pattern("p d")
            .pattern("rde")
            .build()
    );


    // quartz mill place thing
    public static final BeecraftingRecipe STUPID_MATTER = register("stupid_matter", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.STUPID_MATTER))
            .define('1', ModItems.MUTATED_SPIDER_EYE, 16)
            .define('2', ModItems.LARGE_BONE, 16)
            .define('3', ModItems.PUTRID_FLESH, 16)
            .define('4', ModItems.WITHER_REMAINS, 16)
            .define('5', ModItems.PLAGUED_SPIDER_EYE, 16)
            .define('6', ModItems.PLATINUM_INGOT, 16)
            .define('7', ModItems.FROZEN_FEMUR, 16)
            .define('8', ModItems.DRIED_CLOTH, 16)
            .define('9', ModItems.ZOGLIN_CAGE, 16)
            .pattern("123")
            .pattern("456")
            .pattern("789")
            .build()
    );
    public static final BeecraftingRecipe RARIUM_HYPERMIX = register("rarium_hypermix", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.RARIUM_HYPERMIX))
            .define('1', ModItems.POMEGRANATE_JAM, 1)
            .define('2', ModItems.PAPAYA_JAM, 1)
            .define('3', ModItems.DRAGONFRUIT_JAM, 1)
            .define('4', ModItems.STARFRUIT_JAM, 1)
            .define('5', ModItems.RAMBUTAN_JAM, 1)
            .define('6', ModItems.DURIAN_JAM, 1)
            .pattern("123")
            .pattern("456")
            .build()
    );

    public static final BeecraftingRecipe SALTY_KEY = register("salty_key", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SALTY_KEY))
            .define('r', ModItems.RARIUM_HYPERMIX, 1)
            .define('k', ModItems.SMALL_DIAMOND_KEY, 1)
            .define('K', ModItems.LARGE_DIAMOND_KEY, 1)
            .pattern("r")
            .pattern("k")
            .pattern("K")
            .build()
    );
    public static final BeecraftingRecipe OBSIDIAN_KEY = register("obsidian_key", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.OBSIDIAN_KEY))
            .define('j', ModItems.CAYENNE_PEPPER_JAM, 64)
            .define('p', ModItems.RED_POWDER, 32)
            .define('k', ModItems.SALTY_KEY, 1)
            .define('r', ModItems.RARIUM_HYPERMIX, 1)
            .pattern(" pr")
            .pattern("jkp")
            .pattern("jj ")
            .build()
    );
    public static final BeecraftingRecipe SALSA = register("salsa", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SALSA))
            .define('r', ModItems.RED_POWDER, 8)
            .define('b', ModItems.BANANA_JAM, 1)
            .define('e', ModItems.EVIL_MIX, 1)
            .define('w', ModItems.WITHER_REMAINS, 4)
            .pattern("bwe")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe ASWEKK_BREW = register("aswekk_brew", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ASWEKK_BREW))
            .define('r', ModItems.RED_POWDER, 2)
            .define('p', ModItems.PEPSI, 8)
            .define('c', ModItems.COCA_COLA, 8)
            .pattern("r")
            .pattern("p")
            .pattern("c")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );


    // slime hq
    public static final BeecraftingRecipe OOZED_OUT_COAGO_BALLER = register("oozed_out_coago_baller", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.OOZED_OUT_COAGO_BALLER))
            .define('u', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 64)
            .define('v', ModItems.VIAL_OF_UNSTABLE_SLIME, 32)
            .define('r', ModItems.RAMBUTAN_JAM, 10)
            .define('d', ModItems.DURIAN_JAM, 10)
            .define('c', ModItems.COAGO_BALLER, 1)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 5)
            .pattern(" u ")
            .pattern("vcr")
            .pattern(" dm")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe BIOFILM_NUCLEOTIDE = register("biofilm_nucleotide", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BIOFILM_NUCLEOTIDE))
            .define('u', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 64)
            .define('t', ModItems.TREACHEROUS_TONIC, 24)
            .define('r', ModItems.RAMBUTAN_JAM, 15)
            .define('d', ModItems.DURIAN_JAM, 15)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 10)
            .define('E', ModItems.PRISMATIC_WAX_CHARM, 1)
            .pattern("rmd")
            .pattern("uEu")
            .pattern(" t ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe SLIMEGROWTH_SLUDGEBELT = register("slimegrowth_sludgebelt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SLIMEGROWTH_SLUDGEBELT))
            .define('v', ModItems.VIAL_OF_UNSTABLE_SLIME, 64)
            .define('r', ModItems.RAMBUTAN_JAM, 22)
            .define('d', ModItems.DURIAN_JAM, 22)
            .define('c', ModItems.COAGO_BALLER, 1)
            .define('B', ModItems.CONDENSED_ONE_BILLION, 1)
            .define('E', ModItems.PRISMATIC_WAX_BELT, 1)
            .pattern(" B ")
            .pattern("rvd")
            .pattern("cEc")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );

    // redstone hq
    public static final BeecraftingRecipe REDSTONE_THINGAMAJIG = register("redstone_thingamajig", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.REDSTONE_THINGAMAJIG))
            .define('c', ModItems.COCA_COLA, 20)
            .define('p', ModItems.PEPSI, 20)
            .define('P', ModItems.STARFRUIT_JAM, 10)
            .define('A', ModItems.PAPAYA_JAM, 10)
            .define('r', ModItems.REDSTONE_DOOHICKEY, 1)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 5)
            .pattern("cmp")
            .pattern(" Pr")
            .pattern(" A ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe JIYGAS_INTELLECTUAL = register("jiygas_intellectual", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.JIYGAS_INTELLECTUAL))
            .define('s', ModItems.SALSA, 24)
            .define('y', ModItems.YELLOW_POWDER, 64)
            .define('S', ModItems.STUPID_MATTER, 4)
            .define('j', ModItems.STARFRUIT_JAM, 15)
            .define('J', ModItems.PAPAYA_JAM, 15)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 10)
            .define('E', ModItems.PRISMATIC_WAX_CHARM, 1)
            .pattern("yyy")
            .pattern("sES")
            .pattern("jmJ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe VOLTAIC_ELECTRIBELT = register("voltaic_electribelt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.VOLTAIC_ELECTRIBELT))
            .define('d', ModItems.DASTARDLY_DAIQUIRI, 64)
            .define('P', ModItems.STARFRUIT_JAM, 22)
            .define('A', ModItems.PAPAYA_JAM, 22)
            .define('M', ModItems.MARIO_TOKEN, 64)
            .define('B', ModItems.CONDENSED_ONE_BILLION, 1)
            .define('E', ModItems.PRISMATIC_WAX_BELT, 1)
            .pattern("PMA")
            .pattern(" E ")
            .pattern("B d")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );

    // bomb hq
    public static final BeecraftingRecipe EXPLOSCTYHE_EX = register("exploscythe_ex", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.EXPLOSCYTHE_EX))
            .define('e', ModItems.EXPLOSCYTHE, 1)
            .define('D', ModItems.POMEGRANATE_JAM, 10)
            .define('S', ModItems.DRAGONFRUIT_JAM, 10)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 5)
            .define('d', ModItems.DASTARDLY_DAIQUIRI, 16)
            .define('E', ModItems.SUPER_EVIL_MIX, 32)
            .pattern("DS ")
            .pattern(" em")
            .pattern(" dE")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe STEELCASEMENT_CORE = register("steelcasement_core", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.STEELCASEMENT_CORE))
            .define('t', ModItems.TREACHEROUS_TONIC, 24)
            .define('g', ModItems.GREEN_POWDER, 64)
            .define('j', ModItems.DRAGONFRUIT_JAM, 15)
            .define('J', ModItems.POMEGRANATE_JAM, 15)
            .define('m', ModItems.CONDENSED_FIFTY_MILLION, 10)
            .define('E', ModItems.PRISMATIC_WAX_CHARM, 1)
            .pattern("gtg")
            .pattern("jEJ")
            .pattern("gmg")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe INCENDIARY_BOMBSHELL_BELT = register("incendiary_bombshell_belt", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.INCENDIARY_BOMBSHELL_BELT))
            .define('c', ModItems.COCA_COLA, 64)
            .define('p', ModItems.PEPSI, 64)
            .define('D', ModItems.DRAGONFRUIT_JAM, 22)
            .define('S', ModItems.POMEGRANATE_JAM, 22)
            .define('B', ModItems.CONDENSED_ONE_BILLION, 1)
            .define('b', ModItems.BLUE_POWDER, 48)
            .define('E', ModItems.PRISMATIC_WAX_BELT, 1)
            .pattern("c p")
            .pattern("DBS")
            .pattern("bEb")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );


    //moleshop
    public static final BeecraftingRecipe GRASSLANDS_MOLE_TALISMAN = register("grasslands_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.GRASSLANDS_MOLE_TALISMAN))
            .define('t', ModItems.SCOOPER, 1)
            .define('r', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.GRASSLANDS), MoleType.GRASSLANDS.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe BAMBOO_MOLE_TALISMAN = register("bamboo_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.BAMBOO_MOLE_TALISMAN))
            .define('t', ModItems.GRASSLANDS_MOLE_TALISMAN, 1)
            .define('r', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.BAMBOO), MoleType.BAMBOO.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe MUSHROOM_MOLE_TALISMAN = register("mushroom_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MUSHROOM_MOLE_TALISMAN))
            .define('t', ModItems.BAMBOO_MOLE_TALISMAN, 1)
            .define('r', ModItems.MOLE_RESIDUE, 2, moleTypePredicate(MoleType.MUSHROOM), MoleType.MUSHROOM.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe VOLCANIC_MOLE_TALISMAN = register("volcanic_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.VOLCANIC_MOLE_TALISMAN))
            .define('t', ModItems.MUSHROOM_MOLE_TALISMAN, 1)
            .define('r', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.VOLCANIC), MoleType.VOLCANIC.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe HYPHAE_MOLE_TALISMAN = register("hyphae_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HYPHAE_MOLE_TALISMAN))
            .define('t', ModItems.VOLCANIC_MOLE_TALISMAN, 1)
            .define('r', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.HYPHAE), MoleType.HYPHAE.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe ICY_MOLE_TALISMAN = register("icy_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.ICY_MOLE_TALISMAN))
            .define('t', ModItems.HYPHAE_MOLE_TALISMAN, 1)
            .define('r', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.ICY), MoleType.ICY.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe SPIKY_MOLE_TALISMAN = register("spiky_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.SPIKY_MOLE_TALISMAN))
            .define('t', ModItems.ICY_MOLE_TALISMAN, 1)
            .define('r', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.SPIKY), MoleType.SPIKY.createResidueItem())
            .pattern(" r ")
            .pattern("rtr")
            .pattern(" r ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );
    public static final BeecraftingRecipe EQUINOX_MOLE_TALISMAN = register("equinox_mole_talisman", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.EQUINOX_MOLE_TALISMAN))
            .define('t', ModItems.SPIKY_MOLE_TALISMAN, 1)
            .define('d', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.YIN), MoleType.YIN.createResidueItem())
            .define('l', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.YANG), MoleType.YANG.createResidueItem())
            .pattern(" l ")
            .pattern("ltd")
            .pattern(" d ")
            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ROOTED_DIRT_BREAK), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
            .build()
    );


    // mega shop idk
    public static final BeecraftingRecipe MUTATED_JELLY = register("mutated_jelly", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MUTATED_JELLY))
            .define('h', ModItems.CONDENSED_ONE_MILLION, 32)
            .define('r', ModItems.RARIUM_HYPERMIX, 1)
            .define('m', ModItems.MAJESTIC_JELLY, 16)
            .pattern("mrm")
            .pattern("mhm")
            .build()
    );
    public static final BeecraftingRecipe TOTAL_PURPOSE_COMPRESSOR = register("total_purpose_compressor", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.TOTAL_PURPOSE_COMPRESSOR))
            .define('a', ModItems.ALL_PURPOSE_COMPRESSOR, 1)
            .define('F', ModItems.CONDENSED_FIFTY_MILLION, 1)
            .define('r', ModItems.RARIUM_HYPERMIX, 1)
            .define('s', ModItems.MAGIC_SPROUT, 64)
            .pattern("rar")
            .pattern("sFs")
            .build()
    );
    public static final BeecraftingRecipe HYPER_PARABOLIC_SINGULARITY_SCOOPER_1 = register("hyper_parabolic_singularity_scooper_1", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER))
            .define('S', ModItems.TRAJECTORIAL_NEWTONS_SCOOPER, 1)
            .define('F', ModItems.CONDENSED_FIFTY_MILLION, 4)
            .define('p', ModItems.POMEGRANATE_JAM, 5)
            .define('P', ModItems.PAPAYA_JAM, 5)
            .define('d', ModItems.DRAGONFRUIT_JAM, 5)
            .define('s', ModItems.STARFRUIT_JAM, 5)
            .define('r', ModItems.RAMBUTAN_JAM, 5)
            .define('D', ModItems.DURIAN_JAM, 5)
            .define('R', ModItems.REDUX_CHAMBER, 1)
            .pattern("pFP")
            .pattern("dSs")
            .pattern("rRD")
            .build()
    );
    public static final BeecraftingRecipe HYPER_PARABOLIC_SINGULARITY_SCOOPER_2 = register("hyper_parabolic_singularity_scooper_2", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER))
            .define('S', ModItems.TRAJECTORIAL_NEWTONS_SCOOPER, 1)
            .define('F', ModItems.CONDENSED_FIFTY_MILLION, 4)
            .define('p', ModItems.POMEGRANATE_JAM, 5)
            .define('P', ModItems.PAPAYA_JAM, 5)
            .define('d', ModItems.DRAGONFRUIT_JAM, 5)
            .define('s', ModItems.STARFRUIT_JAM, 5)
            .define('r', ModItems.RAMBUTAN_JAM, 5)
            .define('D', ModItems.DURIAN_JAM, 5)
            .define('R', ModItems.PULSAR_ANTENNA, 1)
            .pattern("pFP")
            .pattern("dSs")
            .pattern("rRD")
            .build()
    );
    public static final BeecraftingRecipe HYPER_PARABOLIC_SINGULARITY_SCOOPER_3 = register("hyper_parabolic_singularity_scooper_3", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER))
            .define('S', ModItems.TRAJECTORIAL_NEWTONS_SCOOPER, 1)
            .define('F', ModItems.CONDENSED_FIFTY_MILLION, 4)
            .define('p', ModItems.POMEGRANATE_JAM, 5)
            .define('P', ModItems.PAPAYA_JAM, 5)
            .define('d', ModItems.DRAGONFRUIT_JAM, 5)
            .define('s', ModItems.STARFRUIT_JAM, 5)
            .define('r', ModItems.RAMBUTAN_JAM, 5)
            .define('D', ModItems.DURIAN_JAM, 5)
            .define('R', ModItems.TRANSMOGRIFIED_GRAPH, 1)
            .pattern("pFP")
            .pattern("dSs")
            .pattern("rRD")
            .build()
    );
    public static final BeecraftingRecipe CELESTIAL_NECTARITE_HELMET = register("celestial_nectarite_helmet", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.CELESTIAL_NECTARITE_HELMET))
            .define('B', ModItems.CONDENSED_ONE_BILLION, 2)
            .define('r', ModItems.RARIUM_HYPERMIX, 8)
            .define('R', ModItems.MOLE_RESIDUE, 48, moleTypePredicate(MoleType.GRASSLANDS), MoleType.GRASSLANDS.createResidueItem())
            .define('p', ModItems.WHITE_POWDER, 64)
            .define('E', ModItems.PRISMATIC_WAX_HELMET, 1)
            .define('X', ModItems.RIFT_CORE, 1)
            .pattern("p p")
            .pattern("RXR")
            .pattern("BEr")
            .build()
    );
    public static final BeecraftingRecipe CELESTIAL_NECTARITE_CHESTPLATE = register("celestial_nectarite_chestplate", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.CELESTIAL_NECTARITE_CHESTPLATE))
            .define('B', ModItems.CONDENSED_ONE_BILLION, 10)
            .define('r', ModItems.RARIUM_HYPERMIX, 20)
            .define('R', ModItems.MOLE_RESIDUE, 32, moleTypePredicate(MoleType.BAMBOO), MoleType.BAMBOO.createResidueItem())
            .define('p', ModItems.GREEN_POWDER, 64)
            .define('E', ModItems.PRISMATIC_WAX_CHESTPLATE, 1)
            .define('X', ModItems.RIFT_CORE, 1)
            .pattern("RER")
            .pattern("pBp")
            .pattern("rpX")
            .build()
    );
    public static final BeecraftingRecipe CELESTIAL_NECTARITE_LEGGINGS = register("celestial_nectarite_leggings", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.CELESTIAL_NECTARITE_LEGGINGS))
            .define('B', ModItems.CONDENSED_ONE_BILLION, 6)
            .define('r', ModItems.RARIUM_HYPERMIX, 16)
            .define('R', ModItems.MOLE_RESIDUE, 24, moleTypePredicate(MoleType.VOLCANIC), MoleType.VOLCANIC.createResidueItem())
            .define('p', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 64)
            .define('E', ModItems.PRISMATIC_WAX_LEGGINGS, 1)
            .define('X', ModItems.RIFT_CORE, 1)
            .pattern("BEr")
            .pattern("RXR")
            .pattern("p p")
            .build()
    );
    public static final BeecraftingRecipe CELESTIAL_NECTARITE_BOOTS = register("celestial_nectarite_boots", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.CELESTIAL_NECTARITE_BOOTS))
            .define('B', ModItems.CONDENSED_ONE_BILLION, 4)
            .define('r', ModItems.RARIUM_HYPERMIX, 12)
            .define('R', ModItems.MOLE_RESIDUE, 16, moleTypePredicate(MoleType.MUSHROOM), MoleType.MUSHROOM.createResidueItem())
            .define('p', ModItems.PURPLE_POWDER, 64)
            .define('E', ModItems.PRISMATIC_WAX_BOOTS, 1)
            .define('X', ModItems.RIFT_CORE, 1)
            .pattern("B r")
            .pattern("RXR")
            .pattern("pEp")
            .build()
    );

    public static final BeecraftingRecipe MULTI_HIVE_WARP_WAND = register("multi_hive_warp_wand", BeecraftingRecipe.builder(
                    () -> {
                        ItemStack f4 = new ItemStack(ModItems.WARP_WAND);
                        f4.set(ModComponents.TELEPORT_POS, new BlockPos(-147, -41, -23));
                        f4.set(DataComponents.ITEM_NAME, Component.literal("Multi-Hive Field Warp Wand"));
                        return f4;
                    })
            .define('m', ModItems.CONDENSED_ONE_MILLION, 1)
            .define('t', ModItems.TANGERINE_JAM, 64)
            .pattern(" t ")
            .pattern("tmt")
            .pattern(" t ")
            .build()
    );
    public static final BeecraftingRecipe TOP_TOP_SHOP_WARP_WAND = register("top_top_shop_warp_wand", BeecraftingRecipe.builder(
                    () -> {
                        ItemStack f4 = new ItemStack(ModItems.WARP_WAND);
                        f4.set(ModComponents.TELEPORT_POS, new BlockPos(-124, -9, -9));
                        f4.set(DataComponents.ITEM_NAME, Component.literal("Top-Top Shop Warp Wand"));
                        return f4;
                    })
            .define('m', ModItems.CONDENSED_ONE_MILLION, 1)
            .define('g', ModItems.GUAVA_JAM, 64)
            .pattern(" g ")
            .pattern("gmg")
            .pattern(" g ")
            .build()
    );

    // secret lab
    public static final BeecraftingRecipe MINIATURE_TUBING = register("miniature_tubing", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.MINIATURE_TUBING))
            .define('1', ModItems.WHITE_POWDER, 1)
            .define('2', ModItems.YELLOW_POWDER, 1)
            .define('3', ModItems.GREEN_POWDER, 1)
            .define('4', ModItems.PINK_POWDER, 1)
            .define('5', ModItems.PURPLE_POWDER, 1)
            .define('6', ModItems.BLUE_POWDER, 1)
            .define('7', ModItems.RED_POWDER, 1)
            .define('8', ModItems.ORANGE_POWDER, 1)
            .pattern("123")
            .pattern("4 5")
            .pattern("678")
            .build()
    );
    public static final BeecraftingRecipe FLUX_JOINT = register("flux_joint", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.FLUX_JOINT))
            .define('l', ModItems.LARGE_BONE, 3)
            .define('p', ModItems.PUTRID_FLESH, 3)
            .define('m', ModItems.MUTATED_SPIDER_EYE, 3)
            .define('i', Items.IRON_INGOT, 1)
            .define('s', ModItems.SPROUT_MATTER, 1)
            .define('U', ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, 2)
            .pattern("li ")
            .pattern("iUm")
            .pattern(" ps")
            .build()
    );

    public static final BeecraftingRecipe TRANSMOGRIFIED_GRAPH = register("transmogrified_graph", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.TRANSMOGRIFIED_GRAPH))
            .define('m', ModItems.MINIATURE_TUBING, 8)
            .define('f', ModItems.FLUX_JOINT, 24)
            .define('S', ModItems.STUPID_MATTER, 6)
            .define('r', Items.RED_DYE, 64)
            .define('g', Items.GREEN_DYE, 4)
            .define('b', Items.BLUE_DYE, 64)
            .pattern("mrg")
            .pattern("mSb")
            .pattern("fmm")
            .build()
    );
    public static final BeecraftingRecipe PULSAR_ANTENNA = register("pulsar_antenna", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.PULSAR_ANTENNA))
            .define('m', ModItems.MINIATURE_TUBING, 12)
            .define('f', ModItems.FLUX_JOINT, 24)
            .define('r', ModItems.RARIUM_HYPERMIX, 2)
            .define('c', ModItems.SALSA, 16)
            .define('p', ModItems.RAINBOW_SMOOTHIE, 16)
            .define('P', ModItems.PASSIONFRUIT_JAM, 15)
            .pattern("pPc")
            .pattern(" r ")
            .pattern("fmf")
            .build()
    );
    public static final BeecraftingRecipe REDUX_CHAMBER = register("redux_chamber", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.REDUX_CHAMBER))
            .define('m', ModItems.MINIATURE_TUBING, 16)
            .define('f', ModItems.FLUX_JOINT, 32)
            .define('y', ModItems.MOLE_RESIDUE, 6, moleTypePredicate(MoleType.YANG), MoleType.YANG.createResidueItem())
            .define('Y', ModItems.MOLE_RESIDUE, 6, moleTypePredicate(MoleType.YIN), MoleType.YIN.createResidueItem())
            .define('I', ModItems.MOLE_RESIDUE, 16, moleTypePredicate(MoleType.ICY), MoleType.ICY.createResidueItem())
            .define('h', ModItems.MOLE_RESIDUE, 8, moleTypePredicate(MoleType.HYPHAE), MoleType.HYPHAE.createResidueItem())
            .define('c', ModItems.MOLE_RESIDUE, 4, moleTypePredicate(MoleType.SPIKY), MoleType.SPIKY.createResidueItem())
            .pattern("hIh")
            .pattern("cfc")
            .pattern("ymY")
            .build()
    );
    public static final BeecraftingRecipe RIFT_CORE = register("rift_core", BeecraftingRecipe.builder(
                    () -> new ItemStack(ModItems.RIFT_CORE))
            .define('m', ModItems.MINIATURE_TUBING, 8)
            .define('f', ModItems.FLUX_JOINT, 8)
            .define('1', ModItems.REDUX_CHAMBER, 1)
            .define('2', ModItems.PULSAR_ANTENNA, 1)
            .define('3', ModItems.TRANSMOGRIFIED_GRAPH, 1)
            .pattern("fmf")
            .pattern("123")
            .pattern("fmf")
            .build()
    );


    // biased jelliese

    static {
        registerBiasedJelly(ModItems.ROYAL_JELLY, 1);
        registerBiasedJelly(ModItems.MAJESTIC_JELLY, 1);
        registerBiasedJelly(ModItems.SACRILEGIOUS_JELLY, 2);
        registerBiasedJelly(ModItems.BLASPHEMOUS_JELLY, 2);
        registerBiasedJelly(ModItems.EVOLVED_JELLY, 3);
        registerBiasedJelly(ModItems.MUTATED_JELLY, 4);
    }

    public static void registerBiasedJelly(Item jelly, int perSlotCount) {
        for (JellyBias bias : JellyBias.values()) {
            switch (bias) {
                case NONE -> {
                }
                case BOMB -> {
                    registerBiasedJellyRing(jelly, ModItems.POMEGRANATE, perSlotCount, bias);
                    registerBiasedJellyRing(jelly, ModItems.DRAGONFRUIT, perSlotCount, bias);
                }
                case REDSTONE -> {
                    registerBiasedJellyRing(jelly, ModItems.STARFRUIT, perSlotCount, bias);
                    registerBiasedJellyRing(jelly, ModItems.PAPAYA, perSlotCount, bias);
                }
                case SLIME -> {
                    registerBiasedJellyRing(jelly, ModItems.RAMBUTAN, perSlotCount, bias);
                    registerBiasedJellyRing(jelly, ModItems.DURIAN, perSlotCount, bias);
                }
                case BOOST -> {
                    BeecraftingRecipe recipe = register(BuiltInRegistries.ITEM.getKey(jelly).getPath() + "_" + bias.getSerializedName(), BeecraftingRecipe.builder(
                                    () -> {
                                        ItemStack itemStack = new ItemStack(jelly);
                                        itemStack.set(ModComponents.JELLY_BIAS, bias);
                                        return itemStack;
                                    })
                            .define('j', jelly, 1)
                            .define('p', ModItems.POMEGRANATE, perSlotCount)
                            .define('a', ModItems.PAPAYA, perSlotCount)
                            .define('d', ModItems.DRAGONFRUIT, perSlotCount)
                            .define('s', ModItems.STARFRUIT, perSlotCount)
                            .define('r', ModItems.RAMBUTAN, perSlotCount)
                            .define('n', ModItems.DURIAN, perSlotCount)
                            .pattern("p a")
                            .pattern("djs")
                            .pattern("r n")
                            .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ENCHANTMENT_TABLE_USE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1.0F, 1.0F, context.seed()))
                            .build()
                    );
                    JELLY_INFUSIONS.add(REGISTRY.wrapAsHolder(recipe));
                }
            }
        }
    }

    public static void registerBiasedJellyRing(Item jelly, Item ring, int perSlotCount, JellyBias bias) {
        BeecraftingRecipe recipe = register(BuiltInRegistries.ITEM.getKey(jelly).getPath() + "_" + BuiltInRegistries.ITEM.getKey(ring).getPath(), BeecraftingRecipe.builder(
                        () -> {
                            ItemStack itemStack = new ItemStack(jelly);
                            itemStack.set(ModComponents.JELLY_BIAS, bias);
                            return itemStack;
                        })
                .define('j', jelly, 1)
                .define('r', ring, perSlotCount)
                .pattern("r r")
                .pattern("rjr")
                .pattern("r r")
                .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ENCHANTMENT_TABLE_USE), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1.0F, 1.0F, context.seed()))
                .build()
        );
        JELLY_INFUSIONS.add(REGISTRY.wrapAsHolder(recipe));
    }

    private static Predicate<ItemStack> moleTypePredicate(MoleType moleType) {
        return itemStack -> itemStack.get(ModComponents.MOLE_TYPE) == moleType;
    }

    private static BeecraftingRecipe register(String name, BeecraftingRecipe recipe) {
        return Registry.register(REGISTRY, Beecraft.id(name), recipe);
    }

    public static void init() {
    }

    public static BeecraftingRecipe registerJam(Item froot, Item jam, SoundEvent sound) {
        BeecraftingRecipe recipe = register(BuiltInRegistries.ITEM.getKey(jam).getPath(), BeecraftingRecipe.builder(
                        () -> new ItemStack(jam))
                .define('f', froot, 64)
                .pattern("f")
                .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
                .build()
        );
        JAMS.add(REGISTRY.wrapAsHolder(recipe));
        return recipe;
    }

    public static BeecraftingRecipe registerPowder(Item jam, Item powder, SoundEvent sound) {
        BeecraftingRecipe recipe = register(BuiltInRegistries.ITEM.getKey(jam).getPath() + "_" + BuiltInRegistries.ITEM.getKey(powder).getPath(), BeecraftingRecipe.builder(
                        () -> new ItemStack(powder))
                .define('f', jam, 5)
                .pattern("f")
                .craftSound(context -> new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound), SoundSource.PLAYERS, context.x(), context.y(), context.z(), 1F, 1, context.seed()))
                .build()
        );
        POWDERS.add(REGISTRY.wrapAsHolder(recipe));
        return recipe;
    }
}
