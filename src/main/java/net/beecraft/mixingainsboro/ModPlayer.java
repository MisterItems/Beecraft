package net.beecraft.mixingainsboro;

import net.beecraft.ability.BeecraftAbilityType;
import net.beecraft.command.TradeCommand;
import net.beecraft.entity.EntityParaphernalia;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.menu.TradeData;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public interface ModPlayer {
    SimpleContainer beecraft$getBees();

    void beecraft$setBees(SimpleContainer bees);

    boolean[] beecraft$getSlots();

    void beecraft$setSlots(boolean[] slots);

    long beecraft$getHoney();

    void beecraft$setHoney(long slots);

    void beecraft$respawnBees();

    void beecraft$removeBees();

    List<EntityDataAccessor<?>> beecraft$getPersistentEntityData();

    EntityParaphernalia beecraft$getParaphernalia();

    ItemStack beecraft$getParaphernalia(ParaphernaliaSlot slot);

    void beecraft$setParaphernalia(ParaphernaliaSlot slot, ItemStack itemStack);

    void beecraft$setTickingTradeData(@Nullable TradeData tradeData);

    @Nullable
    TradeCommand.PendingTrade beecraft$getSentTrade();

    void beecraft$setSentTrade(@Nullable TradeCommand.PendingTrade sentTrade);

    void beecraft$addToGunpowderfulCounter(int ticks);

    void beecraft$addToRepeaterCounter();

    void beecraft$addToCoagulatedCounter();

    void beecraft$useAbility(BeecraftAbilityType<?> abilityType);

    void beecraft$setPollenRemainder(int remainder);

    int beecraft$getPollenRemainder();

    void beecraft$setMix(ItemStack mix);

    ItemStack beecraft$getMix();

    void beecraft$setNextMixTime(long timestamp);

    long beecraft$getNextMixTime();
}
