package net.beecraft.item;

import net.beecraft.Beecraft;
import net.beecraft.block.*;
import net.beecraft.block.custom.*;
import net.beecraft.item.component.ModComponents;
import net.beecraft.util.MoleType;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> BEECRAFT_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Beecraft.id("beecraft"));
    public static final ResourceKey<CreativeModeTab> BEECRAFT_RUNES_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Beecraft.id("beecraft_runes"));
    public static final ResourceKey<CreativeModeTab> BEECRAFT_MOLES_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Beecraft.id("beecraft_moles"));

    public static final CreativeModeTab BEECRAFT_MOLES = register(BEECRAFT_MOLES_KEY,
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.MOLE))
                    .displayItems((parameters, output) -> {
                        for (MoleType moleType : MoleType.values())
                            output.accept(moleType.createMoleItem());
                        for (MoleType moleType : MoleType.values())
                            output.accept(moleType.createResidueItem());
                        for (MoleType moleType : MoleType.values())
                            output.accept(MolehillBlock.itemStack(new ItemStack(ModItems.MOLEHILL), moleType));
                    })
                    .title(Component.translatable("itemGroup.beecraft.beecraft_moles"))
                    .build()
    );

    public static final CreativeModeTab BEECRAFT_RUNES = register(BEECRAFT_RUNES_KEY,
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.RUNE))
                    .displayItems((parameters, output) -> {
                        for (RuneType type : RuneType.values())
                            for (int tier = 1; tier <= 5; tier++) {
                                ItemStack itemStack = new ItemStack(ModItems.RUNE);
                                itemStack.set(ModComponents.RUNE_ENTRY, new RuneEntry(type, tier));
                                output.accept(itemStack);
                            }
                    })
                    .title(Component.translatable("itemGroup.beecraft.beecraft_runes"))
                    .build()
    );

    public static final CreativeModeTab BEECRAFT = register(BEECRAFT_KEY,
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.POLLEN_BLOCK_SINGLE))
                    .displayItems((parameters, output) -> {
                        for (PollenType type : PollenBlock.TYPE.getPossibleValues())
//                            for (int i = PollenBlock.COUNT.min; i <= PollenBlock.COUNT.max; i++)
                        {
                            output.accept(PollenBlock.itemStack(new ItemStack(ModItems.POLLEN_BLOCK_SINGLE), type));
                            output.accept(PollenBlock.itemStack(new ItemStack(ModItems.POLLEN_BLOCK_DOUBLE), type));
                            output.accept(PollenBlock.itemStack(new ItemStack(ModItems.POLLEN_BLOCK_TRIPLE), type));
                            output.accept(PollenBlock.itemStack(new ItemStack(ModItems.POLLEN_BLOCK_QUADRUPLE), type));
                            output.accept(PollenBlock.itemStack(new ItemStack(ModItems.POLLEN_BLOCK_QUINTUPLE), type));
                        }
                        for (SlimeType type : SlimeLayerBlock.TYPE.getPossibleValues())
                            for (boolean sculk : SlimeLayerBlock.SCULK.getPossibleValues())
                                output.accept(SlimeLayerBlock.itemStack(new ItemStack(ModItems.SLIME_LAYER), type, !sculk));
                        for (RedstoneType type : RedstoneLayerBlock.TYPE.getPossibleValues())
                            for (boolean crystallized : RedstoneLayerBlock.CRYSTALLIZED.getPossibleValues())
                                output.accept(RedstoneLayerBlock.itemStack(new ItemStack(ModItems.REDSTONE_LAYER), type, !crystallized));
                        for (TokenType type : TokenBlock.TYPE.getPossibleValues())
                            output.accept(TokenBlock.itemStack(new ItemStack(ModItems.TOKEN), type));

                        output.accept(ModItems.DENSE_SLIME);

                        output.accept(ModItems.SEEDLING);
                        output.accept(ModItems.BEE_FORCE_FIELD);
                        output.accept(ModItems.TOOL_FORCE_FIELD);
                        output.accept(ModItems.HONEY_CONVERTER);
                        output.accept(ModItems.BEECRAFTING_TABLE);
                        output.accept(ModItems.BEECRAFTING_RECIPE_BOOK);
                        output.accept(ModItems.RUNE_TABLE);
                        for (AtmPart part : HoneyATMBlock.PART.getPossibleValues())
                            output.accept(HoneyATMBlock.itemStack(new ItemStack(ModItems.HONEY_ATM), part));
                        for (BlenderPart part : BlenderBlock.PART.getPossibleValues())
                            output.accept(BlenderBlock.itemStack(new ItemStack(ModItems.BLENDER), part));
                        output.accept(ModItems.WEATHER_FORECAST);

                        output.accept(ModItems.SCOOPER);
                        output.accept(ModItems.RAKE);
                        output.accept(ModItems.MAGNET);
                        output.accept(ModItems.BROOM);
                        output.accept(ModItems.SWORD_COLLECTOR);
                        output.accept(ModItems.SHEARS_COLLECTOR);
                        output.accept(ModItems.SCYTHE);
                        output.accept(ModItems.LARGE_MALLET);
                        output.accept(ModItems.HONEY_SCEPTRE);
                        output.accept(ModItems.GOLDEN_SAW);
                        output.accept(ModItems.FRYING_PAN);
                        output.accept(ModItems.PLATINUM_SCEPTRE);
                        output.accept(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER);
                        output.accept(ModItems.REDSTONE_DOOHICKEY);
                        output.accept(ModItems.EXPLOSCYTHE);
                        output.accept(ModItems.COAGO_BALLER);

                        output.accept(ModItems.POLLEN);
                        output.accept(ModItems.COMPRESSED_POLLEN);
                        output.accept(ModItems.SUPER_COMPRESSED_POLLEN);
                        output.accept(ModItems.SUPER_DUPER_COMPRESSED_POLLEN);
                        output.accept(ModItems.GOD_POLLEN);
                        output.accept(ModItems.PLATINUM_GOD_POLLEN);
//                        output.accept(ModItems.HONEY);
//                        output.accept(ModItems.HONEY_JAR);
//                        output.accept(ModItems.HONEY_CANISTER);
                        output.accept(ModItems.SLIME_DROPS);
                        output.accept(ModItems.ROYAL_JELLY);
                        output.accept(ModItems.MAJESTIC_JELLY);
                        output.accept(ModItems.SACRILEGIOUS_JELLY);
                        output.accept(ModItems.BLASPHEMOUS_JELLY);
                        output.accept(ModItems.EVENTS_JELLY);
                        output.accept(ModItems.EVOLVED_JELLY);
                        output.accept(ModItems.MUTATED_JELLY);

                        output.accept(ModItems.MARIO_TOKEN);

                        output.accept(ModItems.MUTATED_SPIDER_EYE);
                        output.accept(ModItems.LARGE_BONE);
                        output.accept(ModItems.PUTRID_FLESH);
                        output.accept(ModItems.WITHER_REMAINS);
                        output.accept(ModItems.PLAGUED_SPIDER_EYE);
                        output.accept(ModItems.PLATINUM_INGOT);
                        output.accept(ModItems.FROZEN_FEMUR);
                        output.accept(ModItems.DRIED_CLOTH);
                        output.accept(ModItems.ZOGLIN_CAGE);

                        output.accept(ModItems.SPROUT_MATTER);
                        output.accept(ModItems.STUPID_MATTER);

                        output.accept(ModItems.HONEY_PACK);
                        output.accept(ModItems.HONEY_WORMHOLE);
                        output.accept(ModItems.PLATINUM_WORMHOLE);
                        output.accept(ModItems.POLLEN_COMPRESSOR);
                        output.accept(ModItems.SUPER_POLLEN_COMPRESSOR);
                        output.accept(ModItems.MULTI_PURPOSE_COMPRESSOR);
                        output.accept(ModItems.ALL_PURPOSE_COMPRESSOR);
                        output.accept(ModItems.TOTAL_PURPOSE_COMPRESSOR);
                        output.accept(ModItems.FRUIT_JAMMER);
                        output.accept(ModItems.HONEY_CONDENSER);

                        output.accept(ModItems.STRENGTH_TALISMAN);

                        output.accept(ModItems.WELL_FED_TALISMAN_MK1);
                        output.accept(ModItems.WELL_FED_TALISMAN_MK2);
                        output.accept(ModItems.WELL_FED_TALISMAN_MK3);
                        output.accept(ModItems.WELL_FED_TALISMAN_MK4);
                        output.accept(ModItems.WELL_FED_TALISMAN_MK5);

                        output.accept(ModItems.IRISH_FAMINE_TALISMAN);

                        output.accept(ModItems.WEST_TALISMAN_MK1);
                        output.accept(ModItems.WEST_TALISMAN_MK2);
                        output.accept(ModItems.WEST_TALISMAN_MK3);

                        output.accept(ModItems.ASWEKKISTANIAN_TALISMAN_MK1);
                        output.accept(ModItems.ASWEKKISTANIAN_TALISMAN_MK2);
                        output.accept(ModItems.ASWEKKISTANIAN_TALISMAN_MK3);

                        output.accept(ModItems.ULTIMATE_TALISMAN_MKINF);
                        output.accept(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED);
                        output.accept(ModItems.CRYPTOS_TALISMAN);
                        output.accept(ModItems.CRYPTOS_TALISMAN_MKINF);

                        output.accept(ModItems.COLLECTION_TALISMAN_MK1);
                        output.accept(ModItems.COLLECTION_TALISMAN_MK2);
                        output.accept(ModItems.COLLECTION_TALISMAN_MK3);

                        output.accept(ModItems.MAD_SCIENTIST_TALISMAN_MK1);
                        output.accept(ModItems.MAD_SCIENTIST_TALISMAN_MK2);
                        output.accept(ModItems.MAD_SCIENTIST_TALISMAN_MK3);

                        output.accept(ModItems.GRASSLANDS_MOLE_TALISMAN);
                        output.accept(ModItems.BAMBOO_MOLE_TALISMAN);
                        output.accept(ModItems.MUSHROOM_MOLE_TALISMAN);
                        output.accept(ModItems.VOLCANIC_MOLE_TALISMAN);
                        output.accept(ModItems.HYPHAE_MOLE_TALISMAN);
                        output.accept(ModItems.ICY_MOLE_TALISMAN);
                        output.accept(ModItems.SPIKY_MOLE_TALISMAN);
                        output.accept(ModItems.EQUINOX_MOLE_TALISMAN);

                        output.accept(ModItems.CONDENSED_FIFTY);
                        output.accept(ModItems.CONDENSED_ONE_THOUSAND);
                        output.accept(ModItems.CONDENSED_FIFTY_THOUSAND);
                        output.accept(ModItems.CONDENSED_ONE_MILLION);
                        output.accept(ModItems.CONDENSED_FIFTY_MILLION);
                        output.accept(ModItems.CONDENSED_ONE_BILLION);

                        output.accept(ModItems.WARP_WAND);
                        output.accept(ModItems.SMALL_DIAMOND_KEY);
                        output.accept(ModItems.LARGE_DIAMOND_KEY);
                        output.accept(ModItems.SALTY_KEY);
                        output.accept(ModItems.OBSIDIAN_KEY);

                        output.accept(ModItems.BEE_SLOT_1);
                        output.accept(ModItems.BEE_SLOT_2);
                        output.accept(ModItems.BEE_SLOT_3);
                        output.accept(ModItems.BEE_SLOT_4);
                        output.accept(ModItems.BEE_SLOT_5);
                        output.accept(ModItems.BEE_SLOT_6);
                        output.accept(ModItems.BEE_SLOT_7);
                        output.accept(ModItems.BEE_SLOT_8);
                        output.accept(ModItems.BEE_SLOT_9);
                        output.accept(ModItems.BEE_SLOT_10);
                        output.accept(ModItems.BEE_SLOT_11);
                        output.accept(ModItems.BEE_SLOT_12);

                        output.accept(ModItems.BEE_SLOT_13);

                        output.accept(ModItems.OAK_APPLE);
                        output.accept(ModItems.APRICOT);
                        output.accept(ModItems.ELDERBERRIES);
                        output.accept(ModItems.GRAPES);
                        output.accept(ModItems.OLIVE);
                        output.accept(ModItems.BANANA);
                        output.accept(ModItems.FIG);
                        output.accept(ModItems.CHERRIES);
                        output.accept(ModItems.AVOCADO);
                        output.accept(ModItems.RAISINS);
                        output.accept(ModItems.SQUASH);
                        output.accept(ModItems.GUAVA);
                        output.accept(ModItems.MULTI_HYPHAE);
                        output.accept(ModItems.PEAR);
                        output.accept(ModItems.PLUM);
                        output.accept(ModItems.BEANS);
                        output.accept(ModItems.PICKLE);
                        output.accept(ModItems.AUBERGINE);
                        output.accept(ModItems.CAYENNE_PEPPER);
                        output.accept(ModItems.HABANERO_PEPPER);
                        output.accept(ModItems.TANGERINE);
                        output.accept(ModItems.SLIME_WAD);

                        output.accept(ModItems.POMEGRANATE);
                        output.accept(ModItems.PAPAYA);
                        output.accept(ModItems.DRAGONFRUIT);
                        output.accept(ModItems.STARFRUIT);
                        output.accept(ModItems.RAMBUTAN);
                        output.accept(ModItems.DURIAN);
                        output.accept(ModItems.PASSIONFRUIT);

                        output.accept(ModItems.OAK_APPLE_JAM);
                        output.accept(ModItems.APRICOT_JAM);
                        output.accept(ModItems.ELDERBERRY_JAM);
                        output.accept(ModItems.GRAPE_JAM);
                        output.accept(ModItems.OLIVE_JAM);
                        output.accept(ModItems.BANANA_JAM);
                        output.accept(ModItems.FIG_JAM);
                        output.accept(ModItems.CHERRIES_JAM);
                        output.accept(ModItems.AVOCADO_JAM);
                        output.accept(ModItems.RAISIN_JAM);
                        output.accept(ModItems.SQUASH_JAM);
                        output.accept(ModItems.GUAVA_JAM);
                        output.accept(ModItems.MULTI_HYPHAE_JAM);
                        output.accept(ModItems.PEAR_JAM);
                        output.accept(ModItems.PLUM_JAM);
                        output.accept(ModItems.BEANS_JAM);
                        output.accept(ModItems.PICKLE_JAM);
                        output.accept(ModItems.AUBERGINE_JAM);
                        output.accept(ModItems.CAYENNE_PEPPER_JAM);
                        output.accept(ModItems.HABANERO_PEPPER_JAM);
                        output.accept(ModItems.TANGERINE_JAM);
                        output.accept(ModItems.UNUSUALLY_LARGE_SLIME_CHUNK);

                        output.accept(ModItems.POMEGRANATE_JAM);
                        output.accept(ModItems.PAPAYA_JAM);
                        output.accept(ModItems.DRAGONFRUIT_JAM);
                        output.accept(ModItems.STARFRUIT_JAM);
                        output.accept(ModItems.RAMBUTAN_JAM);
                        output.accept(ModItems.DURIAN_JAM);
                        output.accept(ModItems.PASSIONFRUIT_JAM);

                        output.accept(ModItems.RARIUM_HYPERMIX);

                        output.accept(ModItems.WHITE_POWDER);
                        output.accept(ModItems.YELLOW_POWDER);
                        output.accept(ModItems.GREEN_POWDER);
                        output.accept(ModItems.PINK_POWDER);
                        output.accept(ModItems.PURPLE_POWDER);
                        output.accept(ModItems.BLUE_POWDER);
                        output.accept(ModItems.RED_POWDER);
                        output.accept(ModItems.ORANGE_POWDER);
                        output.accept(ModItems.RAINBOW_SMOOTHIE);
                        output.accept(ModItems.EVIL_MIX);
                        output.accept(ModItems.SUPER_EVIL_MIX);
                        output.accept(ModItems.DASTARDLY_DAIQUIRI);
                        output.accept(ModItems.TREACHEROUS_TONIC);
                        output.accept(ModItems.COCA_COLA);
                        output.accept(ModItems.PEPSI);
                        output.accept(ModItems.ASWEKK_BREW);
                        output.accept(ModItems.VIAL_OF_UNSTABLE_SLIME);
                        output.accept(ModItems.ZENITH_MIX);
                        output.accept(ModItems.JOLO_MIX);
                        output.accept(ModItems.TRUE_MIX);
                        output.accept(ModItems.TRUE_MIX_NEO);
                        output.accept(ModItems.WIGABOO_MIX);
                        output.accept(ModItems.SALSA);

                        output.accept(ModItems.MAGIC_SPROUT);

                        output.accept(ModItems.MINIATURE_TUBING);
                        output.accept(ModItems.FLUX_JOINT);
                        output.accept(ModItems.PULSAR_ANTENNA);
                        output.accept(ModItems.TRANSMOGRIFIED_GRAPH);
                        output.accept(ModItems.REDUX_CHAMBER);
                        output.accept(ModItems.RIFT_CORE);

                        output.accept(ModItems.WEATHER_INFO);

                        output.accept(ModItems.POLLEN_HELMET);
                        output.accept(ModItems.POLLEN_CHESTPLATE);
                        output.accept(ModItems.POLLEN_LEGGINGS);
                        output.accept(ModItems.POLLEN_BOOTS);
                        output.accept(ModItems.POLLEN_CHARM);
                        output.accept(ModItems.POLLEN_BELT);
                        output.accept(ModItems.POLLEN_GLOVES);

                        output.accept(ModItems.GOLDEN_HONEY_HELMET);
                        output.accept(ModItems.GOLDEN_HONEY_CHESTPLATE);
                        output.accept(ModItems.GOLDEN_HONEY_LEGGINGS);
                        output.accept(ModItems.GOLDEN_HONEY_BOOTS);
                        output.accept(ModItems.GOLDEN_HONEY_CHARM);
                        output.accept(ModItems.GOLDEN_HONEY_BELT);
                        output.accept(ModItems.GOLDEN_HONEY_GLOVES);

                        output.accept(ModItems.PLATINUM_HONEY_HELMET);
                        output.accept(ModItems.PLATINUM_HONEY_CHESTPLATE);
                        output.accept(ModItems.PLATINUM_HONEY_LEGGINGS);
                        output.accept(ModItems.PLATINUM_HONEY_BOOTS);
                        output.accept(ModItems.PLATINUM_HONEY_CHARM);
                        output.accept(ModItems.PLATINUM_HONEY_BELT);
                        output.accept(ModItems.PLATINUM_HONEY_GLOVES);

                        output.accept(ModItems.PRISMATIC_WAX_HELMET);
                        output.accept(ModItems.PRISMATIC_WAX_CHESTPLATE);
                        output.accept(ModItems.PRISMATIC_WAX_LEGGINGS);
                        output.accept(ModItems.PRISMATIC_WAX_BOOTS);
                        output.accept(ModItems.PRISMATIC_WAX_CHARM);
                        output.accept(ModItems.PRISMATIC_WAX_BELT);
                        output.accept(ModItems.PRISMATIC_WAX_GLOVES);
                    })
                    .title(Component.translatable("itemGroup.beecraft.beecraft"))
                    .build()
    );

    public static CreativeModeTab register(ResourceKey<CreativeModeTab> key, CreativeModeTab tab) {
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, tab);
    }

    public static void init() {
    }
}