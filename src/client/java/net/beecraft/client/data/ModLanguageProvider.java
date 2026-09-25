package net.beecraft.client.data;

import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.ModBlocks;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.ModEntities;
import net.beecraft.item.JellyBias;
import net.beecraft.item.ModCreativeModeTabs;
import net.beecraft.item.ModItems;
import net.beecraft.item.RuneType;
import net.beecraft.util.MoleType;
import net.beecraft.util.RomanNumber;
import net.beecraft.weather.Weather;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    protected ModLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    protected ModLanguageProvider(FabricDataOutput dataOutput, String languageCode, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, languageCode, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder builder) {
        builder.add(ModEntities.BEE, "Bee");
        builder.add(ModEntities.SPROUT, "Sprout");
        builder.add(ModEntities.MOLE, "Mole");
        builder.add(ModEntities.CELESTIAL_RIFT, "Celestial Rift");

        builder.add(ModCreativeModeTabs.BEECRAFT_KEY, "Beecraft");
        builder.add(ModCreativeModeTabs.BEECRAFT_RUNES_KEY, "Beecraft Runes");
        builder.add(ModCreativeModeTabs.BEECRAFT_MOLES_KEY, "Beecraft Moles");

        builder.add(ModBlocks.POLLEN_SINGLE, "Pollen");
        builder.add(ModBlocks.REDSTONE_LAYER, "Redstone Layer");
        builder.add(ModBlocks.TOKEN, "Token");
        builder.add(ModBlocks.BEE_FORCE_FIELD, "Bee Force Field");
        builder.add(ModBlocks.TOOL_FORCE_FIELD, "Tool Force Field");
        builder.add(ModBlocks.HONEY_CONVERTER, "Honey Converter");
        builder.add(ModBlocks.HONEY_ATM, "Honey Atm");
        builder.add(ModBlocks.BEECRAFTING_TABLE, "Beecrafting Table");
        builder.add(ModBlocks.RUNE_TABLE, "Rune Table");
        builder.add(ModBlocks.BLENDER, "Blender");
        builder.add(ModBlocks.MOLEHILL, "Molehill");
        builder.add(ModBlocks.DENSE_SLIME, "Dense Slime");
        builder.add(ModBlocks.WEATHER_FORECAST, "Weather Forecast");

        builder.add(ModItems.POLLEN_BLOCK_SINGLE, "Pollen Single");
        builder.add(ModItems.POLLEN_BLOCK_DOUBLE, "Pollen Double");
        builder.add(ModItems.POLLEN_BLOCK_TRIPLE, "Pollen Triple");
        builder.add(ModItems.POLLEN_BLOCK_QUADRUPLE, "Pollen Quadruple");
        builder.add(ModItems.POLLEN_BLOCK_QUINTUPLE, "Pollen Quintuple");
        //TOOLS
        builder.add(ModItems.SCOOPER, "Scooper");
        builder.add(ModItems.RAKE, "Rake");
        builder.add(ModItems.MAGNET, "Magnet");
        builder.add(ModItems.BROOM, "Broom");
        builder.add(ModItems.SWORD_COLLECTOR, "Sword");
        builder.add(ModItems.SHEARS_COLLECTOR, "Shears");
        builder.add(ModItems.SCYTHE, "Scythe");
        builder.add(ModItems.LARGE_MALLET, "Large Mallet");
        builder.add(ModItems.HONEY_SCEPTRE, "Honey Sceptre");
        builder.add(ModItems.GOLDEN_SAW, "Golden Saw");
        builder.add(ModItems.FRYING_PAN, "Frying Pan");
        builder.add(ModItems.PLATINUM_SCEPTRE, "Platinum Sceptre");
        builder.add(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER, "Trajectorial Newton's Scooper");
        builder.add(ModItems.COAGO_BALLER, "Coago-Baller");
        builder.add(ModItems.EXPLOSCYTHE, "Exploscythe");
        builder.add(ModItems.REDSTONE_DOOHICKEY, "Redstone Doohickey");

        builder.add(ModItems.OOZED_OUT_COAGO_BALLER, "Oozed-out Coago-Baller");
        builder.add(ModItems.EXPLOSCYTHE_EX, "Exploscythe Ex");
        builder.add(ModItems.REDSTONE_THINGAMAJIG, "Redstone Thingamajig");

        builder.add(ModItems.HYPER_PARABOLIC_SINGULARITY_SCOOPER, "Hyper-Parabolic Singularity Scooper");

        builder.add(ModItems.POLLEN_CHARM, "Pollen Charm");
        builder.add(ModItems.GOLDEN_HONEY_CHARM, "Golden Honey Charm");
        builder.add(ModItems.PLATINUM_HONEY_CHARM, "Platinum Honey Charm");
        builder.add(ModItems.PRISMATIC_WAX_CHARM, "Prismatic Wax Charm");

        builder.add(ModItems.POLLEN, "Pollen");
        builder.add(ModItems.COMPRESSED_POLLEN, "Compressed Pollen");
        builder.add(ModItems.SUPER_COMPRESSED_POLLEN, "Super Compressed Pollen");
        builder.add(ModItems.SUPER_DUPER_COMPRESSED_POLLEN, "Super Duper Compressed Pollen");
        builder.add(ModItems.GOD_POLLEN, "God Pollen");
        builder.add(ModItems.PLATINUM_GOD_POLLEN, "Platinum God Pollen");
        builder.add(ModBlocks.SLIME_LAYER, "Slime Layer");
//        builder.add(ModItems.HONEY, "Honey");
//        builder.add(ModItems.HONEY_JAR, "Honey Jar");
//        builder.add(ModItems.HONEY_CANISTER, "Honey Canister");
        builder.add(ModItems.SLIME_DROPS, "Slime Drops");
        builder.add(ModItems.ROYAL_JELLY, "Royal Jelly");
        builder.add(ModItems.MAJESTIC_JELLY, "Majestic Jelly");
        builder.add(ModItems.SACRILEGIOUS_JELLY, "Sacrilegious Jelly");
        builder.add(ModItems.BLASPHEMOUS_JELLY, "Blasphemous Jelly");
        builder.add(ModItems.EVENTS_JELLY, "Events Jelly");
        builder.add(ModItems.EVOLVED_JELLY, "Evolved Jelly");
        builder.add(ModItems.MUTATED_JELLY, "Mutated Jelly");

        builder.add(ModItems.MARIO_TOKEN, "Mario Token");

        builder.add(ModItems.MUTATED_SPIDER_EYE, "Mutated Spider Eye");
        builder.add(ModItems.LARGE_BONE, "Large Bone");
        builder.add(ModItems.PUTRID_FLESH, "Putrid Flesh");
        builder.add(ModItems.WITHER_REMAINS, "Wither Remains");
        builder.add(ModItems.PLAGUED_SPIDER_EYE, "Plagued Spider Eye");
        builder.add(ModItems.PLATINUM_INGOT, "Platinum Ingot");
        builder.add(ModItems.FROZEN_FEMUR, "Frozen Femur");
        builder.add(ModItems.DRIED_CLOTH, "Dried Cloth");
        builder.add(ModItems.ZOGLIN_CAGE, "Zoglin Cage");

        builder.add(ModItems.SPROUT_MATTER, "Sprout Matter");
        builder.add(ModItems.STUPID_MATTER, "Stupid Matter");

        builder.add(ModItems.HONEY_PACK, "Honey Pack");
        builder.add(ModItems.HONEY_WORMHOLE, "Honey Wormhole");
        builder.add(ModItems.PLATINUM_WORMHOLE, "Platinum Wormhole");
        builder.add(ModItems.POLLEN_COMPRESSOR, "Pollen Compressor");
        builder.add(ModItems.SUPER_POLLEN_COMPRESSOR, "Super Pollen Compressor");
        builder.add(ModItems.MULTI_PURPOSE_COMPRESSOR, "Multi-Purpose Compressor");
        builder.add(ModItems.ALL_PURPOSE_COMPRESSOR, "All-Purpose Compressor");
        builder.add(ModItems.TOTAL_PURPOSE_COMPRESSOR, "Total-Purpose Compressor");
        builder.add(ModItems.FRUIT_JAMMER, "Fruit Jammer");
        builder.add(ModItems.HONEY_CONDENSER, "Honey Condenser");

        builder.add(ModItems.STRENGTH_TALISMAN, "Strength Talisman");

        builder.add(ModItems.WELL_FED_TALISMAN_MK1, "Well Fed Talisman MK1");
        builder.add(ModItems.WELL_FED_TALISMAN_MK2, "Well Fed Talisman MK2");
        builder.add(ModItems.WELL_FED_TALISMAN_MK3, "Well Fed Talisman MK3");
        builder.add(ModItems.WELL_FED_TALISMAN_MK4, "Well Fed Talisman MK4");
        builder.add(ModItems.WELL_FED_TALISMAN_MK5, "Well Fed Talisman MK5");

        builder.add(ModItems.IRISH_FAMINE_TALISMAN_OFF, "Irish Famine Talisman");
        builder.add(ModItems.IRISH_FAMINE_TALISMAN, "Irish Famine Talisman");
        builder.add(ModItems.IRISH_FAMINE_TALISMAN_ALL, "Irish Famine Talisman");

        builder.add(ModItems.ASWEKKISTANIAN_TALISMAN_MK1, "Aswekkistanian Talisman MK1");
        builder.add(ModItems.ASWEKKISTANIAN_TALISMAN_MK2, "Aswekkistanian Talisman MK2");
        builder.add(ModItems.ASWEKKISTANIAN_TALISMAN_MK3, "Aswekkistanian Talisman MK3");

        builder.add(ModItems.WEST_TALISMAN_MK1, "West Talisman MK1");
        builder.add(ModItems.WEST_TALISMAN_MK2, "West Talisman MK2");
        builder.add(ModItems.WEST_TALISMAN_MK3, "West Talisman MK3");

        builder.add(ModItems.ULTIMATE_TALISMAN_MKINF, "Ultimate Talisman MK∞");
        builder.add(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED, "Ultimate Talisman MK∞²");
        builder.add(ModItems.CRYPTOS_TALISMAN, "Cryptos Talisman");
        builder.add(ModItems.CRYPTOS_TALISMAN_MKINF, "Cryptos Talisman Mk∞");

        builder.add(ModItems.COLLECTION_TALISMAN_MK1, "Collection Talisman MK1");
        builder.add(ModItems.COLLECTION_TALISMAN_MK2, "Collection Talisman MK2");
        builder.add(ModItems.COLLECTION_TALISMAN_MK3, "Collection Talisman MK3");

        builder.add(ModItems.MAD_SCIENTIST_TALISMAN_MK1, "Mad Scientist Talisman MK1");
        builder.add(ModItems.MAD_SCIENTIST_TALISMAN_MK2, "Mad Scientist Talisman MK2");
        builder.add(ModItems.MAD_SCIENTIST_TALISMAN_MK3, "Mad Scientist Talisman MK3");

        builder.add(ModItems.GRASSLANDS_MOLE_TALISMAN, "Grasslands Mole Talisman");
        builder.add(ModItems.BAMBOO_MOLE_TALISMAN, "Bamboo Mole Talisman");
        builder.add(ModItems.MUSHROOM_MOLE_TALISMAN, "Mushroom Mole Talisman");
        builder.add(ModItems.VOLCANIC_MOLE_TALISMAN, "Volcanic Mole Talisman");
        builder.add(ModItems.HYPHAE_MOLE_TALISMAN, "Hyphae Mole Talisman");
        builder.add(ModItems.ICY_MOLE_TALISMAN, "Icy Mole Talisman");
        builder.add(ModItems.SPIKY_MOLE_TALISMAN, "Spiky Mole Talisman");
        builder.add(ModItems.EQUINOX_MOLE_TALISMAN, "Equinox Mole Talisman");

        builder.add(ModItems.CONDENSED_FIFTY, "Condensed Fifty Honey");
        builder.add(ModItems.CONDENSED_ONE_THOUSAND, "Condensed One Thousand Honey");
        builder.add(ModItems.CONDENSED_FIFTY_THOUSAND, "Condensed Fifty Thousand Honey");
        builder.add(ModItems.CONDENSED_ONE_MILLION, "Condensed One Million Honey");
        builder.add(ModItems.CONDENSED_FIFTY_MILLION, "Condensed Fifty Million Honey");
        builder.add(ModItems.CONDENSED_ONE_BILLION, "Condensed One Billion Honey");

        builder.add(ModItems.WARP_WAND, "Warp Wand");
        builder.add(ModItems.SMALL_DIAMOND_KEY, "Small Diamond Key");
        builder.add(ModItems.LARGE_DIAMOND_KEY, "Large Diamond Key");
        builder.add(ModItems.SALTY_KEY, "Salty Key");
        builder.add(ModItems.OBSIDIAN_KEY, "Obsidian Key");

        builder.add(ModItems.POLLEN_HELMET, "Pollen Helmet");
        builder.add(ModItems.POLLEN_CHESTPLATE, "Pollen Chestplate");
        builder.add(ModItems.POLLEN_LEGGINGS, "Pollen Leggings");
        builder.add(ModItems.POLLEN_BOOTS, "Pollen Boots");
        builder.add(ModItems.GOLDEN_HONEY_HELMET, "Golden Honey Helmet");
        builder.add(ModItems.GOLDEN_HONEY_CHESTPLATE, "Golden Honey Chestplate");
        builder.add(ModItems.GOLDEN_HONEY_LEGGINGS, "Golden Honey Leggings");
        builder.add(ModItems.GOLDEN_HONEY_BOOTS, "Golden Honey Boots");
        builder.add(ModItems.PLATINUM_HONEY_HELMET, "Platinum Honey Helmet");
        builder.add(ModItems.PLATINUM_HONEY_CHESTPLATE, "Platinum Honey Chestplate");
        builder.add(ModItems.PLATINUM_HONEY_LEGGINGS, "Platinum Honey Leggings");
        builder.add(ModItems.PLATINUM_HONEY_BOOTS, "Platinum Honey Boots");
        builder.add(ModItems.PRISMATIC_WAX_HELMET, "Prismatic Wax Helmet");
        builder.add(ModItems.PRISMATIC_WAX_CHESTPLATE, "Prismatic Wax Chestplate");
        builder.add(ModItems.PRISMATIC_WAX_LEGGINGS, "Prismatic Wax Leggings");
        builder.add(ModItems.PRISMATIC_WAX_BOOTS, "Prismatic Wax Boots");
        builder.add(ModItems.CELESTIAL_NECTARITE_HELMET, "Celestial Nectarite Helmet");
        builder.add(ModItems.CELESTIAL_NECTARITE_CHESTPLATE, "Celestial Nectarite Chestplate");
        builder.add(ModItems.CELESTIAL_NECTARITE_LEGGINGS, "Celestial Nectarite Leggings");
        builder.add(ModItems.CELESTIAL_NECTARITE_BOOTS, "Celestial Nectarite Boots");

        builder.add(ModItems.POLLEN_BELT, "Pollen Belt");
        builder.add(ModItems.POLLEN_GLOVES, "Pollen Gloves");
        builder.add(ModItems.GOLDEN_HONEY_BELT, "Golden Honey Belt");
        builder.add(ModItems.GOLDEN_HONEY_GLOVES, "Golden Honey Gloves");
        builder.add(ModItems.PLATINUM_HONEY_BELT, "Platinum Honey Belt");
        builder.add(ModItems.PLATINUM_HONEY_GLOVES, "Platinum Honey Gloves");
        builder.add(ModItems.PRISMATIC_WAX_BELT, "Prismatic Wax Belt");
        builder.add(ModItems.PRISMATIC_WAX_GLOVES, "Prismatic Wax Gloves");
        builder.add(ModItems.INCENDIARY_BOMBSHELL_BELT, "Incendiary Bombshell Belt");
        builder.add(ModItems.SLIMEGROWTH_SLUDGEBELT, "Slimegrowth Sludgebelt");
        builder.add(ModItems.VOLTAIC_ELECTRIBELT, "Voltaic Electribelt");

        builder.add(ModItems.JIYGAS_INTELLECTUAL, "Jiygas Intellectual");
        builder.add(ModItems.BIOFILM_NUCLEOTIDE, "Biofilm Nucleotide");
        builder.add(ModItems.STEELCASEMENT_CORE, "Steelcasement Core");

        builder.add(ModItems.BEE_SLOT_1, "Bee Slot One");
        builder.add(ModItems.BEE_SLOT_2, "Bee Slot Two");
        builder.add(ModItems.BEE_SLOT_3, "Bee Slot Three");
        builder.add(ModItems.BEE_SLOT_4, "Bee Slot Four");
        builder.add(ModItems.BEE_SLOT_5, "Bee Slot Five");
        builder.add(ModItems.BEE_SLOT_6, "Bee Slot Six");
        builder.add(ModItems.BEE_SLOT_7, "Bee Slot Seven");
        builder.add(ModItems.BEE_SLOT_8, "Bee Slot Eight");
        builder.add(ModItems.BEE_SLOT_9, "Bee Slot Nine");
        builder.add(ModItems.BEE_SLOT_10, "Bee Slot Ten");
        builder.add(ModItems.BEE_SLOT_11, "Bee Slot Eleven");
        builder.add(ModItems.BEE_SLOT_12, "Bee Slot Twelve");

        builder.add(ModItems.BEE_SLOT_13, "Event Bee Slot");

        builder.add(ModItems.COPPER_TALISMAN, "Copper Star Talisman");
        builder.add(ModItems.IRON_TALISMAN, "Iron Star Talisman");
        builder.add(ModItems.GOLD_TALISMAN, "Gold Star Talisman");
        builder.add(ModItems.DIAMOND_TALISMAN, "Diamond Star Talisman");
        builder.add(ModItems.EMERALD_TALISMAN, "Emerald Star Talisman");
        builder.add(ModItems.NETHERITE_TALISMAN, "Netherite Star Talisman");

        builder.add(ModItems.BASIC_BEE_ICON, "Basic Bee");
        builder.add(ModItems.HANK_BEE_ICON, "Hank Bee");
        builder.add(ModItems.SLIME_BEE_ICON, "Slime Bee");
        builder.add(ModItems.BOOST_BEE_ICON, "Boost Bee");
        builder.add(ModItems.SPEED_BEE_ICON, "Speed Bee");
        builder.add(ModItems.REDSTONE_BEE_ICON, "Redstone Bee");
        builder.add(ModItems.DEMO_BEE_ICON, "Demo Bee");
        builder.add(ModItems.REPEATER_BEE_ICON, "Repeater Bee");
        builder.add(ModItems.FLOWER_BEE_ICON, "Flower Bee");
        builder.add(ModItems.COAGULATED_BEE_ICON, "Coagulated Bee");
        builder.add(ModItems.KAMIKAZE_BEE_ICON, "Kamikaze Bee");
        builder.add(ModItems.TURBO_BEE_ICON, "Turbo Bee");
        builder.add(ModItems.MANLY_BEE_ICON, "Manly Bee");
        builder.add(ModItems.COMPARATOR_BEE_ICON, "Comparator Bee");

        builder.add(ModItems.ATOMIC_BEE_ICON, "Atomic Bee");
        builder.add(ModItems.MISSING_TEXTURE_BEE_ICON, "Missing Texture Bee");
        builder.add(ModItems.FORMIDI_BOMB_BEE_ICON, "Formidi-Bomb Bee");
        builder.add(ModItems.CRYSTAL_BEE_ICON, "Crystal Bee");
        builder.add(ModItems.OOZED_BEE_ICON, "Oozed Bee");

        builder.add(ModItems.MONSOON_BEE_ICON, "Monsoon Bee");
        builder.add(ModItems.NOTE_BLOCK_BEE_ICON, "Note Block Bee");
        builder.add(ModItems.CLOCKWORK_BEE_ICON, "Clockwork Bee");
        builder.add(ModItems.MICROWAVED_BEE_ICON, "Microwaved Bee");
        builder.add(ModItems.BLOSSOM_BEE_ICON, "Blossom Bee");
        builder.add(ModItems.EXHAUSTED_BEE_ICON, "Exhausted Bee");
        builder.add(ModItems.COINFLIP_BEE_ICON, "Coinflip Bee");

        builder.add(ModItems.BOTE_BLOOST_BEE_ICON, "Bote Bloost Bee");
        builder.add(ModItems.POWER_ROD_BEE_ICON, "Power Rod Bee");
        builder.add(ModItems.QUASAR_BEE_ICON, "Quasar Bee");
        builder.add(ModItems.SLUDGE_BEE_ICON, "Sludge Bee");

        builder.add(ModItems.DETONATOR_BEE_ICON, "Detonator Bee");
        builder.add(ModItems.IONIZED_BEE_ICON, "Ionized Bee");
        builder.add(ModItems.SCULK_BEE_ICON, "Sculk Bee");
        builder.add(ModItems.UNIFORM_BEE_ICON, "Uniform Bee");

        builder.add(ModItems.OAK_APPLE, "Oak Apple");
        builder.add(ModItems.APRICOT, "Apricot");
        builder.add(ModItems.ELDERBERRIES, "Elderberries");
        builder.add(ModItems.GRAPES, "Grapes");
        builder.add(ModItems.OLIVE, "Olives");
        builder.add(ModItems.BANANA, "Banana");
        builder.add(ModItems.FIG, "Fig");
        builder.add(ModItems.CHERRIES, "Cherries");
        builder.add(ModItems.AVOCADO, "Avocado");
        builder.add(ModItems.RAISINS, "Raisins");
        builder.add(ModItems.SQUASH, "Squash");
        builder.add(ModItems.GUAVA, "Guava");
        builder.add(ModItems.MULTI_HYPHAE, "Multi-Hyphae");
        builder.add(ModItems.PEAR, "Pear");
        builder.add(ModItems.PLUM, "Plum");
        builder.add(ModItems.BEANS, "Beans");
        builder.add(ModItems.PICKLE, "Pickle");
        builder.add(ModItems.AUBERGINE, "Aubergine");
        builder.add(ModItems.CAYENNE_PEPPER, "Cayenne Pepper");
        builder.add(ModItems.HABANERO_PEPPER, "Habanero Pepper");
        builder.add(ModItems.TANGERINE, "Tangerine");
        builder.add(ModItems.SLIME_WAD, "Slime Wad");
        builder.add(ModItems.MOLE_RESIDUE, "Mole Residue");
        builder.add(ModItems.MOLE, "Mole");

        builder.add(ModItems.POMEGRANATE, "Pomegranate");
        builder.add(ModItems.PAPAYA, "Papaya");
        builder.add(ModItems.DRAGONFRUIT, "Dragonfruit");
        builder.add(ModItems.STARFRUIT, "Starfruit");
        builder.add(ModItems.RAMBUTAN, "Rambutan");
        builder.add(ModItems.DURIAN, "Durian");
        builder.add(ModItems.PASSIONFRUIT, "Passionfruit");

        builder.add(ModItems.OAK_APPLE_JAM, "Oak Apple Jam");
        builder.add(ModItems.APRICOT_JAM, "Apricot Jam");
        builder.add(ModItems.ELDERBERRY_JAM, "Elderberries Jam");
        builder.add(ModItems.GRAPE_JAM, "Grapes Jam");
        builder.add(ModItems.OLIVE_JAM, "Olives Jam");
        builder.add(ModItems.BANANA_JAM, "Banana Jam");
        builder.add(ModItems.FIG_JAM, "Fig Jam");
        builder.add(ModItems.CHERRIES_JAM, "Cherries Jam");
        builder.add(ModItems.AVOCADO_JAM, "Avocado Jam");
        builder.add(ModItems.RAISIN_JAM, "Raisins Jam");
        builder.add(ModItems.SQUASH_JAM, "Squash Jam");
        builder.add(ModItems.GUAVA_JAM, "Guava Jam");
        builder.add(ModItems.MULTI_HYPHAE_JAM, "Multi-Hyphae Jam");
        builder.add(ModItems.PEAR_JAM, "Pear Jam");
        builder.add(ModItems.PLUM_JAM, "Plum Jam");
        builder.add(ModItems.BEANS_JAM, "Beans Jam");
        builder.add(ModItems.PICKLE_JAM, "Pickle Jam");
        builder.add(ModItems.AUBERGINE_JAM, "Aubergine Jam");
        builder.add(ModItems.CAYENNE_PEPPER_JAM, "Cayenne Pepper Jam");
        builder.add(ModItems.HABANERO_PEPPER_JAM, "Habanero Pepper Jam");
        builder.add(ModItems.TANGERINE_JAM, "Tangerine Jam");
        builder.add(ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, "Unusually Large Slime Chunk");

        builder.add(ModItems.POMEGRANATE_JAM, "Pomegranate Jam");
        builder.add(ModItems.PAPAYA_JAM, "Papaya Jam");
        builder.add(ModItems.DRAGONFRUIT_JAM, "Dragonfruit Jam");
        builder.add(ModItems.STARFRUIT_JAM, "Starfruit Jam");
        builder.add(ModItems.RAMBUTAN_JAM, "Rambutan Jam");
        builder.add(ModItems.DURIAN_JAM, "Durian Jam");
        builder.add(ModItems.PASSIONFRUIT_JAM, "Passionfruit Jam");

        builder.add(ModItems.RARIUM_HYPERMIX, "Rarium Hyper-mix");

        builder.add(ModItems.WHITE_POWDER, "White Powder");
        builder.add(ModItems.YELLOW_POWDER, "Yellow Powder");
        builder.add(ModItems.GREEN_POWDER, "Green Powder");
        builder.add(ModItems.PINK_POWDER, "Pink Powder");
        builder.add(ModItems.PURPLE_POWDER, "Purple Powder");
        builder.add(ModItems.BLUE_POWDER, "Blue Powder");
        builder.add(ModItems.RED_POWDER, "Red Powder");
        builder.add(ModItems.ORANGE_POWDER, "Orange Powder");
        builder.add(ModItems.RAINBOW_SMOOTHIE, "Rainbow Smoothie");
        builder.add(ModItems.EVIL_MIX, "Evil Mix");
        builder.add(ModItems.SUPER_EVIL_MIX, "Super Evil Mix");
        builder.add(ModItems.DASTARDLY_DAIQUIRI, "Dastardly Daiquiri");
        builder.add(ModItems.TREACHEROUS_TONIC, "Treacherous Tonic");
        builder.add(ModItems.COCA_COLA, "Coca-cola");
        builder.add(ModItems.PEPSI, "Pepsi");
        builder.add(ModItems.ASWEKK_BREW, "Aswekk Brew");
        builder.add(ModItems.VIAL_OF_UNSTABLE_SLIME, "Vial Of Unstable Slime");
        builder.add(ModItems.ZENITH_MIX, "Zenith Mix");
        builder.add(ModItems.JOLO_MIX, "Jolo Mix");
        builder.add(ModItems.TRUE_MIX, "True Mix");
        builder.add(ModItems.TRUE_MIX_NEO, "True Mix Neo");
        builder.add(ModItems.WIGABOO_MIX, "Wigaboo Mix");
        builder.add(ModItems.SALSA, "Salsa");

        builder.add(ModItems.MAGIC_SPROUT, "Magic Sprout");

        builder.add(ModItems.MINIATURE_TUBING, "Miniature Tubing");
        builder.add(ModItems.FLUX_JOINT, "Flux Joint");
        builder.add(ModItems.PULSAR_ANTENNA, "Pulsar Antenna");
        builder.add(ModItems.TRANSMOGRIFIED_GRAPH, "Transmogrified Graph");
        builder.add(ModItems.REDUX_CHAMBER, "Redux Chamber");
        builder.add(ModItems.RIFT_CORE, "Rift Core");

        builder.add(ModItems.WEATHER_INFO, "Weather Info");

        builder.add(ModMobEffects.INSTANT_CONVERSION.value(), "Instant Conversion");
        builder.add(ModMobEffects.LESSER_INSTANT_CONVERSION.value(), "Lesser Instant Conversion");
        builder.add(ModMobEffects.POLLEN_BOOST.value(), "Pollen Boost");
        builder.add(ModMobEffects.POLLEN_BOOST_PLUS.value(), "Pollen Boost+");
        builder.add(ModMobEffects.BOMB_BOOST.value(), "Bomb Boost");
        builder.add(ModMobEffects.COMPARING.value(), "Comparing");
        builder.add(ModMobEffects.OVERCLOCKED.value(), "Overclocked");
        builder.add(ModMobEffects.EXPLOSIVE.value(), "Explosive");
        builder.add(ModMobEffects.GUNPOWDERFUL.value(), "Gunpowderful");
        builder.add(ModMobEffects.COMBUSTIBLE.value(), "Combustible");
        builder.add(ModMobEffects.SCULK.value(), "Sculkified");
        builder.add(ModMobEffects.CRIT_CHANCE.value(), "Crit Chance");
        builder.add(ModMobEffects.BOMB_CHAIN.value(), "Bomb Chain");
        builder.add(ModMobEffects.OPTIMISATION.value(), "Optimisation");
        builder.add(ModMobEffects.QUANTAMETHASIZING.value(), "Quantamethasizing");
        builder.add(ModMobEffects.OOZED.value(), "Oozed");
        builder.add(ModMobEffects.POLLEN_HOUR.value(), "Pollen Hour");
        builder.add(ModMobEffects.BOMB_STACK.value(), "Bomb Stack");
        builder.add(ModMobEffects.BLOSSOMING.value(), "Blossoming");
        builder.add(ModMobEffects.FATIGUE_EMPOWERMENT.value(), "Fatigue Empowerment");
        builder.add(ModMobEffects.COINFLIP_HEADS.value(), "Heads");
        builder.add(ModMobEffects.COINFLIP_TAILS.value(), "Tails");
        builder.add(ModMobEffects.HONEY_DAY.value(), "Honey Day");

        builder.add(ModMobEffects.WHITE_POWDER.value(), "White Powder");
        builder.add(ModMobEffects.YELLOW_POWDER.value(), "Yellow Powder");
        builder.add(ModMobEffects.GREEN_POWDER.value(), "Green Powder");
        builder.add(ModMobEffects.PINK_POWDER.value(), "Pink Powder");
        builder.add(ModMobEffects.PURPLE_POWDER.value(), "Purple Powder");
        builder.add(ModMobEffects.BLUE_POWDER.value(), "Blue Powder");
        builder.add(ModMobEffects.RED_POWDER.value(), "Red Powder");
        builder.add(ModMobEffects.ORANGE_POWDER.value(), "Orange Powder");
        builder.add(ModMobEffects.RAINBOW_SMOOTHIE.value(), "Rainbow Smoothie");
        builder.add(ModMobEffects.EVIL_MIX.value(), "Evil Mix");
        builder.add(ModMobEffects.SUPER_EVIL_MIX.value(), "Super Evil Mix");
        builder.add(ModMobEffects.DASTARDLY_DAIQUIRI.value(), "Dastardly Daiquiri");
        builder.add(ModMobEffects.TREACHEROUS_TONIC.value(), "Treacherous Tonic");
        builder.add(ModMobEffects.FIZZY_DRINK.value(), "Fizzy Drink");
        builder.add(ModMobEffects.UNSTABLE_SLIME.value(), "Unstable Slime");
        builder.add(ModMobEffects.ZENITH_MIX.value(), "Zenith Mix");
        builder.add(ModMobEffects.JOLO_MIX.value(), "Jolo Mix");
        builder.add(ModMobEffects.TRUE_MIX.value(), "True Mix");
        builder.add(ModMobEffects.TRUE_MIX_NEO.value(), "True Mix Neo");
        builder.add(ModMobEffects.WIGABOO_MIX.value(), "Wigaboo Mix");
        builder.add(ModMobEffects.SALSA.value(), "Salsa");
        builder.add(ModMobEffects.UNIFORM.value(), "Uniform");
        builder.add(ModMobEffects.RIFT_PHASING.value(), "Rift Phasing");

        builder.add(ModMobEffects.REALLY_DRANK_IT.value(), "You Really Drank It");

        builder.add(enchantment(ModEnchantments.TRIGGERING), "Triggering");
        builder.add(enchantment(ModEnchantments.GATHERER), "Gatherer");
        builder.add(enchantment(ModEnchantments.TOKENIZING), "Tokenizing");
        builder.add(enchantment(ModEnchantments.PHOTOSYNTHESIS), "Photosynthesis");
        builder.add(enchantment(ModEnchantments.WELL_ROUNDED), "Well Rounded");
        builder.add(enchantment(ModEnchantments.STANK), "Stank");
        builder.add(enchantment(ModEnchantments.CLEMTANE), "Clemtane");
        builder.add(enchantment(ModEnchantments.FRUITSPLOSION), "Fruitsplosion");
        builder.add(enchantment(ModEnchantments.TOOLIGHT), "Toolight");
        builder.add(enchantment(ModEnchantments.TOOLON), "Toolon");
        builder.add(enchantment(ModEnchantments.MITOSIS), "Mitosis");
        builder.add(enchantment(ModEnchantments.FRUITOS), "Fruitos");
        builder.add(enchantment(ModEnchantments.LOW_HANGING), "Low Hanging");
        builder.add(enchantment(ModEnchantments.COAGEXCHANGE), "Coagexchange");
        builder.add(enchantment(ModEnchantments.WELL_TAKEN), "Well Taken");
        builder.add(enchantment(ModEnchantments.SLIMEIFICATION), "Slimeification");
        builder.add(enchantment(ModEnchantments.HEAVENLY), "Heavenly");
        builder.add(enchantment(ModEnchantments.BLOWTHROUGH), "Blowthrough");
        builder.add(enchantment(ModEnchantments.QUANTAMETHES), "Quantamethes");
        builder.add(enchantment(ModEnchantments.RAREX), "Rarex");
        builder.add(enchantment(ModEnchantments.LIMITATIONS), "Limitations");
        builder.add(enchantment(ModEnchantments.HYDRO), "Hydro");
        builder.add(enchantment(ModEnchantments.MISSING), "Missing");
        builder.add(enchantment(ModEnchantments.FALSE), "Prayer");

        builder.add(runeType(RuneType.TRIGGERING), "Triggering");
        builder.add(runeType(RuneType.GATHERER), "Gatherer");
        builder.add(runeType(RuneType.TOKENIZING), "Tokenizing");
        builder.add(runeType(RuneType.PHOTOSYNTHESIS), "Photosynthesis");
        builder.add(runeType(RuneType.WELL_ROUNDED), "Well Rounded");
        builder.add(runeType(RuneType.STANK), "Stank");
        builder.add(runeType(RuneType.CLEMTANE), "Clemtane");
        builder.add(runeType(RuneType.FRUITSPLOSION), "Fruitsplosion");
        builder.add(runeType(RuneType.TOOLIGHT), "Toolight");
        builder.add(runeType(RuneType.TOOLON), "Toolon");
        builder.add(runeType(RuneType.MITOSIS), "Mitosis");
        builder.add(runeType(RuneType.FRUITOS), "Fruitos");
        builder.add(runeType(RuneType.LOW_HANGING), "Low Hanging");
        builder.add(runeType(RuneType.COAGEXCHANGE), "Coagexchange");
        builder.add(runeType(RuneType.WELL_TAKEN), "Well Taken");
        builder.add(runeType(RuneType.SLIMEIFICATION), "Slimeification");
        builder.add(runeType(RuneType.HEAVENLY), "Heavenly");
        builder.add(runeType(RuneType.BLOWTHROUGH), "Blowthrough");
        builder.add(runeType(RuneType.QUANTAMETHES), "Quantamethes");
        builder.add(runeType(RuneType.RAREX), "Rarex");
        builder.add(runeType(RuneType.LIMITATIONS), "Limitations");
        builder.add(runeType(RuneType.HYDRO), "Hydro");
        builder.add(runeType(RuneType.MISSING), "Missing");
        builder.add(runeType(RuneType.FALSE), "Prayer");

        builder.add("death.attack.reallyDrankIt", "%1$s really drank it");

        builder.add("subtitle.beecraft.item.exploscythe.use", "Exploscythe ability used");
        builder.add("subtitle.beecraft.item.exploscythe_ex.use", "Exploscythe Ex ability used");
        builder.add("subtitle.beecraft.item.redstone_doohickey.use", "Doohickey ability used");
        builder.add("subtitle.beecraft.item.coago_baller.use", "Coago-Baller ability used");
        builder.add("subtitle.beecraft.item.oozed_out_coago_baller.use", "Oozed-out Coago-Baller ability used");

        builder.add("subtitle.beecraft.item.slimegrowth_sludgebelt.activate", "Slimegrowth Sludgebelt activated");

        builder.add("subtitle.beecraft.item.steelcasement_core.activate", "Steelcasement Core activated");
        builder.add("subtitle.beecraft.item.jiygas_intellectual.activate", "Jiygas Intellectual activated");
        builder.add("subtitle.beecraft.item.biofilm_nucleotide.activate", "Biofilm Nucleotide activated");

        builder.add("beecraft.item.modifiers.any", "When equipped:");
        builder.add("beecraft.item.modifiers.belt", "When on Waist:");
        builder.add("beecraft.item.modifiers.gloves", "When on Hands:");

        builder.add("beecraft.container.beecrafting_recipe_book", "Recipe Book");
        builder.add("beecraft.container.blender", "Blender");
        builder.add("beecraft.container.weather_forecast", "Weather Forecast");

        builder.add(ModAttributes.POLLEN, "Overall Pollen");
        builder.add(ModAttributes.DOUBLE_POLLEN_CHANCE, "Double Pollen Chance");
        builder.add(ModAttributes.WHITE_POLLEN, "White Pollen");
        builder.add(ModAttributes.YELLOW_POLLEN, "Yellow Pollen");
        builder.add(ModAttributes.GREEN_POLLEN, "Green Pollen");
        builder.add(ModAttributes.PINK_POLLEN, "Pink Pollen");
        builder.add(ModAttributes.PURPLE_POLLEN, "Purple Pollen");
        builder.add(ModAttributes.BLUE_POLLEN, "Blue Pollen");
        builder.add(ModAttributes.RED_POLLEN, "Red Pollen");
        builder.add(ModAttributes.ORANGE_POLLEN, "Orange Pollen");

        builder.add(ModAttributes.INSTANT_CONVERT_CHANCE, "Instant Conversion Chance");
        builder.add(ModAttributes.HONEY_FROM_SLIME, "Honey From Slime");
        builder.add(ModAttributes.FRUIT_CHANCE, "Fruit Chance");
        builder.add(ModAttributes.RARE_FRUIT_CHANCE, "Rare Fruit Chance");
        builder.add(ModAttributes.SEEDLING_CHANCE, "Seedling Chance");
        builder.add(ModAttributes.SEEDLING_BONUS, "Seedling Bonus");
        builder.add(ModAttributes.SEEDLING_DUPE, "Seedling Dupe");

        builder.add(ModAttributes.MULTI_TOKEN_ACTIVATE, "Multi Token Activate");
        builder.add(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE, "Redstone Multi Token Activate");
        builder.add(ModAttributes.MULTI_TOOL_ACTIVATE, "Multi Tool Activate");

        builder.add(ModAttributes.REPEATER_ABILITY_BONUS, "Repeater Ability Bonus");
        builder.add(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, "Redstone Layer Effectivity Bonus");
        builder.add(ModAttributes.BOMB_ABILITY_BONUS, "Bomb Ability Bonus");

        builder.add(ModAttributes.CELESTIAL_TIER, "Celestial Tier");

        builder.add(moleType(MoleType.GRASSLANDS), "Grasslands");
        builder.add(moleType(MoleType.BAMBOO), "Bamboo");
        builder.add(moleType(MoleType.MUSHROOM), "Mushroom");
        builder.add(moleType(MoleType.VOLCANIC), "Volcanic");
        builder.add(moleType(MoleType.HYPHAE), "Hyphae");
        builder.add(moleType(MoleType.ICY), "Icy");
        builder.add(moleType(MoleType.SPIKY), "Spiky");
        builder.add(moleType(MoleType.YIN), "Yin");
        builder.add(moleType(MoleType.YANG), "Yang");
        builder.add(moleType(MoleType.GOLD), "Gold");

        builder.add(JellyBias.NONE.getTranslationKey(), "None");
        builder.add(JellyBias.BOMB.getTranslationKey(), "Bomb");
        builder.add(JellyBias.REDSTONE.getTranslationKey(), "Redstone");
        builder.add(JellyBias.SLIME.getTranslationKey(), "Slime");
        builder.add(JellyBias.BOOST.getTranslationKey(), "Boost");

        builder.add("beecraft.weather." + Weather.BLOSSOMING.getSerializedName(), "Blossoming");
        builder.add("beecraft.weather." + Weather.POLLEN_CLOUD.getSerializedName(), "Pollen Cloud");
        builder.add("beecraft.weather." + Weather.SLIME_SMOG.getSerializedName(), "Slime Smog");
        builder.add("beecraft.weather." + Weather.TORNADO_TWISTER.getSerializedName(), "Tornado Twister");
        builder.add("beecraft.weather." + Weather.MONSOON.getSerializedName(), "Monsoon");
        builder.add("beecraft.weather." + Weather.HEATWAVE.getSerializedName(), "Heatwave");
        builder.add("beecraft.weather." + Weather.CHARGED_CURRENTS.getSerializedName(), "Charged Currents");
        builder.add("beecraft.weather." + Weather.RAIN.getSerializedName(), "Rain");
        builder.add("beecraft.weather." + Weather.BREEZE.getSerializedName(), "Breeze");

        for (int i = 11; i <= 100; i++) builder.add("enchantment.level." + i, RomanNumber.toRoman(i));
    }

    public static String enchantment(ResourceKey<Enchantment> key) {
        Identifier identifier = key.identifier();
        return "enchantment." + identifier.getNamespace() + "." + identifier.getPath();
    }

    public static String runeType(RuneType type) {
        return "runetype.beecraft." + type.getSerializedName() + ".name";
    }

    public static String moleType(MoleType moleType) {
        return "beecraft.mole." + moleType.getSerializedName();
    }
}
