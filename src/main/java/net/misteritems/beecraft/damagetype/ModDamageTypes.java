package net.misteritems.beecraft.damagetype;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import net.misteritems.beecraft.Beecraft;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> REALLY_DRANK_IT = createKey("really_drank_it");

    public static void bootstrap(BootstrapContext<DamageType> context) {
        context.register(REALLY_DRANK_IT, new DamageType("reallyDrankIt", Float.MAX_VALUE));
    }

    public static ResourceKey<DamageType> createKey(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name));
    }
}
