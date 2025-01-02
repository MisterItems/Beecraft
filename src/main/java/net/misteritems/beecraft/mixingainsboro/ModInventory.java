package net.misteritems.beecraft.mixingainsboro;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public interface ModInventory {
    NonNullList<ItemStack> beecraft$getParaphernalia();

    int beecraft$getParaphernaliaStart();
}
