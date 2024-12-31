package net.misteritems.beecraft.mixin;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.misteritems.beecraft.damagetype.ModDamageTypes;
import net.misteritems.beecraft.mixingainsboro.ModDamageSources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DamageSources.class)
public abstract class DamageSourcesMixin implements ModDamageSources {
    @Shadow
    public abstract DamageSource source(ResourceKey<DamageType> damageTypeKey);

    @Unique
    private DamageSource reallyDrankIt;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void inject_init(RegistryAccess registry, CallbackInfo ci) {
        reallyDrankIt = source(ModDamageTypes.REALLY_DRANK_IT);
    }

    @Override
    public DamageSource beecraft$reallyDrankIt() {
        return reallyDrankIt;
    }
}
