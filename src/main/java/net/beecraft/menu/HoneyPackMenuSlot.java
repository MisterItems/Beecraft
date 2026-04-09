package net.beecraft.menu;

import net.beecraft.entity.BeeType;
import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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
            Optional<BeeType> type;
            if (stack.is(ModItems.ROYAL_JELLY)) {
                type = BeeType.royalJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.MAJESTIC_JELLY)) {
                type = BeeType.majesticJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.SACRILEGIOUS_JELLY)) {
                type = BeeType.sacriligiousJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.BLASPHEMOUS_JELLY)) {
                type = BeeType.blasphemousJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.EVENTS_JELLY)) {
                type = BeeType.eventJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.EVOLVED_JELLY)) {
                type = BeeType.evolvedJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.MUTATED_JELLY)) {
                type = BeeType.mutatedJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.TRANSMOGRIFIED_JELLY)) {
                type = BeeType.transmogrifiedJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            } else if (stack.is(ModItems.PHANTASMAGORIC_JELLY)) {
                type = BeeType.abstractJellyRNG.getRandom(menu.player.level().random);
                if (type.isPresent()) {
                    stack = type.get().icon.get();
                    bees.setItem(beeSlot, stack);
                }
            }
            ((ModPlayer) menu.player).beecraft$setBees(bees);
            ((ModPlayer) menu.player).beecraft$respawnBees();
        }
        super.set(stack);
    }
}
