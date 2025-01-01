package net.misteritems.beecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.misteritems.beecraft.Beecraft;
import net.misteritems.beecraft.item.ModEquipmentAssets;
import org.jetbrains.annotations.NotNull;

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
        biConsumer.accept(ModEquipmentAssets.PLATINUM_HONEY, onlyHumanoid("ultimate"));

        biConsumer.accept(ModEquipmentAssets.FUNNY_BOINGLER, paraphernalia("funny_boingler"));
        biConsumer.accept(ModEquipmentAssets.GLEEBY_GLORBLER, paraphernalia("gleeby_glorbler"));
    }

    private static EquipmentClientInfo paraphernalia(String string) {
        return EquipmentClientInfo.builder().addMainHumanoidLayer(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, string), false).build();
    }

    private static EquipmentClientInfo onlyHumanoid(String string) {
        return EquipmentClientInfo.builder().addHumanoidLayers(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, string)).build();
    }

    @NotNull
    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        Map<ResourceKey<EquipmentAsset>, EquipmentClientInfo> map = new HashMap<>();
        bootstrap((resourceKey, equipmentClientInfo) -> {
            if (map.putIfAbsent(resourceKey, equipmentClientInfo) != null)
                throw new IllegalStateException("Tried to register equipment asset twice for id: " + resourceKey);
        });
        return DataProvider.saveAll(output, EquipmentClientInfo.CODEC, pathProvider::json, map);
    }

    @NotNull
    @Override
    public String getName() {
        return "Beecraft Equipment Asset Definitions";
    }
}
