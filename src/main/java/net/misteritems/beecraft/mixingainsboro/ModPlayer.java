package net.misteritems.beecraft.mixingainsboro;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.command.TradeCommand;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.menu.TradeData;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public interface ModPlayer {
    SimpleContainer beecraft$getBees();

    void beecraft$setBees(SimpleContainer bees);

    boolean[] beecraft$getSlots();

    void beecraft$setSlots(boolean[] slots);

    void beecraft$respawnBees();

    void beecraft$removeBees();

    List<EntityDataAccessor<?>> beecraft$getPersistentEntityData();

    ItemStack beecraft$getParaphernalia(ParaphernaliaSlot slot);

    void beecraft$setParaphernalia(ParaphernaliaSlot slot, ItemStack itemStack);

    void beecraft$setTickingTradeData(TradeData tradeData);

    @Nullable
    TradeCommand.PendingTrade beecraft$getSentTrade();

    void beecraft$setSentTrade(TradeCommand.PendingTrade sentTrade);
}
