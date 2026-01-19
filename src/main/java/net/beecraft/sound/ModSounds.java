package net.beecraft.sound;

import net.beecraft.Beecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent EXPLOSCYTHE_USE = register("item.exploscythe.use");
    public static final SoundEvent EXPLOSCYTHE_EX_USE = register("item.exploscythe_ex.use");
    public static final SoundEvent REDSTONE_DOOHICKEY_USE = register("item.redstone_doohickey.use");

    private static Holder<SoundEvent> register(Identifier name, Identifier location, float range) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createFixedRangeEvent(location, range));
    }

    private static SoundEvent register(String name) {
        return register(Beecraft.id(name));
    }

    private static SoundEvent register(Identifier name) {
        return register(name, name);
    }

    private static Holder.Reference<SoundEvent> registerForHolder(String name) {
        return registerForHolder(Beecraft.id(name));
    }

    private static Holder.Reference<SoundEvent> registerForHolder(Identifier name) {
        return registerForHolder(name, name);
    }

    private static SoundEvent register(Identifier name, Identifier location) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createVariableRangeEvent(location));
    }

    private static Holder.Reference<SoundEvent> registerForHolder(Identifier name, Identifier location) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createVariableRangeEvent(location));
    }

    public static void init() {
    }
}
