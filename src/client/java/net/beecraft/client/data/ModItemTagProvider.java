package net.beecraft.client.data;

import net.beecraft.item.ModItems;
import net.beecraft.item.custom.CollectorItem;
import net.beecraft.item.custom.TalismanItem;
import net.beecraft.tag.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, ModBlockTagProvider blockTagProvider) {
        super(output, registriesFuture, blockTagProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        valueLookupBuilder(ModItemTags.UNDROPPABLE)
                .add(Items.PAPER)
                .add(Items.WRITTEN_BOOK)
                .add(Items.STONE_PICKAXE)
                .add(ModItems.WARP_WAND)
                .add(ModItems.SMALL_DIAMOND_KEY)
                .add(ModItems.LARGE_DIAMOND_KEY)
                .add(ModItems.SALTY_KEY)
                .add(ModItems.OBSIDIAN_KEY)
                .add(ModItems.HONEY_PACK)
        ;
        valueLookupBuilder(ModItemTags.TELEKINETIC)
                .addTag(ModItemTags.UNDROPPABLE)
                .add(ModItems.POLLEN)
                .add(ModItems.COMPRESSED_POLLEN)
                .add(ModItems.SUPER_COMPRESSED_POLLEN)
                .add(ModItems.SUPER_DUPER_COMPRESSED_POLLEN)
                .add(ModItems.GOD_POLLEN)
//                .add(ModItems.HONEY)
//                .add(ModItems.HONEY_JAR)
//                .add(ModItems.HONEY_CANISTER)
                .add(ModItems.SLIME_WAD)
                .add(ModItems.OAK_APPLE)
                .add(ModItems.APRICOT)
                .add(ModItems.ELDERBERRIES)
                .add(ModItems.GRAPES)
                .add(ModItems.OLIVE)
                .add(ModItems.FIG)
                .add(ModItems.BANANA)
                .add(ModItems.CHERRIES)
                .add(ModItems.AVOCADO)
                .add(ModItems.RAISINS)
                .add(ModItems.SQUASH)
                .add(ModItems.GUAVA)
                .add(ModItems.MULTI_HYPHAE)
                .add(ModItems.PEAR)
                .add(ModItems.PLUM)
                .add(ModItems.BEANS)
                .add(ModItems.PICKLE)
                .add(ModItems.AUBERGINE)

                .add(ModItems.POMEGRANATE)
                .add(ModItems.PAPAYA)
                .add(ModItems.DRAGONFRUIT)
                .add(ModItems.STARFRUIT)
                .add(ModItems.RAMBUTAN)
                .add(ModItems.DURIAN)
        ;
        TagAppender<Item, Item> soulbound = valueLookupBuilder(ModItemTags.SOULBOUND);
        soulbound
                .addTag(ModItemTags.UNDROPPABLE)
                .add(ModItems.STRENGTH_TALISMAN)
                .add(ModItems.WELL_FED_TALISMAN_MK1)
                .add(ModItems.WELL_FED_TALISMAN_MK2)
                .add(ModItems.WELL_FED_TALISMAN_MK3)
                .add(ModItems.WELL_FED_TALISMAN_MK4)
                .add(ModItems.WELL_FED_TALISMAN_MK5)
                .add(ModItems.IRISH_FAMINE_TALISMAN_OFF)
                .add(ModItems.IRISH_FAMINE_TALISMAN)
                .add(ModItems.IRISH_FAMINE_TALISMAN_ALL)
                .add(ModItems.WEST_TALISMAN_MK1)
                .add(ModItems.WEST_TALISMAN_MK2)
                .add(ModItems.WEST_TALISMAN_MK3)
                .add(ModItems.ULTIMATE_TALISMAN_MKINF)
                .add(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED)
                .add(ModItems.COLLECTION_TALISMAN_MK1)
                .add(ModItems.COLLECTION_TALISMAN_MK2)
                .add(ModItems.COLLECTION_TALISMAN_MK3)
                .add(ModItems.MAD_SCIENTIST_TALISMAN_MK1)
                .add(ModItems.MAD_SCIENTIST_TALISMAN_MK2)
                .add(ModItems.MAD_SCIENTIST_TALISMAN_MK3)
//                .add(ModItems.HONEY)
//                .add(ModItems.HONEY_JAR)
//                .add(ModItems.HONEY_CANISTER)
                .add(ModItems.HONEY_WORMHOLE)
                .add(ModItems.HONEY_PACK)
                .add(ModItems.POLLEN)
                .add(ModItems.COMPRESSED_POLLEN)
                .add(ModItems.SUPER_COMPRESSED_POLLEN)
                .add(ModItems.SUPER_DUPER_COMPRESSED_POLLEN)
                .add(ModItems.GOD_POLLEN)
                .add(ModItems.POLLEN_COMPRESSOR)
                .add(ModItems.SUPER_POLLEN_COMPRESSOR)
                .add(ModItems.MULTI_PURPOSE_COMPRESSOR)
                .add(ModItems.ALL_PURPOSE_COMPRESSOR)
                .add(ModItems.FRUIT_JAMMER)
                .add(ModItems.HONEY_CONDENSER)
                .add(ModItems.POLLEN_BOOTS)
                .add(ModItems.GOLDEN_HONEY_BOOTS)
                .add(ModItems.PLATINUM_HONEY_BOOTS)
                .add(ModItems.PRISMATIC_WAX_HELMET)
                .add(ModItems.PRISMATIC_WAX_CHESTPLATE)
                .add(ModItems.PRISMATIC_WAX_LEGGINGS)
                .add(ModItems.PRISMATIC_WAX_BOOTS)
                .add(ModItems.POLLEN_LEGGINGS)
                .add(ModItems.GOLDEN_HONEY_LEGGINGS)
                .add(ModItems.PLATINUM_HONEY_LEGGINGS)
                .add(ModItems.POLLEN_CHESTPLATE)
                .add(ModItems.GOLDEN_HONEY_CHESTPLATE)
                .add(ModItems.PLATINUM_HONEY_CHESTPLATE)
                .add(ModItems.POLLEN_HELMET)
                .add(ModItems.GOLDEN_HONEY_HELMET)
                .add(ModItems.PLATINUM_HONEY_HELMET)
                .add(ModItems.POLLEN_CHARM)
                .add(ModItems.GOLDEN_HONEY_CHARM)
                .add(ModItems.PLATINUM_HONEY_CHARM)
                .add(ModItems.PRISMATIC_WAX_CHARM)
                .add(ModItems.POLLEN_BELT)
                .add(ModItems.GOLDEN_HONEY_BELT)
                .add(ModItems.PLATINUM_HONEY_BELT)
                .add(ModItems.POLLEN_GLOVES)
                .add(ModItems.GOLDEN_HONEY_GLOVES)
                .add(ModItems.PLATINUM_HONEY_GLOVES)
                .add(ModItems.PRISMATIC_WAX_BELT)
                .add(ModItems.PRISMATIC_WAX_GLOVES)
                .add(ModItems.INCENDIARY_BOMBSHELL_BELT)
                .add(ModItems.SLIMEGROWTH_SLUDGEBELT)
                .add(ModItems.VOLTAIC_ELECTRIBELT)
                .add(ModItems.MARIO_TOKEN)
                .add(ModItems.CONDENSED_FIFTY)
                .add(ModItems.CONDENSED_ONE_THOUSAND)
                .add(ModItems.CONDENSED_FIFTY_THOUSAND)
                .add(ModItems.CONDENSED_ONE_MILLION)
                .add(ModItems.CONDENSED_FIFTY_MILLION)
        ;
        valueLookupBuilder(ModItemTags.AUTO_COMPACTING)
                .add(ModItems.TRAJECTORIAL_NEWTONS_SCOOPER)
                .add(ModItems.EXPLOSCYTHE)
                .add(ModItems.COAGO_BALLER)
                .add(ModItems.REDSTONE_DOOHICKEY)
                .add(ModItems.EXPLOSCYTHE_EX)
                .add(ModItems.OOZED_OUT_COAGO_BALLER)
                .add(ModItems.REDSTONE_THINGAMAJIG)
        ;
        valueLookupBuilder(ModItemTags.TRANSLUCENT_ARMOR)
                .add(ModItems.PRISMATIC_WAX_HELMET)
                .add(ModItems.PRISMATIC_WAX_CHESTPLATE)
                .add(ModItems.PRISMATIC_WAX_LEGGINGS)
                .add(ModItems.PRISMATIC_WAX_BOOTS)
        ;
        for (Item item : BuiltInRegistries.ITEM)
            if (item instanceof CollectorItem || item instanceof TalismanItem) soulbound.add(item);
    }
}
