package net.beecraft.menu;

import it.unimi.dsi.fastutil.Hash;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenCustomHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.block.ModBlocks;
import net.beecraft.crafting.BlenderIngredient;
import net.beecraft.crafting.BlenderRecipe;
import net.beecraft.crafting.BlenderRecipes;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.OptionalInt;
import java.util.function.Predicate;

public class BlenderMenu extends AbstractContainerMenu {
    public final Player player;
    public final Level level;
    protected final CraftingContainer craftSlots;
    protected final ResultContainer resultSlots = new ResultContainer();
    private final ContainerLevelAccess access;

    public BlenderMenu(int i, Inventory inventory) {
        this(i, inventory, ContainerLevelAccess.NULL);
    }

    public BlenderMenu(int i, Inventory inventory, ContainerLevelAccess access) {
        super(ModMenuType.BLENDER, i);
        this.player = inventory.player;
        this.level = player.level();
        this.access = access;

        int width = 3;

        this.craftSlots = new TransientCraftingContainer(this, width, 2);

        addResultSlot(player, 124, 31);

        for (int y = 0; y < 2; y++)
            for (int x = 0; x < width; x++)
                addSlot(new Slot(craftSlots, x + (width * y), 26 + (x * 18), 21 + (y * 18)));

        addStandardInventorySlots(player.getInventory(), 8, 75);
    }

    protected void addResultSlot(Player player, int x, int y) {
        addSlot(new ResultSlot(player, craftSlots, resultSlots, 0, x, y) {
            @Override
            public void onTake(Player player, ItemStack stack) {
                Level level = player.level();
                if (level.isClientSide()) return;

                Registry<BlenderRecipe> recipes = level.registryAccess().lookupOrThrow(BlenderRecipes.REGISTRY_KEY);

                BlenderRecipe recipe = getBlenderRecipe(recipes, craftSlots.getItems());
                if (recipe == null) return;

                for (BlenderIngredient ingredient : recipe.ingredients()) {
                    Holder<Item> value = ingredient.value();
                    int remaining = ingredient.count();
                    Predicate<ItemStack> predicate = ingredient.predicate();

                    for (int i = 0; i < craftSlots.getContainerSize() && remaining > 0; i++) {
                        ItemStack input = craftSlots.getItem(i);
                        if (input.isEmpty() || !input.is(value) || (predicate != null && !predicate.test(input))) continue;

                        int toRemove = Math.min(remaining, input.getCount());
                        craftSlots.removeItem(i, toRemove);
                        remaining -= toRemove;
                    }
                }
                if (player instanceof ServerPlayer serverPlayer) {
                    ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.GRINDSTONE_USE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1, level.random.nextLong());
                    serverPlayer.connection.send(soundPacket);
                    ClientboundSoundPacket soundPacket2 = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREWING_STAND_BREW), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1, level.random.nextLong());
                    serverPlayer.connection.send(soundPacket2);
                }
            }
        });
    }

    protected static void slotChangedCraftingGrid(
            AbstractContainerMenu menu,
            ServerLevel level,
            Player player,
            CraftingContainer craftSlots,
            ResultContainer resultSlots
    ) {
        ServerPlayer serverPlayer = (ServerPlayer) player;
        ItemStack itemStack = ItemStack.EMPTY;

        Registry<BlenderRecipe> recipes = level.registryAccess().lookupOrThrow(BlenderRecipes.REGISTRY_KEY);

        BlenderRecipe matchingRecipe = getBlenderRecipe(recipes, craftSlots.getItems());

        if (matchingRecipe != null) itemStack = matchingRecipe.result().get();

        resultSlots.setItem(0, itemStack);
        menu.setRemoteSlot(0, itemStack);
        serverPlayer.connection.send(new ClientboundContainerSetSlotPacket(menu.containerId, menu.incrementStateId(), 0, itemStack));
    }

    public static @Nullable BlenderRecipe getBlenderRecipe(Registry<BlenderRecipe> recipes, List<ItemStack> items) {
        Object2ObjectOpenHashMap<Holder<Item>, Object2IntOpenCustomHashMap<ItemStack>> ingredientMap = new Object2ObjectOpenHashMap<Holder<Item>, Object2IntOpenCustomHashMap<ItemStack>>();
        Hash.Strategy<ItemStack> stackHashStrategy = new Hash.Strategy<>() {
            @Override
            public int hashCode(ItemStack itemStack) {
                return ItemStack.hashItemAndComponents(itemStack);
            }

            @Override
            public boolean equals(@Nullable ItemStack a, @Nullable ItemStack b) {
                return a == b || (a != null && b != null && ItemStack.isSameItemSameComponents(a, b));
            }
        };
        for (ItemStack stack : items) {
            if (stack.isEmpty()) continue;
            Holder<Item> holder = stack.getItem().builtInRegistryHolder();
            Object2IntOpenCustomHashMap<ItemStack> specificMap = ingredientMap.computeIfAbsent(holder, h -> new Object2IntOpenCustomHashMap<>(stackHashStrategy));
            specificMap.addTo(stack, stack.getCount());
//            ingredientMap.addTo(stack, stack.getCount());
        }
        recipeLoop:
        for (BlenderRecipe recipe : recipes) {
            if (ingredientMap.size() != recipe.ingredients().size()) continue;
            for (BlenderIngredient ingredient : recipe.ingredients()) {
                Holder<Item> item = ingredient.value();
                int requiredCount = ingredient.count();
                Predicate<ItemStack> predicate = ingredient.predicate();
                Object2IntOpenCustomHashMap<ItemStack> specificMap = ingredientMap.get(item);
                if (specificMap == null) continue recipeLoop;
                int count = 0;
                if (predicate != null)
                    for (Object2IntMap.Entry<ItemStack> entry : specificMap.object2IntEntrySet()) {
                        ItemStack stack = entry.getKey();
                        if (predicate.test(stack)) {
                            count = entry.getIntValue();
                            break;
                        }
                    }
                else {
                    OptionalInt optional = specificMap.values().intStream().findAny();
                    if (optional.isEmpty()) continue recipeLoop;
                    count = optional.getAsInt();
                }
                if (count < requiredCount) continue recipeLoop;
            }
            return recipe;
        }
        return null;
    }

    @Override
    public void slotsChanged(Container container) {
        access.execute((level, blockPos) -> {
            if (level instanceof ServerLevel serverLevel)
                slotChangedCraftingGrid(this, serverLevel, player, craftSlots, resultSlots);
        });
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.BLENDER);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            if (index == 0) {
                itemStack2.getItem().onCraftedBy(itemStack2, player);
                if (!moveItemStackTo(itemStack2, 7, 43, true))
                    return ItemStack.EMPTY;

                slot.onQuickCraft(itemStack2, itemStack);
            } else if (index >= 7 && index < 43) {
                if (!moveItemStackTo(itemStack2, 1, 7, false)) {
                    if (index < 37) {
                        if (!moveItemStackTo(itemStack2, 34, 43, false))
                            return ItemStack.EMPTY;
                    } else if (!moveItemStackTo(itemStack2, 7, 34, false))
                        return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(itemStack2, 7, 43, false))
                return ItemStack.EMPTY;


            if (itemStack2.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
            else slot.setChanged();

            if (itemStack2.getCount() == itemStack.getCount()) return ItemStack.EMPTY;

            slot.onTake(player, itemStack2);
            if (index == 0) player.drop(itemStack2, false);
        }
        return itemStack;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        access.execute((level, blockPos) -> clearContainer(player, craftSlots));
    }
}
