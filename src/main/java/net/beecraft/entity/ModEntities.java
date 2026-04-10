package net.beecraft.entity;

import net.beecraft.Beecraft;
import net.beecraft.entity.custom.BeecraftBee;
import net.beecraft.entity.custom.CelestialRift;
import net.beecraft.entity.custom.Sprout;
import net.beecraft.entity.custom.mole.Mole;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<BeecraftBee> BEE = register(
            "bee", EntityType.Builder.<BeecraftBee>of(BeecraftBee::new, MobCategory.CREATURE).sized(0.0F, 0.0F).eyeHeight(0.3F).clientTrackingRange(8).noSave().noLootTable()
    );

    public static final EntityType<Sprout> SPROUT = register(
            "sprout", EntityType.Builder.<Sprout>of(Sprout::new, MobCategory.MISC).sized(0.0F, 0.0F).clientTrackingRange(10).noLootTable()
    );

    public static final EntityType<Mole> MOLE = register(
            "mole", EntityType.Builder.<Mole>of(Mole::new, MobCategory.CREATURE).sized(0.625F, 0.625F).eyeHeight(0.3F).clientTrackingRange(8).noLootTable()
    );

    public static final EntityType<CelestialRift> CELESTIAL_RIFT = register(
            "celestial_rift", EntityType.Builder.<CelestialRift>of(CelestialRift::new, MobCategory.CREATURE).sized(0.0F, 0.0F).clientTrackingRange(4).noLootTable()
    );

    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> resourceKey, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, resourceKey, builder.build(resourceKey));
    }

    private static ResourceKey<EntityType<?>> entityId(String string) {
        return ResourceKey.create(Registries.ENTITY_TYPE, Beecraft.id(string));
    }

    private static <T extends Entity> EntityType<T> register(String string, EntityType.Builder<T> builder) {
        return register(entityId(string), builder);
    }

    public static void init() {
    }
}
