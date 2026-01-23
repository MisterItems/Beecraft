package net.beecraft.client.data;

import net.beecraft.Beecraft;
import net.beecraft.block.*;
import net.beecraft.block.custom.*;
import net.beecraft.client.renderer.honeyconverter.HoneyConverterSpecialRenderer;
import net.beecraft.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.ItemBlockState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.Half;

import java.util.ArrayList;
import java.util.List;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        createPollen(generator);
        createSlimeLayer(generator);
        createRedstoneLayer(generator);
        createAtomicLayer(generator);
        createSeedling(generator);
        createToken(generator);

        generator.createAirLikeBlock(ModBlocks.BEE_FORCE_FIELD, ModItems.BEE_FORCE_FIELD);
        generator.createAirLikeBlock(ModBlocks.TOOL_FORCE_FIELD, ModItems.TOOL_FORCE_FIELD);

        createHoneyConverter(generator, ModBlocks.HONEY_CONVERTER, TextureMapping.getBlockTexture(Blocks.BEE_NEST, "_side"));
        createHoneyAtm(generator, ModBlocks.HONEY_ATM, Blocks.QUARTZ_BRICKS);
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
        generator.generateFlatItem(ModItems.POLLEN_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SUPER_POLLEN_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MULTI_PURPOSE_COMPRESSOR, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ALL_PURPOSE_COMPRESSOR, ModelTemplates.FLAT_ITEM);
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

        generator.generateFlatItem(ModItems.WEST_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WEST_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.WEST_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.ULTIMATE_TALISMAN_MKINF, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.COLLECTION_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COLLECTION_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COLLECTION_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MAD_SCIENTIST_TALISMAN_MK1, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MAD_SCIENTIST_TALISMAN_MK2, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.MAD_SCIENTIST_TALISMAN_MK3, ModelTemplates.FLAT_ITEM);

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

        generator.generateFlatItem(ModItems.CONDENSED_FIFTY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_ONE_THOUSAND, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_FIFTY_THOUSAND, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_ONE_MILLION, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.CONDENSED_FIFTY_MILLION, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.WARP_WAND, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SMALL_DIAMOND_KEY, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.LARGE_DIAMOND_KEY, ModelTemplates.FLAT_ITEM);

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

        generator.generateFlatItem(ModItems.SCULK_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BOTE_BLOOST_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.POWER_ROD_BEE_ICON, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.QUASAR_BEE_ICON, ModelTemplates.FLAT_ITEM);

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
        generator.generateFlatItem(ModItems.SLIME_WAD, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.POMEGRANATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PAPAYA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DRAGONFRUIT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.STARFRUIT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAMBUTAN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DURIAN, ModelTemplates.FLAT_ITEM);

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
        generator.generateFlatItem(ModItems.UNUSUALLY_LARGE_SLIME_CHUNK, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.POMEGRANATE_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PAPAYA_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DRAGONFRUIT_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.STARFRUIT_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAMBUTAN_JAM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DURIAN_JAM, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.WHITE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.YELLOW_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GREEN_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PINK_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PURPLE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.BLUE_POWDER, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.RAINBOW_SMOOTHIE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.EVIL_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.SUPER_EVIL_MIX, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DASTARDLY_DAIQUIRI, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COCA_COLA, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PEPSI, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.VIAL_OF_UNSTABLE_SLIME, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.ZENITH_MIX, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.MAGIC_SPROUT, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.REDSTONE_DOOHICKEY, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.EXPLOSCYTHE, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.COAGO_BALLER, ModelTemplates.FLAT_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.OOZED_OUT_COAGO_BALLER, ModModelTemplates.LARGE_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.EXPLOSCYTHE_EX, ModModelTemplates.LARGE_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.REDSTONE_THINGAMAJIG, ModModelTemplates.LARGE_HANDHELD_ITEM);

        generator.generateFlatItem(ModItems.POLLEN_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_HONEY_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HONEY_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(ModItems.PRISMATIC_WAX_CHARM, ModelTemplates.FLAT_HANDHELD_ITEM);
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
                MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(HoneyATMBlock.HALF)
                        .generate((half) -> {
                            Identifier resourceLocation = switch (half) {
                                case BOTTOM -> {
                                    TextureMapping textureMapping = new TextureMapping().put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(block, "_tap")).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particle));
                                    yield ModModelTemplates.HONEY_ATM_TAP.createWithSuffix(block, "_tap", textureMapping, generator.modelOutput);
                                }
                                case TOP -> {
                                    TextureMapping textureMapping = new TextureMapping().put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(block, "_slot")).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particle));
                                    yield ModModelTemplates.HONEY_ATM_SLOT.createWithSuffix(block, "_slot", textureMapping, generator.modelOutput);
                                }
                            };
                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        createHoneyAtmItem(generator);
    }

    private void createHoneyAtmItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.HONEY_ATM, "_tap"));
        List<SelectItemModel.SwitchCase<String>> typeSwitch = new ArrayList<>();
        for (Half half : HoneyATMBlock.HALF.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(ModBlocks.HONEY_ATM, "_" + switch (half) {
                        case BOTTOM -> "tap";
                        case TOP -> "slot";
                    })
            );
            typeSwitch.add(new SelectItemModel.SwitchCase<>(List.of(HoneyATMBlock.HALF.getName(half)), unbaked));
        }
        generator.itemModelOutput.accept(ModItems.HONEY_ATM, ItemModelUtils.select(new ItemBlockState(HoneyATMBlock.HALF.getName()), defaultModel, typeSwitch));
    }

    private void createPollen(BlockModelGenerators generator) {
        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.POLLEN).with(PropertyDispatch.initial(PollenBlock.TYPE, PollenBlock.COUNT, PollenBlock.HEIGHT)
                        .generate((type, count, height) -> {
                            TextureMapping textureMapping = new TextureMapping()
                                    .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.POLLEN, "_" + type.getSerializedName() + "_" + count))
                                    .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.POLLEN, "_side"));
                            Identifier resourceLocation = ModModelTemplates.POLLEN_TEMPLATES[height - 1].createWithSuffix(ModBlocks.POLLEN, "_" + type.getSerializedName() + "_" + count + "_" + height, textureMapping, generator.modelOutput);
                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ));
        createPollenItem(generator);
    }

    private void createPollenItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.POLLEN, "_" + PollenType.WHITE.getSerializedName() + "_1_1"));
        ArrayList<SelectItemModel.SwitchCase<String>> list = new ArrayList<>();
        for (PollenType type : PollenBlock.TYPE.getPossibleValues()) {
            List<SelectItemModel.SwitchCase<String>> countSwitch = new ArrayList<>();
            for (Integer count : PollenBlock.COUNT.getPossibleValues()) {
                ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                        ModelLocationUtils.getModelLocation(ModBlocks.POLLEN, "_" + type.getSerializedName() + "_" + count + "_1")
                );
                countSwitch.add(new SelectItemModel.SwitchCase<>(List.of(PollenBlock.COUNT.getName(count)), unbaked));
            }
            list.add(
                    new SelectItemModel.SwitchCase<>(
                            List.of(PollenBlock.TYPE.getName(type)),
                            ItemModelUtils.select(new ItemBlockState(PollenBlock.COUNT.getName()), defaultModel, countSwitch)
                    )
            );
        }
        generator.itemModelOutput.accept(ModItems.POLLEN_BLOCK, ItemModelUtils.select(new ItemBlockState(PollenBlock.TYPE.getName()), defaultModel, list));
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
                MultiVariantGenerator.dispatch(ModBlocks.REDSTONE_LAYER).with(PropertyDispatch.initial(RedstoneLayerBlock.TYPE)
                        .generate((type) -> {
                            TextureMapping textureMapping = TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.REDSTONE_LAYER, "_" + type.getSerializedName()));
                            Identifier resourceLocation = ModModelTemplates.REDSTONE_LAYER.createWithSuffix(ModBlocks.REDSTONE_LAYER, "_" + type.getSerializedName(), textureMapping, generator.modelOutput);
                            return BlockModelGenerators.plainVariant(resourceLocation);
                        })
                ));
        createRedstoneLayerItem(generator);
    }

    private void createRedstoneLayerItem(BlockModelGenerators generator) {
        ItemModel.Unbaked defaultModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ModBlocks.REDSTONE_LAYER, "_" + RedstoneType.REDSTONE.getSerializedName()));
        List<SelectItemModel.SwitchCase<String>> typeSwitch = new ArrayList<>();
        for (RedstoneType type : RedstoneLayerBlock.TYPE.getPossibleValues()) {
            ItemModel.Unbaked unbaked = ItemModelUtils.plainModel(
                    ModelLocationUtils.getModelLocation(ModBlocks.REDSTONE_LAYER, "_" + type.getSerializedName())
            );
            typeSwitch.add(new SelectItemModel.SwitchCase<>(List.of(RedstoneLayerBlock.TYPE.getName(type)), unbaked));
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
}
