package net.misteritems.beecraft.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.misteritems.beecraft.Beecraft;

public class ModSounds {
    public static final SoundEvent EXPLOSCYTHE_USE = register("item.exploscythe.use");
    public static final SoundEvent EXPLOSCYTHE_EX_USE = register("item.exploscythe_ex.use");
    public static final SoundEvent REDSTONE_DOOHICKEY_USE = register("item.redstone_doohickey.use");

    private static Holder<SoundEvent> register(ResourceLocation name, ResourceLocation location, float range) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createFixedRangeEvent(location, range));
    }

    private static SoundEvent register(String name) {
        return register(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name));
    }

    private static SoundEvent register(ResourceLocation name) {
        return register(name, name);
    }

    private static Holder.Reference<SoundEvent> registerForHolder(String name) {
        return registerForHolder(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, name));
    }

    private static Holder.Reference<SoundEvent> registerForHolder(ResourceLocation name) {
        return registerForHolder(name, name);
    }

    private static SoundEvent register(ResourceLocation name, ResourceLocation location) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createVariableRangeEvent(location));
    }

    private static Holder.Reference<SoundEvent> registerForHolder(ResourceLocation name, ResourceLocation location) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createVariableRangeEvent(location));
    }

    public static void init() {
    }
}
