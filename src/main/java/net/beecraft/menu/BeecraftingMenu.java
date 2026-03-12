package net.beecraft.menu;

import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.custom.BeecraftingTableBlockEntity;
import net.beecraft.crafting.BeecraftingIngredient;
import net.beecraft.crafting.BeecraftingPattern;
import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.util.SoundContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

public class BeecraftingMenu extends AbstractContainerMenu {
    public final int width;
    public final int height;
    public final CraftingContainer craftSlots;
    public final ResultContainer resultSlots = new ResultContainer();
    public final ContainerLevelAccess access;
    public final Player player;

    public BeecraftingMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, ContainerLevelAccess.NULL);
    }

    public BeecraftingMenu(int containerId, Inventory playerInventory, ContainerLevelAccess access) {
        super(ModMenuType.BEECRAFTING, containerId);
        this.width = 3;
        this.height = 3;
        this.craftSlots = new TransientCraftingContainer(this, width, height);
        this.access = access;
        this.player = playerInventory.player;
        this.addResultSlot(player, 124, 35);
        this.addCraftingGridSlots(30, 17);
        this.addStandardInventorySlots(playerInventory, 8, 84);
    }

    protected void addResultSlot(Player player, int x, int y) {
        addSlot(new ResultSlot(player, craftSlots, resultSlots, 0, x, y) {
            @Override
            public void onTake(Player player, ItemStack stack) {
                CraftingInput.Positioned positioned = craftSlots.asPositionedCraftInput();
                CraftingInput craftingInput = positioned.input();
                int left = positioned.left();
                int top = positioned.top();

                AtomicReference<@Nullable BeecraftingRecipe> recipeRef = new AtomicReference<>();
                access.execute((level, pos) -> {
                    if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                        BeecraftingRecipe matchingRecipe = getBeecraftingRecipe(blockEntity, craftingInput);
                        recipeRef.set(matchingRecipe);
                    }
                });
                BeecraftingRecipe recipe = recipeRef.get();

                if (recipe != null) {
                    Optional<BeecraftingIngredient>[] pattern = recipe.pattern().ingredients();

                    for (int x = 0; x < craftingInput.width(); x++) {
                        for (int y = 0; y < craftingInput.height(); y++) {
                            int m = x + left + (y + top) * craftSlots.getWidth();
                            ItemStack itemStack = craftSlots.getItem(m);
                            if (!itemStack.isEmpty()) {
                                Optional<BeecraftingIngredient> optional = pattern[x + craftingInput.width() * y];
                                if (optional.isPresent()) {
                                    BeecraftingIngredient ingredient = optional.get();
                                    if (itemStack.is(ingredient.values()) && (ingredient.predicate() == null || ingredient.predicate().test(itemStack)))
                                        craftSlots.removeItem(m, ingredient.count());
                                }
                            }
                        }
                    }

                    if (player instanceof ServerPlayer serverPlayer) {
                        Function<SoundContext, ClientboundSoundPacket> soundPacket = recipe.craftSound();
                        if (soundPacket != null)
                            serverPlayer.connection.send(soundPacket.apply(new SoundContext(serverPlayer.level().getRandom().nextLong(), player.getX(), player.getY(), player.getZ())));
                        else
                            serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.CRAFTER_CRAFT), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1F, 1, player.level().random.nextLong()));
                    }
                }
            }
        });
    }

    protected void addCraftingGridSlots(int x, int y) {
        for (int i = 0; i < width; i++)
            for (int j = 0; j < height; j++)
                addSlot(new Slot(craftSlots, j + i * width, x + j * 18, y + i * 18));
    }

    protected static void slotChangedCraftingGrid(
            AbstractContainerMenu menu,
            ServerLevel level,
            Player player,
            CraftingContainer craftSlots,
            ResultContainer resultSlots,
            BlockPos pos
    ) {
        ServerPlayer serverPlayer = (ServerPlayer) player;
        ItemStack itemStack = ItemStack.EMPTY;
        if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
            CraftingInput craftingInput = craftSlots.asCraftInput();

            BeecraftingRecipe matchingRecipe = getBeecraftingRecipe(blockEntity, craftingInput);

            if (matchingRecipe != null) itemStack = matchingRecipe.result().get();
        }
        resultSlots.setItem(0, itemStack);
        menu.setRemoteSlot(0, itemStack);
        serverPlayer.connection.send(new ClientboundContainerSetSlotPacket(menu.containerId, menu.incrementStateId(), 0, itemStack));
    }

    @Nullable
    public static BeecraftingRecipe getBeecraftingRecipe(BeecraftingTableBlockEntity blockEntity, CraftingInput craftingInput) {
        BeecraftingRecipe bestRecipe = null;
        for (Holder<BeecraftingRecipe> holder : blockEntity.unlockedRecipes) {
            BeecraftingRecipe recipe = holder.value();
            if (!recipe.pattern().matches(craftingInput)) continue;
            if (bestRecipe == null || isBetterMatch(recipe, bestRecipe)) bestRecipe = recipe;
        }
        return bestRecipe;
    }

    public static boolean isBetterMatch(BeecraftingRecipe candidate, BeecraftingRecipe current) {
        BeecraftingPattern candidatePattern = candidate.pattern();
        BeecraftingPattern currentPattern = current.pattern();
        if (candidatePattern.ingredientCount() != currentPattern.ingredientCount()) return false;
        Optional<BeecraftingIngredient>[] candidateGrid = candidatePattern.ingredients();
        Optional<BeecraftingIngredient>[] currentGrid = currentPattern.ingredients();
        for (int i = 0; i < candidateGrid.length; i++) {
            Optional<BeecraftingIngredient> a = candidateGrid[i];
            Optional<BeecraftingIngredient> b = currentGrid[i];
            if (a.isPresent() != b.isPresent()) return false;
            if (a.isPresent() && !a.get().values().equals(b.get().values())) return false;
            if (a.isPresent()) {
                int candidateCount = a.get().count();
                int currentCount = b.get().count();
                if (candidateCount != currentCount) return candidateCount > currentCount;
            }
        }
        return false;
    }

    @Override
    public void slotsChanged(Container container) {
        access.execute((level, blockPos) -> {
            if (level instanceof ServerLevel serverLevel)
                slotChangedCraftingGrid(this, serverLevel, player, craftSlots, resultSlots, blockPos);
        });
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        access.execute((level, blockPos) -> clearContainer(player, craftSlots));
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.BEECRAFTING_TABLE);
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
                if (!moveItemStackTo(itemStack2, 10, 46, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(itemStack2, itemStack);
            } else if (index >= 10 && index < 46) {
                if (!moveItemStackTo(itemStack2, 1, 10, false)) {
                    if (index < 37) {
                        if (!moveItemStackTo(itemStack2, 37, 46, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else if (!moveItemStackTo(itemStack2, 10, 37, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            } else if (!moveItemStackTo(itemStack2, 10, 46, false)) {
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
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot.container != resultSlots && super.canTakeItemForPickAll(stack, slot);
    }
}
