package net.beecraft.menu;

import net.beecraft.block.ModBlocks;
import net.beecraft.block.entity.custom.BeecraftingRecipeBookBlockEntity;
import net.beecraft.crafting.BeecraftingIngredient;
import net.beecraft.crafting.BeecraftingPattern;
import net.beecraft.crafting.BeecraftingRecipe;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public class BeecraftingRecipeBookMenu extends AbstractContainerMenu {
    public final int width;
    public final int height;
    public final CraftingContainer craftSlots;
    public final ResultContainer resultSlots = new ResultContainer();
    public final ContainerLevelAccess access;
    public final Player player;
    public final DataSlot currentPageData = new DataSlot() {
        @Override
        public int get() {
            return currentPage;
        }

        @Override
        public void set(int value) {
            currentPage = value;
        }
    };
    private int currentPage;

    public BeecraftingRecipeBookMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, ContainerLevelAccess.NULL);
    }

    public BeecraftingRecipeBookMenu(int containerId, Inventory playerInventory, ContainerLevelAccess access) {
        super(ModMenuType.BEECRAFTING_RECIPE_BOOK, containerId);
        this.width = 3;
        this.height = 3;
        this.craftSlots = new TransientCraftingContainer(this, width, height);
        this.access = access;
        this.player = playerInventory.player;
        this.addResultSlot(80, 18);
        this.addCraftingGridSlots(62, 53);
        this.addStandardInventorySlots(playerInventory, 8, 120);
        access.execute((level, pos) -> {
            if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                EntityReference<Player> reference = EntityReference.of(player);
                int index = blockEntity.pages.getOrDefault(reference, 0);
                if (index == 0) blockEntity.pages.removeInt(reference);
                else blockEntity.pages.put(reference, index);
                setRecipe(blockEntity, index);
                currentPageData.set(index);
                blockEntity.setChanged();
            }
        });
        addDataSlot(currentPageData);
    }

    protected void addResultSlot(int x, int y) {
        addSlot(new NonInteractiveResultSlot(resultSlots, 0, x, y));
    }

    protected void addCraftingGridSlots(int x, int y) {
        for (int i = 0; i < width; i++)
            for (int j = 0; j < height; j++)
                addSlot(new NonInteractiveResultSlot(craftSlots, j + i * width, x + j * 18, y + i * 18));
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        return switch (id) {
            case 0 -> {
                access.execute((level, pos) -> {
                    if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                        currentPage = Math.max(currentPage - 1, 0);
                        setRecipe(blockEntity, currentPage);
                    }
                });
                yield true;
            }
            case 1 -> {
                access.execute((level, pos) -> {
                    if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                        currentPage = Math.min(currentPage + 1, Math.max(blockEntity.recipes.size() - 1, 0));
                        setRecipe(blockEntity, currentPage);
                    }
                });
                yield true;
            }
            default -> super.clickMenuButton(player, id);
        };
    }

    public void setRecipe(BeecraftingRecipeBookBlockEntity blockEntity, int index) {
        if (blockEntity.recipes.isEmpty()) return;
        Holder<BeecraftingRecipe> holder = blockEntity.recipes.get(index);
        BeecraftingRecipe recipe = holder.value();
        BeecraftingPattern pattern = recipe.pattern();
        Optional<BeecraftingIngredient>[] ingredients = pattern.ingredients();
        int patternWidth = pattern.width();
        int patternHeight = pattern.height();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                ItemStack itemStack;
                if (x >= patternWidth || y >= patternHeight) itemStack = ItemStack.EMPTY;
                else {
                    Optional<BeecraftingIngredient> optional = ingredients[x + y * patternWidth];
                    if (optional.isPresent()) {
                        BeecraftingIngredient ingredient = optional.get();
                        itemStack = ingredient.recipeBookExample() != null ? ingredient.recipeBookExample().copyWithCount(ingredient.count()) : new ItemStack(ingredient.values().get(0), ingredient.count());
                    } else itemStack = ItemStack.EMPTY;
                }
                craftSlots.setItem(x + y * width, itemStack);
            }
        }
        resultSlots.setItem(0, recipe.result().get());
    }

    @Override
    public void removed(Player player) {
        access.execute((level, pos) -> {
            if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                EntityReference<Player> reference = EntityReference.of(player);
                int index = currentPage;
                if (index == 0) blockEntity.pages.removeInt(reference);
                else blockEntity.pages.put(reference, index);
                blockEntity.setChanged();
            }
        });
        super.removed(player);
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.BEECRAFTING_RECIPE_BOOK);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }
}
