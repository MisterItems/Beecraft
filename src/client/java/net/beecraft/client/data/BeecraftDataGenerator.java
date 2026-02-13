package net.beecraft.client.data;

import net.beecraft.client.data.tag.BeecraftingRecipeTagProvider;
import net.beecraft.client.data.tag.ModBlockTagProvider;
import net.beecraft.client.data.tag.ModDamageTypeTagProvider;
import net.beecraft.client.data.tag.ModItemTagProvider;
import net.beecraft.enchantment.ModEnchantments;
import net.beecraft.entity.ModDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class BeecraftDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(ModDynamicRegistryProvider::new);
        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBlockLootProvider::new);
        pack.addProvider(SproutLootProvider::new);
        ModBlockTagProvider blockTagProvider = pack.addProvider(ModBlockTagProvider::new);
        pack.addProvider((output, lookup) -> new ModItemTagProvider(output, lookup, blockTagProvider));
        pack.addProvider(ModDamageTypeTagProvider::new);
        pack.addProvider(BeecraftingRecipeTagProvider::new);
        pack.addProvider(ModEnchantmentTagProvider::new);
        pack.addProvider(ModLanguageProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<ModEquipmentAssetProvider>) ModEquipmentAssetProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder builder) {
        builder.add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrap);
        builder.add(Registries.ENCHANTMENT, ModEnchantments::bootstrap);
    }
}
