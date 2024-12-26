package net.misteritems.beecraft.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.block.PollenType;
import net.misteritems.beecraft.block.custom.PollenBlock;

public class ModCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> BEECRAFT_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "beecraft"));
    public static final CreativeModeTab BEECRAFT = register(BEECRAFT_KEY,
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.POLLEN_BLOCK))
                    .displayItems((parameters, output) -> {
                        for (PollenType type : PollenType.values())
                            for (int i = PollenBlock.COUNT.min; i <= PollenBlock.COUNT.max; i++)
                                output.accept(PollenBlock.itemStack(new ItemStack(ModItems.POLLEN_BLOCK), type, i));

                        output.accept(new ItemStack(ModItems.SLIME_LAYER));
                        output.accept(new ItemStack(ModItems.REDSTONE_LAYER));
                        output.accept(new ItemStack(ModItems.TOKEN));
                        output.accept(new ItemStack(ModItems.BEE_FORCE_FIELD));

                        output.accept(new ItemStack(ModItems.SCOOPER));
                        output.accept(new ItemStack(ModItems.RAKE));
                        output.accept(new ItemStack(ModItems.MAGNET));
                        output.accept(new ItemStack(ModItems.BROOM));
                        output.accept(new ItemStack(ModItems.SWORD_COLLECTOR));
                        output.accept(new ItemStack(ModItems.SHEARS_COLLECTOR));
                        output.accept(new ItemStack(ModItems.SCYTHE));
                        output.accept(new ItemStack(ModItems.LARGE_MALLET));
                        output.accept(new ItemStack(ModItems.HONEY_SCEPTRE));
                        output.accept(new ItemStack(ModItems.GOLDEN_SAW));
                        output.accept(new ItemStack(ModItems.FRYING_PAN));
                        output.accept(new ItemStack(ModItems.PLATINUM_SCEPTRE));
                        output.accept(new ItemStack(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER));
                        output.accept(new ItemStack(ModItems.REDSTONE_DOOHICKEY));
                        output.accept(new ItemStack(ModItems.EXPLOSCYTHE));
                        output.accept(new ItemStack(ModItems.COAGO_BALLER));

                        output.accept(new ItemStack(ModItems.POLLEN));
                        output.accept(new ItemStack(ModItems.COMPRESSED_POLLEN));
                        output.accept(new ItemStack(ModItems.SUPER_COMPRESSED_POLLEN));
                        output.accept(new ItemStack(ModItems.SUPER_DUPER_COMPRESSED_POLLEN));
                        output.accept(new ItemStack(ModItems.HONEY));
                        output.accept(new ItemStack(ModItems.SLIME_DROPS));
                        output.accept(new ItemStack(ModItems.ROYAL_JELLY));
                        output.accept(new ItemStack(ModItems.MAJESTIC_JELLY));
                        output.accept(new ItemStack(ModItems.SACRILEGIOUS_JELLY));
                        output.accept(new ItemStack(ModItems.BLASPHEMOUS_JELLY));
                        output.accept(new ItemStack(ModItems.EVENTS_JELLY));

                        output.accept(new ItemStack(ModItems.MARIO_TOKEN));

                        output.accept(new ItemStack(ModItems.MUTATED_SPIDER_EYE));
                        output.accept(new ItemStack(ModItems.LARGE_BONE));
                        output.accept(new ItemStack(ModItems.PUTRID_FLESH));
                        output.accept(new ItemStack(ModItems.WITHER_REMAINS));
                        output.accept(new ItemStack(ModItems.PLAGUED_SPIDER_EYE));
                        output.accept(new ItemStack(ModItems.PLATINUM_INGOT));
                        output.accept(new ItemStack(ModItems.FROZEN_FEMUR));

                        output.accept(new ItemStack(ModItems.SPROUT_MATTER));

                        output.accept(new ItemStack(ModItems.HONEY_PACK));
                        output.accept(new ItemStack(ModItems.HONEY_WORMHOLE));
                        output.accept(new ItemStack(ModItems.POLLEN_COMPRESSOR));
                        output.accept(new ItemStack(ModItems.SUPER_POLLEN_COMPRESSOR));
                        output.accept(new ItemStack(ModItems.SUPER_DUPER_POLLEN_COMPRESSOR));

                        output.accept(new ItemStack(ModItems.STRENGTH_TALISMAN));

                        output.accept(new ItemStack(ModItems.WELL_FED_TALISMAN_MK1));
                        output.accept(new ItemStack(ModItems.WELL_FED_TALISMAN_MK2));
                        output.accept(new ItemStack(ModItems.WELL_FED_TALISMAN_MK3));
                        output.accept(new ItemStack(ModItems.WELL_FED_TALISMAN_MK4));
                        output.accept(new ItemStack(ModItems.WELL_FED_TALISMAN_MK5));

                        output.accept(new ItemStack(ModItems.COLLECTION_TALISMAN_MK1));
                        output.accept(new ItemStack(ModItems.COLLECTION_TALISMAN_MK2));
                        output.accept(new ItemStack(ModItems.COLLECTION_TALISMAN_MK3));

                        output.accept(new ItemStack(ModItems.MAD_SCIENTIST_TALISMAN_MK1));
                        output.accept(new ItemStack(ModItems.MAD_SCIENTIST_TALISMAN_MK2));
                        output.accept(new ItemStack(ModItems.MAD_SCIENTIST_TALISMAN_MK3));

                        output.accept(new ItemStack(ModItems.CONDENSED_FIFTY));
                        output.accept(new ItemStack(ModItems.CONDENSED_ONE_THOUSAND));
                        output.accept(new ItemStack(ModItems.CONDENSED_FIFTY_THOUSAND));
                        output.accept(new ItemStack(ModItems.CONDENSED_ONE_MILLION));
                        output.accept(new ItemStack(ModItems.CONDENSED_FIFTY_MILLION));

                        output.accept(new ItemStack(ModItems.WARP_WAND));

                        output.accept(new ItemStack(ModItems.BEE_SLOT_1));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_2));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_3));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_4));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_5));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_6));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_7));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_8));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_9));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_10));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_11));
                        output.accept(new ItemStack(ModItems.BEE_SLOT_12));

                        output.accept(new ItemStack(ModItems.BEE_SLOT_13));

                        output.accept(new ItemStack(ModItems.OAK_APPLE));
                        output.accept(new ItemStack(ModItems.APRICOT));
                        output.accept(new ItemStack(ModItems.ELDERBERRIES));
                        output.accept(new ItemStack(ModItems.GRAPES));
                        output.accept(new ItemStack(ModItems.OLIVE));
                        output.accept(new ItemStack(ModItems.BANANA));
                        output.accept(new ItemStack(ModItems.FIG));
                        output.accept(new ItemStack(ModItems.CHERRIES));
                        output.accept(new ItemStack(ModItems.AVOCADO));
                        output.accept(new ItemStack(ModItems.RAISINS));
                        output.accept(new ItemStack(ModItems.SQUASH));
                        output.accept(new ItemStack(ModItems.GUAVA));
                        output.accept(new ItemStack(ModItems.MULTI_HYPHAE));
                        output.accept(new ItemStack(ModItems.PEAR));
                        output.accept(new ItemStack(ModItems.PLUM));
                        output.accept(new ItemStack(ModItems.BEANS));
                        output.accept(new ItemStack(ModItems.SLIME_WAD));

                        output.accept(new ItemStack(ModItems.OAK_APPLE_JAM));
                        output.accept(new ItemStack(ModItems.APRICOT_JAM));
                        output.accept(new ItemStack(ModItems.ELDERBERRY_JAM));
                        output.accept(new ItemStack(ModItems.GRAPE_JAM));
                        output.accept(new ItemStack(ModItems.OLIVE_JAM));
                        output.accept(new ItemStack(ModItems.BANANA_JAM));
                        output.accept(new ItemStack(ModItems.FIG_JAM));
                        output.accept(new ItemStack(ModItems.CHERRIES_JAM));
                        output.accept(new ItemStack(ModItems.AVOCADO_JAM));
                        output.accept(new ItemStack(ModItems.RAISIN_JAM));
                        output.accept(new ItemStack(ModItems.SQUASH_JAM));
                        output.accept(new ItemStack(ModItems.GUAVA_JAM));
                        output.accept(new ItemStack(ModItems.MULTI_HYPHAE_JAM));
                        output.accept(new ItemStack(ModItems.PEAR_JAM));
                        output.accept(new ItemStack(ModItems.PLUM_JAM));
                        output.accept(new ItemStack(ModItems.BEANS_JAM));
                        output.accept(new ItemStack(ModItems.UNUSUALLY_LARGE_SLIME_CHUNK));

                        output.accept(new ItemStack(ModItems.WHITE_POWDER));
                        output.accept(new ItemStack(ModItems.YELLOW_POWDER));
                        output.accept(new ItemStack(ModItems.GREEN_POWDER));
                        output.accept(new ItemStack(ModItems.PINK_POWDER));
                        output.accept(new ItemStack(ModItems.PURPLE_POWDER));
                        output.accept(new ItemStack(ModItems.BLUE_POWDER));
                        output.accept(new ItemStack(ModItems.RAINBOW_SMOOTHIE));
                        output.accept(new ItemStack(ModItems.EVIL_MIX));
                        output.accept(new ItemStack(ModItems.SUPER_EVIL_MIX));
                        output.accept(new ItemStack(ModItems.DASTARDLY_DAIQUIRI));
                        output.accept(new ItemStack(ModItems.COCA_COLA));
                        output.accept(new ItemStack(ModItems.PEPSI));

                        output.accept(new ItemStack(ModItems.POLLEN_HELMET));
                        output.accept(new ItemStack(ModItems.POLLEN_CHESTPLATE));
                        output.accept(new ItemStack(ModItems.POLLEN_LEGGINGS));
                        output.accept(new ItemStack(ModItems.POLLEN_BOOTS));
                        output.accept(new ItemStack(ModItems.GOLDEN_HONEY_HELMET));
                        output.accept(new ItemStack(ModItems.GOLDEN_HONEY_CHESTPLATE));
                        output.accept(new ItemStack(ModItems.GOLDEN_HONEY_LEGGINGS));
                        output.accept(new ItemStack(ModItems.GOLDEN_HONEY_BOOTS));
                        output.accept(new ItemStack(ModItems.PLATINUM_HONEY_HELMET));
                        output.accept(new ItemStack(ModItems.PLATINUM_HONEY_CHESTPLATE));
                        output.accept(new ItemStack(ModItems.PLATINUM_HONEY_LEGGINGS));
                        output.accept(new ItemStack(ModItems.PLATINUM_HONEY_BOOTS));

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