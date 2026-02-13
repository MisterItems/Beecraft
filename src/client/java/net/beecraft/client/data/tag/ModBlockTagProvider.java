package net.beecraft.client.data.tag;

import net.beecraft.block.ModBlocks;
import net.beecraft.tag.ModBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.POLLEN_SINGLE)
                .add(ModBlocks.POLLEN_DOUBLE)
                .add(ModBlocks.POLLEN_TRIPLE)
                .add(ModBlocks.POLLEN_QUADRUPLE)
                .add(ModBlocks.POLLEN_QUINTUPLE)
                .add(ModBlocks.SEEDLING)
        ;

        valueLookupBuilder(ModBlockTags.POLLEN_BLOCK)
                .add(ModBlocks.POLLEN_SINGLE)
                .add(ModBlocks.POLLEN_DOUBLE)
                .add(ModBlocks.POLLEN_TRIPLE)
                .add(ModBlocks.POLLEN_QUADRUPLE)
                .add(ModBlocks.POLLEN_QUINTUPLE)
        ;
    }
}
