package net.beecraft.damagetype;

import net.beecraft.Beecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> REALLY_DRANK_IT = createKey("really_drank_it");

    public static void bootstrap(BootstrapContext<DamageType> context) {
        context.register(REALLY_DRANK_IT, new DamageType("reallyDrankIt", Float.MAX_VALUE));
    }

    public static ResourceKey<DamageType> createKey(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, Beecraft.id(name));
    }
}
