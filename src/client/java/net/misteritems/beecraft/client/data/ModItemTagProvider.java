package net.misteritems.beecraft.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.misteritems.beecraft.item.ModItems;
import net.misteritems.beecraft.tag.ModItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, ModBlockTagProvider blockTagProvider) {
        super(output, registriesFuture, blockTagProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        getOrCreateTagBuilder(ModItemTags.UNDROPPABLE)
                .add(Items.PAPER)
                .add(Items.WRITTEN_BOOK)
                .add(Items.STONE_PICKAXE)
                .add(ModItems.WARP_WAND)
                .add(ModItems.MAD_SCIENTIST_TALISMAN_MK1)
                .add(ModItems.MAD_SCIENTIST_TALISMAN_MK2)
                .add(ModItems.MAD_SCIENTIST_TALISMAN_MK3)
                .add(ModItems.COLLECTION_TALISMAN_MK1)
                .add(ModItems.COLLECTION_TALISMAN_MK2)
                .add(ModItems.COLLECTION_TALISMAN_MK3)
                .add(ModItems.WEST_TALISMAN_MK1)
                .add(ModItems.WEST_TALISMAN_MK2)
                .add(ModItems.WEST_TALISMAN_MK3)
                .add(ModItems.STRENGTH_TALISMAN)
                .add(ModItems.ULTIMATE_TALISMAN_MKINF)
        ;
    }
}
