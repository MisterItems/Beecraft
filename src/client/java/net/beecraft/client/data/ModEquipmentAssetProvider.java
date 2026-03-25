package net.beecraft.client.data;

import net.beecraft.Beecraft;
import net.beecraft.item.ModEquipmentAssets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

@Environment(EnvType.CLIENT)
public class ModEquipmentAssetProvider extends EquipmentAssetProvider {
    public ModEquipmentAssetProvider(PackOutput packOutput) {
        super(packOutput);
    }

    private static void bootstrap(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> biConsumer) {
        biConsumer.accept(ModEquipmentAssets.POLLEN, onlyHumanoid("pollen"));
        biConsumer.accept(ModEquipmentAssets.GOLDEN_HONEY, onlyHumanoid("golden_honey"));
        biConsumer.accept(ModEquipmentAssets.PLATINUM_HONEY, onlyHumanoid("platinum_honey"));
        biConsumer.accept(ModEquipmentAssets.PRISMATIC_WAX, onlyHumanoid("prismatic_wax"));
        biConsumer.accept(ModEquipmentAssets.CELESTIAL_NECTARITE, onlyHumanoid("celestial_nectarite"));

        biConsumer.accept(ModEquipmentAssets.POLLEN_BELT, paraphernalia("pollen_belt"));
        biConsumer.accept(ModEquipmentAssets.POLLEN_GLOVES, paraphernalia("pollen_gloves"));

        biConsumer.accept(ModEquipmentAssets.GOLDEN_HONEY_BELT, paraphernalia("golden_honey_belt"));
        biConsumer.accept(ModEquipmentAssets.GOLDEN_HONEY_GLOVES, paraphernalia("golden_honey_gloves"));

        biConsumer.accept(ModEquipmentAssets.PLATINUM_HONEY_BELT, paraphernalia("platinum_honey_belt"));
        biConsumer.accept(ModEquipmentAssets.PLATINUM_HONEY_GLOVES, paraphernalia("platinum_honey_gloves"));

        biConsumer.accept(ModEquipmentAssets.PRISMATIC_WAX_BELT, paraphernalia("prismatic_wax_belt"));
        biConsumer.accept(ModEquipmentAssets.PRISMATIC_WAX_GLOVES, paraphernalia("prismatic_wax_gloves"));

        biConsumer.accept(ModEquipmentAssets.INCENDIARY_BOMBSHELL_BELT, paraphernalia("incendiary_bombshell_belt"));
        biConsumer.accept(ModEquipmentAssets.SLIMEGROWTH_SLUDGEBELT, paraphernalia("slimegrowth_sludgebelt"));
        biConsumer.accept(ModEquipmentAssets.VOLTAIC_ELECTRIBELT, paraphernalia("voltaic_electribelt"));
    }

    private static EquipmentClientInfo paraphernalia(String string) {
        return EquipmentClientInfo.builder().addMainHumanoidLayer(Beecraft.id(string), false).build();
    }

    private static EquipmentClientInfo onlyHumanoid(String string) {
        return EquipmentClientInfo.builder().addHumanoidLayers(Beecraft.id(string)).build();
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        Map<ResourceKey<EquipmentAsset>, EquipmentClientInfo> map = new HashMap<>();
        bootstrap((resourceKey, equipmentClientInfo) -> {
            if (map.putIfAbsent(resourceKey, equipmentClientInfo) != null)
                throw new IllegalStateException("Tried to register equipment asset twice for id: " + resourceKey);
        });
        return DataProvider.saveAll(output, EquipmentClientInfo.CODEC, pathProvider::json, map);
    }

    @Override
    public String getName() {
        return "Beecraft Equipment Asset Definitions";
    }
}
