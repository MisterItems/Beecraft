package net.beecraft.client.data;

import net.beecraft.Beecraft;
import net.beecraft.block.*;
import net.beecraft.block.custom.*;
import net.beecraft.client.renderer.entity.honeyconverter.HoneyConverterSpecialRenderer;
import net.beecraft.client.renderer.mole.item.MoleSpecialRenderer;
import net.beecraft.item.ModItems;
import net.beecraft.item.RuneEntry;
import net.beecraft.item.RuneType;
import net.beecraft.item.WandSkin;
import net.beecraft.item.component.ModComponents;
import net.beecraft.util.MoleType;
import net.beecraft.weather.Weather;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.ComponentContents;
import net.minecraft.client.renderer.item.properties.select.ItemBlockState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        createPollen(generator, (PollenBlock) ModBlocks.POLLEN_SINGLE);
        createPollen(generator, (PollenBlock) ModBlocks.POLLEN_DOUBLE);
        createPollen(generator, (PollenBlock) ModBlocks.POLLEN_TRIPLE);
        createPollen(generator, (PollenBlock) ModBlocks.POLLEN_QUADRUPLE);
        createPollen(generator, (PollenBlock) ModBlocks.POLLEN_QUINTUPLE);
        createSlimeLayer(generator);
        createRedstoneLayer(generator);
        createAtomicLayer(generator);
        createSeedling(generator);
        createToken(generator);
        createRuneTable(generator);

        generator.createAirLikeBlock(ModBlocks.BEE_FORCE_FIELD, ModItems.BEE_FORCE_FIELD);
        generator.createAirLikeBlock(ModBlocks.TOOL_FORCE_FIELD, ModItems.TOOL_FORCE_FIELD);

        createHoneyConverter(generator, ModBlocks.HONEY_CONVERTER, TextureMapping.getBlockTexture(Blocks.BEE_NEST, "_side"));
        createHoneyAtm(generator, ModBlocks.HONEY_ATM, Blocks.QUARTZ_BRICKS);
        createBlender(generator, ModBlocks.BLENDER, Blocks.QUARTZ_BRICKS);

        createMolehill(generator, ModBlocks.MOLEHILL);

        createBeecraftingRecipeBookBlock(generator, ModBlocks.BEECRAFTING_RECIPE_BOOK, TextureMapping.getBlockTexture(Blocks.BEE_NEST, "_side"));

        generator.createTrivialBlock(ModBlocks.BEECRAFTING_TABLE, TexturedModel.COLUMN);

        generator.createTrivialCube(ModBlocks.DENSE_SLIME);

        generator.createTrivialBlock(ModBlocks.WEATHER_FORECAST, TexturedModel.createDefault(TextureMapping::defaultTexture, ModModelTemplates.WEATHER_FORECAST));
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(ModItems.BEE_FORCE_FIELD, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TOOL_FORCE_FIELD, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.SCOOPER, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.RAKE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.MAGNET, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.BROOM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.SWORD_COLLECTOR, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.SHEARS_COLLECTOR, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.SCYTHE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.LARGE_MALLET, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.HONEY_SCEPTRE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_SAW, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.FRYING_PAN, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_SCEPTRE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER, ModelTemplates.FLAT_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.POLLEN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COMPRESSED_POLLEN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SUPER_COMPRESSED_POLLEN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SUPER_DUPER_COMPRESSED_POLLEN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOD_POLLEN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_GOD_POLLEN, ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(ModItems.HONEY, ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(ModItems.HONEY_JAR, ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(ModItems.HONEY_CANISTER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SLIME_DROPS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ROYAL_JELLY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MAJESTIC_JELLY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SACRILEGIOUS_JELLY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BLASPHEMOUS_JELLY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EVENTS_JELLY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EVOLVED_JELLY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MUTATED_JELLY, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MARIO_TOKEN, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MUTATED_SPIDER_EYE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.LARGE_BONE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PUTRID_FLESH, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WITHER_REMAINS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLAGUED_SPIDER_EYE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_INGOT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FROZEN_FEMUR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DRIED_CLOTH, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ZOGLIN_CAGE, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.SPROUT_MATTER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.STUPID_MATTER, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.HONEY_PACK, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.HONEY_WORMHOLE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_WORMHOLE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POLLEN_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SUPER_POLLEN_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MULTI_PURPOSE_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ALL_PURPOSE_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TOTAL_PURPOSE_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FRUIT_JAMMER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.HONEY_CONDENSER, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.STRENGTH_TALISMAN, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.WELL_FED_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WELL_FED_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WELL_FED_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WELL_FED_TALISMAN_MK4, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WELL_FED_TALISMAN_MK5, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.IRISH_FAMINE_TALISMAN_OFF, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.IRISH_FAMINE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.IRISH_FAMINE_TALISMAN_ALL, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.ASWEKKISTANIAN_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ASWEKKISTANIAN_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ASWEKKISTANIAN_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.WEST_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WEST_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WEST_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.ULTIMATE_TALISMAN_MKINF, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CRYPTOS_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CRYPTOS_TALISMAN_MKINF, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.COLLECTION_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COLLECTION_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COLLECTION_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MAD_SCIENTIST_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MAD_SCIENTIST_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MAD_SCIENTIST_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.GRASSLANDS_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BAMBOO_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MUSHROOM_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.VOLCANIC_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.HYPHAE_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ICY_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SPIKY_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EQUINOX_MOLE_TALISMAN, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.POLLEN_HELMET, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POLLEN_CHESTPLATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POLLEN_LEGGINGS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POLLEN_BOOTS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_HELMET, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_CHESTPLATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_LEGGINGS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_BOOTS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_HELMET, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_CHESTPLATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_LEGGINGS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_BOOTS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_HELMET, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_CHESTPLATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_LEGGINGS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_BOOTS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CELESTIAL_NECTARITE_HELMET, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CELESTIAL_NECTARITE_CHESTPLATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CELESTIAL_NECTARITE_LEGGINGS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CELESTIAL_NECTARITE_BOOTS, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.POLLEN_BELT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POLLEN_GLOVES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_BELT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_GLOVES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_BELT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_GLOVES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_BELT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_GLOVES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.INCENDIARY_BOMBSHELL_BELT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SLIMEGROWTH_SLUDGEBELT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.VOLTAIC_ELECTRIBELT, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.JIYGAS_INTELLECTUAL, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.BIOFILM_NUCLEOTIDE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.STEELCASEMENT_CORE, ModelTemplates.FLAT_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.CONDENSED_FIFTY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_ONE_THOUSAND, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_FIFTY_THOUSAND, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_ONE_MILLION, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_FIFTY_MILLION, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_ONE_BILLION, ModelTemplates.FLAT_ITEM);

        createWarpWandItem(generator, ModItems.WARP_WAND);
        generator.generateFlatItem(ModItems.SMALL_DIAMOND_KEY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.LARGE_DIAMOND_KEY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SALTY_KEY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.OBSIDIAN_KEY, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.BEE_SLOT_1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_3, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_4, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_5, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_6, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_7, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_8, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_9, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_10, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_11, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEE_SLOT_12, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.BEE_SLOT_13, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.COPPER_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.IRON_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLD_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DIAMOND_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EMERALD_TALISMAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.NETHERITE_TALISMAN, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.BASIC_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.HANK_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SLIME_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BOOST_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SPEED_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.REDSTONE_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DEMO_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.REPEATER_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FLOWER_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COAGULATED_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.KAMIKAZE_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TURBO_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MANLY_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COMPARATOR_BEE_ICON, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.ATOMIC_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MISSING_TEXTURE_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FORMIDI_BOMB_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CRYSTAL_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.OOZED_BEE_ICON, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MONSOON_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.NOTE_BLOCK_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CLOCKWORK_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MICROWAVED_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BLOSSOM_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EXHAUSTED_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COINFLIP_BEE_ICON, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.BOTE_BLOOST_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POWER_ROD_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.QUASAR_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SLUDGE_BEE_ICON, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.DETONATOR_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.IONIZED_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SCULK_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.UNIFORM_BEE_ICON, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.OAK_APPLE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.APRICOT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ELDERBERRIES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GRAPES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.OLIVE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BANANA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FIG, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CHERRIES, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.AVOCADO, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAISINS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SQUASH, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GUAVA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MULTI_HYPHAE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PEAR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLUM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEANS, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PICKLE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.AUBERGINE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CAYENNE_PEPPER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.HABANERO_PEPPER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TANGERINE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SLIME_WAD, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.POMEGRANATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PAPAYA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DRAGONFRUIT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.STARFRUIT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAMBUTAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DURIAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PASSIONFRUIT, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.OAK_APPLE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.APRICOT_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ELDERBERRY_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GRAPE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.OLIVE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BANANA_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FIG_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CHERRIES_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.AVOCADO_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAISIN_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SQUASH_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GUAVA_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MULTI_HYPHAE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PEAR_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLUM_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BEANS_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PICKLE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.AUBERGINE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CAYENNE_PEPPER_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.HABANERO_PEPPER_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TANGERINE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.POMEGRANATE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PAPAYA_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DRAGONFRUIT_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.STARFRUIT_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAMBUTAN_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DURIAN_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PASSIONFRUIT_JAM, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.RARIUM_HYPERMIX, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.WHITE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.YELLOW_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GREEN_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PINK_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PURPLE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BLUE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RED_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ORANGE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAINBOW_SMOOTHIE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EVIL_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SUPER_EVIL_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DASTARDLY_DAIQUIRI, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TREACHEROUS_TONIC, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COCA_COLA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PEPSI, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ASWEKK_BREW, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.VIAL_OF_UNSTABLE_SLIME, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ZENITH_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.JOLO_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TRUE_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TRUE_MIX_NEO, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WIGABOO_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SALSA, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MAGIC_SPROUT, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MINIATURE_TUBING, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.FLUX_JOINT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PULSAR_ANTENNA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TRANSMOGRIFIED_GRAPH, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.REDUX_CHAMBER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RIFT_CORE, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.REDSTONE_DOOHICKEY, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.EXPLOSCYTHE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.COAGO_BALLER, ModelTemplates.FLAT_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.OOZED_OUT_COAGO_BALLER, ModModelTemplates.LARGE_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.EXPLOSCYTHE_EX, ModModelTemplates.LARGE_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.REDSTONE_THINGAMAJIG, ModModelTemplates.LARGE_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER, ModModelTemplates.LARGE_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.POLLEN_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);

        createRuneItem(generator, ModItems.RUNE);
        createMole(generator, ModItems.MOLE);
        createMoleResidue(generator, ModItems.MOLE_RESIDUE);

        createWeatherInfoItem(generator, ModItems.WEATHER_INFO);
    }

    private static void createMole(ItemModelGenerators generator, Item moleItem) {
        Identifier modelLocation = ModModelTemplates.MOLE.create(moleItem, new TextureMapping(), generator.modelOutput);
        ItemModel.Unbaked unbaked = ItemModelUtils.specialModel(modelLocation, new MoleSpecialRenderer.Unbaked());
        generator.itemModelOutput.accept(moleItem, unbaked);
    }

    private void createHoneyConverter(BlockModelGenerators generator, Block block, Identifier particle) {
        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(ModelTemplates.PARTICLE_ONLY.create(block, TextureMapping.particle(particle), generator.modelOutput))));
        Item item = block.asItem();
        Identifier modelLocation = ModModelTemplates.HONEY_CONVERTER.create(item, TextureMapping.particle(particle), generator.modelOutput);
        ItemModel.Unbaked unbaked = ItemModelUtils.specialModel(modelLocation, new HoneyConverterSpecialRenderer.Unbaked());
        generator.itemModelOutput.accept(item, unbaked);
    }

    private void createHoneyAtm(BlockModelGenerators generator, Block block, Block particle) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(HoneyATMBlock.PART)
                        .generate((part) -> {
                            TextureMapping textureMapping = new TextureMapping().put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(block, "_" + part.name)).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particle));

                            Identifier resourceLocation = switch (part) {
                                case TOP -> ModModelTemplates.HONEY_ATM_TOP.createWithSuffix(block, "_" + part.name, textureMapping, generator.modelOutput);
                                case BOTTOM -> ModModelTemplates.HONEY_ATM_BOTTOM.createWithSuffix(block, "_" + part.name, textureMapping, generator.modelOutput);
                                case SIDE -> ModModelTemplates.HONEY_ATM_SIDE.createWithSuffix(block, "_" + part.name, textureMapping, generator.modelOutput);
                            };

                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        createHoneyAtmItem(generator);
    }

    private void createBlender(BlockModelGenerators generator, Block block, Block particle) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(BlenderBlock.PART)
                        .generate((part) -> {
                            TextureMapping textureMapping = new TextureMapping().put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(block, "_" + part.name)).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particle));

                            Identifier resourceLocation = switch (part) {
                                case BOTTOM -> ModModelTemplates.BLENDER_BOTTOM.createWithSuffix(block, "_" + part.name, textureMapping, generator.modelOutput);
                                case SIDE -> ModModelTemplates.BLENDER_SIDE.createWithSuffix(block, "_" + part.name, textureMapping, generator.modelOutput);
                            };

                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        createBlenderItem(generator);
    }

    private void createBeecraftingRecipeBookBlock(BlockModelGenerators generator, Block block, Identifier barticle) {
        generator.blockStateOutput
                .accept(MultiVariantGenerator.dispatch(block,
                                BlockModelGenerators.plainVariant(
                                        ModModelTemplates.BEECRAFTING_RECIPE_BOOK_BLOCK.create(block,
                                                new TextureMapping()
                                                        .put(TextureSlot.TEXTURE, ModelLocationUtils.getModelLocation(block))
                                                        .put(TextureSlot.PARTICLE, barticle),
                                                generator.modelOutput)))
                        .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));

    }

    private void createRuneTable(BlockModelGenerators generator) {
        TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.RUNE_TABLE));
        Identifier resourceLocation = ModModelTemplates.RUNE_TABLE.create(ModBlocks.RUNE_TABLE, textureMapping, generator.modelOutput);
        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.RUNE_TABLE, BlockModelGenerators.plainVariant(resourceLocation)));
        generator.registerSimpleItemModel(ModItems.RUNE_TABLE, resourceLocation);
    }

    private void createHoneyAtmItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.HONEY_ATM, "_bottom"));
        List<SelectItemModel.SwitchCase<String>> typeSwitch = new ArrayList<>();
        for (AtmPart part : HoneyATMBlock.PART.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(ModBlocks.HONEY_ATM, "_" + part.name)
            );
            typeSwitch.add(new SelectItemModel.SwitchCase<>(List.of(HoneyATMBlock.PART.getName(part)), unbaked));
        }
        generator.itemModelOutput.accept(ModItems.HONEY_ATM, ItemModelUtils.select(new ItemBlockState(HoneyATMBlock.PART.getName()), defaultModel, typeSwitch));
    }

    private void createBlenderItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.BLENDER, "_bottom"));
        List<SelectItemModel.SwitchCase<String>> typeSwitch = new ArrayList<>();
        for (BlenderPart part : BlenderBlock.PART.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(ModBlocks.BLENDER, "_" + part.name)
            );
            typeSwitch.add(new SelectItemModel.SwitchCase<>(List.of(BlenderBlock.PART.getName(part)), unbaked));
        }
        generator.itemModelOutput.accept(ModItems.BLENDER, ItemModelUtils.select(new ItemBlockState(BlenderBlock.PART.getName()), defaultModel, typeSwitch));
    }

    private void createPollen(BlockModelGenerators generator, PollenBlock block) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block).with(
                        PropertyDispatch.initial(PollenBlock.TYPE, block.heightProperty, PollenBlock.MODIFIER)
                                .generate((type, height, modifier) -> {
                                    TextureMapping textureMapping = new TextureMapping()
                                            .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_" + type.getSerializedName()))
                                            .put(TextureSlot.SIDE, Beecraft.id("pollen").withPath(path -> "block/" + path + (type == PollenType.RED ? "_side_red" : "_side")));
                                    Identifier overlay = modifier == PollenModifier.NONE
                                            ? null
                                            : Beecraft.id("block/pollen_" + modifier.getSerializedName() + "_overlay");
                                    if (overlay != null) textureMapping.put(ModTextureMapping.OVERLAY, overlay);
                                    int index = Mth.floor(Mth.lerp((float) (height - 1) / (float) (block.heightProperty.max - 1), 1.0F, 16.0F)) - 1;
                                    ModelTemplate[] templateArray = switch (modifier) {
                                        case NONE -> ModModelTemplates.POLLEN_TEMPLATES;
                                        case ENCASED -> ModModelTemplates.OVERLAY_POLLEN_TEMPLATES;
                                        case CONCENTRATED, BLOSSOMING -> ModModelTemplates.OVERLAY_POLLEN_TEMPLATES_EMISSIVE;
                                    };
                                    Identifier resourceLocation = templateArray[index].createWithSuffix(block, "_" + type.getSerializedName() + "_" + height + "_" + modifier.getSerializedName(), textureMapping, generator.modelOutput);
                                    return BlockModelGenerators.plainVariant(resourceLocation);
                                })
                )
        );

        createPollenItem(generator, block);
    }

    private void createPollenItem(BlockModelGenerators generator, PollenBlock block) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(block, "_" + PollenType.WHITE.getSerializedName() + "_" + block.heightProperty.max + "_" + PollenModifier.NONE.getSerializedName()));
        ArrayList<SelectItemModel.SwitchCase<String>> list = new ArrayList<>();
        for (PollenType type : PollenBlock.TYPE.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(block, "_" + type.getSerializedName() + "_" + block.heightProperty.max + "_" + PollenModifier.NONE.getSerializedName())
            );
            list.add(new SelectItemModel.SwitchCase<>(List.of(PollenBlock.TYPE.getName(type)), unbaked));
        }
        generator.itemModelOutput.accept(block.asItem(), ItemModelUtils.select(new ItemBlockState(PollenBlock.TYPE.getName()), defaultModel, list));
    }

    private void createMolehill(BlockModelGenerators generator, Block block) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(MolehillBlock.TYPE, MolehillBlock.STAGE)
                        .generate((type, stage) -> {
                            TextureMapping textureMapping = new TextureMapping().put(TextureSlot.TEXTURE, type.molehillTexture);
                            Identifier resourceLocation = (switch (stage) {
                                case FRESH -> ModModelTemplates.MOLEHILL_FRESH;
                                case DISAPPEARING -> ModModelTemplates.MOLEHILL_DISAPPEARING;
                            }).createWithSuffix(block, "_" + type.getSerializedName() + "_" + stage.getSerializedName(), textureMapping, generator.modelOutput);
                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ));
        createMolehillItem(generator, block);
    }

    private void createMolehillItem(BlockModelGenerators generator, Block block) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(block, "_" + MoleType.GRASSLANDS.getSerializedName() + "_" + MolehillStage.FRESH.getSerializedName()));
        ArrayList<SelectItemModel.SwitchCase<String>> list = new ArrayList<>();
        for (MoleType type : MolehillBlock.TYPE.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(block, "_" + type.getSerializedName() + "_" + MolehillStage.FRESH.getSerializedName())
            );
            list.add(new SelectItemModel.SwitchCase<>(List.of(MolehillBlock.TYPE.getName(type)), unbaked));
        }
        generator.itemModelOutput.accept(block.asItem(), ItemModelUtils.select(new ItemBlockState(MolehillBlock.TYPE.getName()), defaultModel, list));
    }

    private void createRuneItem(ItemModelGenerators generator, Item item) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_" + RuneType.TRIGGERING.getSerializedName()));
        ArrayList<SelectItemModel.SwitchCase<RuneEntry>> list = new ArrayList<>();
        for (RuneType type : RuneType.values()) {
            Identifier location = ModelLocationUtils.getModelLocation(item, "_" + type.getSerializedName());
            ItemModelUtils.plainModel(ModelTemplates.FLAT_HANDHELD_ITEM.create(location, TextureMapping.layer0(location), generator.modelOutput));

            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(location);
            for (int tier = 1; tier <= 5; tier++) {
                list.add(new SelectItemModel.SwitchCase<>(List.of(new RuneEntry(type, tier)), unbaked));
            }
        }
        generator.itemModelOutput.accept(item, ItemModelUtils.select(new ComponentContents<>(ModComponents.RUNE_ENTRY), defaultModel, list));
    }

    private void createWeatherInfoItem(ItemModelGenerators generator, Item item) {
        Identifier defaultLocation = ModelLocationUtils.getModelLocation(item);
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(defaultLocation, TextureMapping.layer0(defaultLocation), generator.modelOutput));
        ArrayList<SelectItemModel.SwitchCase<Weather>> list = new ArrayList<>();
        for (Weather weather : Weather.values()) {
            Identifier location = ModelLocationUtils.getModelLocation(item, "_" + weather.getSerializedName());
            ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(location, TextureMapping.layer0(location), generator.modelOutput));

            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(location);
            list.add(new SelectItemModel.SwitchCase<>(List.of(weather), unbaked));
        }
        generator.itemModelOutput.accept(item, ItemModelUtils.select(new ComponentContents<>(ModComponents.WEATHER), defaultModel, list));
    }

    private void createMoleResidue(ItemModelGenerators generator, Item item) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_" + MoleType.GRASSLANDS.getSerializedName()));
        ArrayList<SelectItemModel.SwitchCase<MoleType>> list = new ArrayList<>();
        for (MoleType moleType : MoleType.values()) {
            Identifier location = ModelLocationUtils.getModelLocation(item, "_" + moleType.getSerializedName());
            ItemModelUtils.plainModel(ModelTemplates.FLAT_HANDHELD_ITEM.create(location, TextureMapping.layer0(location), generator.modelOutput));

            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(location);
            list.add(new SelectItemModel.SwitchCase<>(List.of(moleType), unbaked));
        }
        generator.itemModelOutput.accept(item, ItemModelUtils.select(new ComponentContents<>(ModComponents.MOLE_TYPE), defaultModel, list));
    }

    private void createSlimeLayer(BlockModelGenerators generator) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.SLIME_LAYER).with(PropertyDispatch.initial(SlimeLayerBlock.HEIGHT, SlimeLayerBlock.TYPE, SlimeLayerBlock.SCULK)
                        .generate((height, type, sculk) -> {
                            if (sculk) {
                                TextureMapping textureMapping = ModTextureMapping.sculkSlime(TextureMapping.getBlockTexture(ModBlocks.SLIME_LAYER, "_" + type.getSerializedName()), Beecraft.id("block/slime_sculk"));
                                Identifier model = ModModelTemplates.OVERLAY_SLIME_LAYERS[height - 1].createWithSuffix(ModBlocks.SLIME_LAYER, "_" + type.getSerializedName() + "_" + height + "_sculk", textureMapping, generator.modelOutput);
                                return BlockModelGenerators.plainVariant(model);
                            } else {
                                TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.SLIME_LAYER, "_" + type.getSerializedName()));
                                Identifier model = ModModelTemplates.SLIME_LAYERS[height - 1].createWithSuffix(ModBlocks.SLIME_LAYER, "_" + type.getSerializedName() + "_" + height, textureMapping, generator.modelOutput);
                                return BlockModelGenerators.plainVariant(model);
                            }
                        })
                ));
        createSlimeLayerItem(generator);
    }

    private void createSlimeLayerItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.SLIME_LAYER, "_" + SlimeType.SLIME.getSerializedName() + "_1"));
        ArrayList<SelectItemModel.SwitchCase<String>> list = new ArrayList<>();
        for (SlimeType type : SlimeLayerBlock.TYPE.getPossibleValues()) {
            List<SelectItemModel.SwitchCase<String>> sculkSwitch = new ArrayList<>();
            for (boolean sculk : SlimeLayerBlock.SCULK.getPossibleValues()) {
                ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                        ModelLocationUtils.getModelLocation(ModBlocks.SLIME_LAYER, "_" + type.getSerializedName() + "_1" + (sculk ? "_sculk" : ""))
                );
                sculkSwitch.add(new SelectItemModel.SwitchCase<>(List.of(SlimeLayerBlock.SCULK.getName(sculk)), unbaked));
            }
            list.add(
                    new SelectItemModel.SwitchCase<>(
                            List.of(SlimeLayerBlock.TYPE.getName(type)),
                            ItemModelUtils.select(new ItemBlockState(SlimeLayerBlock.SCULK.getName()), defaultModel, sculkSwitch)
                    )
            );
        }
        generator.itemModelOutput.accept(ModItems.SLIME_LAYER, ItemModelUtils.select(new ItemBlockState(SlimeLayerBlock.TYPE.getName()), defaultModel, list));
    }

    private void createRedstoneLayer(BlockModelGenerators generator) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.REDSTONE_LAYER).with(PropertyDispatch.initial(RedstoneLayerBlock.TYPE, RedstoneLayerBlock.CRYSTALLIZED)
                        .generate((type, crystallized) -> {
                            String suffix = "_" + type.getSerializedName() + (crystallized ? "_crystallized" : "");
                            TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.REDSTONE_LAYER, suffix));
                            Identifier resourceLocation = ModModelTemplates.REDSTONE_LAYER.createWithSuffix(ModBlocks.REDSTONE_LAYER, suffix, textureMapping, generator.modelOutput);
                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ));
        createRedstoneLayerItem(generator);
    }

    private void createRedstoneLayerItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.REDSTONE_LAYER, "_" + RedstoneType.REDSTONE.getSerializedName()));
        List<SelectItemModel.SwitchCase<String>> typeSwitch = new ArrayList<>();
        for (RedstoneType type : RedstoneLayerBlock.TYPE.getPossibleValues()) {
            List<SelectItemModel.SwitchCase<String>> crystallizedSwitch = new ArrayList<>();
            for (boolean crystallized : RedstoneLayerBlock.CRYSTALLIZED.getPossibleValues()) {
                ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                        ModelLocationUtils.getModelLocation(ModBlocks.REDSTONE_LAYER, "_" + type.getSerializedName() + (crystallized ? "_crystallized" : ""))
                );
                crystallizedSwitch.add(new SelectItemModel.SwitchCase<>(List.of(RedstoneLayerBlock.CRYSTALLIZED.getName(crystallized)), unbaked));
            }
            typeSwitch.add(
                    new SelectItemModel.SwitchCase<>(
                            List.of(RedstoneLayerBlock.TYPE.getName(type)),
                            ItemModelUtils.select(new ItemBlockState(RedstoneLayerBlock.CRYSTALLIZED.getName()), defaultModel, crystallizedSwitch)
                    )
            );
        }
        generator.itemModelOutput.accept(ModItems.REDSTONE_LAYER, ItemModelUtils.select(new ItemBlockState(RedstoneLayerBlock.TYPE.getName()), defaultModel, typeSwitch));
    }

    private void createAtomicLayer(BlockModelGenerators generator) {
        TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.ATOMIC_LAYER));
        Identifier resourceLocation = ModModelTemplates.ATOMIC_LAYER.create(ModBlocks.ATOMIC_LAYER, textureMapping, generator.modelOutput);
        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.ATOMIC_LAYER, BlockModelGenerators.plainVariant(resourceLocation)));
        generator.registerSimpleItemModel(ModItems.ATOMIC_LAYER, resourceLocation);
    }

    private void createSeedling(BlockModelGenerators generator) {
        TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.SEEDLING));
        Identifier resourceLocation = ModModelTemplates.SEEDLING.create(ModBlocks.SEEDLING, textureMapping, generator.modelOutput);
        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.SEEDLING, BlockModelGenerators.plainVariant(resourceLocation)));
        generator.registerSimpleItemModel(ModItems.SEEDLING, resourceLocation);
    }

    private void createToken(BlockModelGenerators generator) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.TOKEN).with(PropertyDispatch.initial(TokenBlock.TYPE)
                        .generate((type) -> {
                            TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.TOKEN, "_" + type.getSerializedName()));
                            Identifier resourceLocation = ModModelTemplates.TOKEN.createWithSuffix(ModBlocks.TOKEN, "_" + type.getSerializedName(), textureMapping, generator.modelOutput);
                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ));
        createTokenItem(generator);
    }

    private void createTokenItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.TOKEN, "_" + TokenType.BOMB.getSerializedName()));
        List<SelectItemModel.SwitchCase<String>> typeSwitch = new ArrayList<>();
        for (TokenType type : TokenBlock.TYPE.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(ModBlocks.TOKEN, "_" + type.getSerializedName())
            );
            typeSwitch.add(new SelectItemModel.SwitchCase<>(List.of(TokenBlock.TYPE.getName(type)), unbaked));
        }
        generator.itemModelOutput.accept(ModItems.TOKEN, ItemModelUtils.select(new ItemBlockState(TokenBlock.TYPE.getName()), defaultModel, typeSwitch));
    }

    private void createWarpWandItem(ItemModelGenerators generator, Item item) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_" + WandSkin.DEFAULT.getSerializedName()));
        ArrayList<SelectItemModel.SwitchCase<WandSkin>> list = new ArrayList<>();
        for (WandSkin skin : WandSkin.values()) {
            Identifier location = ModelLocationUtils.getModelLocation(item, "_" + skin.getSerializedName());
            ItemModelUtils.plainModel(ModelTemplates.FLAT_HANDHELD_ITEM.create(location, TextureMapping.layer0(location), generator.modelOutput));

            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(location);
            list.add(new SelectItemModel.SwitchCase<>(List.of(skin), unbaked));
        }
        generator.itemModelOutput.accept(item, ItemModelUtils.select(new ComponentContents<>(ModComponents.WAND_SKIN), defaultModel, list));
    }
}
