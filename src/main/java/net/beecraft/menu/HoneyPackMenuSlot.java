package net.beecraft.menu;

import com.google.common.collect.Lists;
import net.beecraft.entity.BeeType;
import net.beecraft.item.JellyBias;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public class HoneyPackMenuSlot extends Slot {
    private final HoneyPackMenu menu;
    public final int beeSlot;

    public HoneyPackMenuSlot(HoneyPackMenu menu, Container container, int i, int j, int k, int beeSlot) {
        super(container, i, j, k);
        this.menu = menu;
        this.beeSlot = beeSlot;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean mayPickup(Player player) {
        return false;
    }

    @Override
    public boolean mayPlace(ItemStack itemStack) {
        return this.menu.mayPlace(itemStack, index);
    }

    @Override
    public void set(ItemStack stack) {
        if (!menu.player.level().isClientSide()) {
            if (menu.player instanceof ServerPlayer serverPlayer) {
                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FIREWORK_ROCKET_BLAST), SoundSource.PLAYERS, menu.player.getX(), menu.player.getY(), menu.player.getZ(), 0.5F, (0.75F + (menu.player.level().random.nextFloat() / 2)), menu.player.level().random.nextLong());
                serverPlayer.connection.send(soundPacket);
            }
            SimpleContainer bees = ((ModPlayer) menu.player).beecraft$getBees();
            if (stack.is(ModItems.ROYAL_JELLY))
                stack = jellify(stack, BeeType.royalJellyRNG, bees);
            else if (stack.is(ModItems.MAJESTIC_JELLY))
                stack = jellify(stack, BeeType.majesticJellyRNG, bees);
            else if (stack.is(ModItems.SACRILEGIOUS_JELLY))
                stack = jellify(stack, BeeType.sacriligiousJellyRNG, bees);
            else if (stack.is(ModItems.BLASPHEMOUS_JELLY))
                stack = jellify(stack, BeeType.blasphemousJellyRNG, bees);
            else if (stack.is(ModItems.EVENTS_JELLY))
                stack = jellify(stack, BeeType.eventJellyRNG, bees);
            else if (stack.is(ModItems.EVOLVED_JELLY))
                stack = jellify(stack, BeeType.evolvedJellyRNG, bees);
            else if (stack.is(ModItems.MUTATED_JELLY))
                stack = jellify(stack, BeeType.mutatedJellyRNG, bees);

            ((ModPlayer) menu.player).beecraft$setBees(bees);
            ((ModPlayer) menu.player).beecraft$respawnBees();
        }
        super.set(stack);
    }

    private ItemStack jellify(ItemStack stack, WeightedList<BeeType> weightedList, SimpleContainer bees) {
        Optional<BeeType> type = getBiased(stack, weightedList);
        if (type.isPresent()) {
            stack = type.get().icon.get();
            bees.setItem(beeSlot, stack);
        }
        return stack;
    }

    private Optional<BeeType> getBiased(ItemStack stack, WeightedList<BeeType> weightedList) {
        Optional<BeeType> type;
        JellyBias jellyBias = stack.get(ModComponents.JELLY_BIAS);
        if (jellyBias != JellyBias.NONE) {
            weightedList = WeightedList.of(Lists.transform(weightedList.unwrap(), weighted -> {
                BeeType value = weighted.value();
                int weight = weighted.weight();
                return new Weighted<>(value, value.beeClass == jellyBias ? weight * 10 : weight);
            }));
        }
        type = weightedList.getRandom(menu.player.level().random);
        return type;
    }
}
