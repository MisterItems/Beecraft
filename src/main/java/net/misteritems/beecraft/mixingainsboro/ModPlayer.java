package net.misteritems.beecraft.mixingainsboro;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.SimpleContainer;

import java.util.List;

public interface ModPlayer {
    SimpleContainer beecraft$getBees();

    void beecraft$setBees(SimpleContainer bees);

    boolean[] beecraft$getSlots();

    void beecraft$setSlots(boolean[] slots);

    void beecraft$respawnBees();

    void beecraft$removeBees();

    List<EntityDataAccessor<?>> beecraft$getPersistentEntityData();
}
