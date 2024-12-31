package net.misteritems.beecraft.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.misteritems.beecraft.damagetype.ModDamageTypes;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypeTagProvider extends FabricTagProvider<DamageType> {
    public ModDamageTypeTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.DAMAGE_TYPE, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        getOrCreateTagBuilder(DamageTypeTags.BYPASSES_ARMOR)
                .add(ModDamageTypes.REALLY_DRANK_IT)
        ;
        getOrCreateTagBuilder(DamageTypeTags.BYPASSES_INVULNERABILITY)
                .add(ModDamageTypes.REALLY_DRANK_IT)
        ;
        getOrCreateTagBuilder(DamageTypeTags.BYPASSES_RESISTANCE)
                .add(ModDamageTypes.REALLY_DRANK_IT)
        ;
        getOrCreateTagBuilder(DamageTypeTags.NO_KNOCKBACK)
                .add(ModDamageTypes.REALLY_DRANK_IT)
        ;
    }
}
