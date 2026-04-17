package net.beecraft.menu;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.beecraft.item.ModItems;
import net.beecraft.item.RuneEntry;
import net.beecraft.item.RuneType;
import net.beecraft.item.component.ModComponents;
import net.beecraft.tag.ModItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class RuneTableMenu extends AbstractContainerMenu {
    public final Player player;
    public final Level level;
    private final ContainerLevelAccess access;
    protected final CraftingContainer craftSlots;
    protected final ResultContainer resultSlots = new ResultContainer();
    protected final ResultContainer remainderSlots = new ResultContainer();

    public RuneTableMenu(int i, Inventory inventory) {
        this(i, inventory, ContainerLevelAccess.NULL);
    }

    public RuneTableMenu(int i, Inventory inventory, ContainerLevelAccess access) {
        super(ModMenuType.RUNETABLE, i);
        this.player = inventory.player;
        this.level = player.level();
        this.access = access;

        this.craftSlots = new TransientCraftingContainer(this, 1, 2);

        this.addSlot(new Slot(this.resultSlots, 0, 123, 19) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });
        this.addSlot(new Slot(this.remainderSlots, 0, 123, 64) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        this.addSlot(new Slot(this.craftSlots, 0, 65, 19));
        this.addSlot(new Slot(this.craftSlots, 1, 65, 64));

        this.addStandardInventorySlots(player.getInventory(), 8, 89);
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 0) {
            SlotAccess topSlot = craftSlots.getSlot(0);
            SlotAccess bottomSlot = craftSlots.getSlot(1);
            ItemStack collector = topSlot.get();
            ItemStack rune = bottomSlot.get();
            if (collector.is(ModItemTags.COLLECTOR_ITEM) && resultSlots.isEmpty()) {
                if (rune.is(ModItems.RUNE)) {
                    RuneEntry runeEntry = rune.get(ModComponents.RUNE_ENTRY);
                    if (runeEntry != null && !EnchantmentHelper.hasAnyEnchantments(collector)) {
                        RuneType type = runeEntry.type();
                        int tier = runeEntry.tier();

                        craftSlots.setItem(0, ItemStack.EMPTY);
                        craftSlots.setItem(1, ItemStack.EMPTY);

                        Registry<Enchantment> enchantments = player.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
                        collector.enchant(enchantments.getOrThrow(type.enchant), tier);
                        resultSlots.setItem(0, collector);

                        if (player instanceof ServerPlayer serverPlayer) {
                            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.ENCHANTMENT_TABLE_USE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1, level.random.nextLong());
                            serverPlayer.connection.send(soundPacket);
                        }
                    }
                } else {
                    craftSlots.setItem(0, ItemStack.EMPTY);
                    ItemStack remainder = null;
                    for (Object2IntMap.Entry<Holder<Enchantment>> entry : collector.getEnchantments().entrySet()) {
                        Optional<ResourceKey<Enchantment>> optionalKey = entry.getKey().unwrapKey();
                        if (optionalKey.isPresent()) {
                            RuneType runeType = RuneType.BY_ENCHANT.get(optionalKey.get());
                            if (runeType != null) {
                                remainder = new ItemStack(ModItems.RUNE);
                                remainder.set(ModComponents.RUNE_ENTRY, new RuneEntry(runeType, entry.getIntValue()));
                                break;
                            }
                        }
                    }
                    if (remainder != null) remainderSlots.setItem(0, remainder);
                    resultSlots.setItem(0, disenchant(collector));

                    if (player instanceof ServerPlayer serverPlayer) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.GRINDSTONE_USE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1, level.random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                    }
                }
            }
            return true;
        }

        return super.clickMenuButton(player, id);
    }

    private ItemStack disenchant(ItemStack item) {
        EnchantmentHelper.setEnchantments(item, ItemEnchantments.EMPTY);
        return item;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            if (index >= 0 && index <= 1) {
                itemStack2.getItem().onCraftedBy(itemStack2, player);
                if (!this.moveItemStackTo(itemStack2, 4, 39, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(itemStack2, itemStack);
            } else if (index >= 4 && index < 39) {
                if (!this.moveItemStackTo(itemStack2, 1, 4, false)) {
                    if (index < 30) {
                        if (!this.moveItemStackTo(itemStack2, 30, 39, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else if (!this.moveItemStackTo(itemStack2, 4, 30, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            } else if (!this.moveItemStackTo(itemStack2, 4, 39, false)) {
                return ItemStack.EMPTY;
            }

            if (itemStack2.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (itemStack2.getCount() == itemStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemStack2);
            if (index == 0) {
                player.drop(itemStack2, false);
            }
        }

        return itemStack;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (player instanceof ServerPlayer) {
            addOrDropBound(craftSlots, player);
            addOrDropBound(resultSlots, player);
            addOrDropBound(remainderSlots, player);
        }
    }

    public static void addOrDropBound(Container container, Player player) {
        if (player instanceof ServerPlayer) for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack itemStack = container.getItem(i);
            if (!player.addItem(itemStack)) {
                ItemEntity itemEntity = new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(), itemStack);
                itemEntity.setTarget(player.getUUID());
                itemEntity.setNoPickUpDelay();
                player.level().addFreshEntity(itemEntity);
            }
        }
    }
}
