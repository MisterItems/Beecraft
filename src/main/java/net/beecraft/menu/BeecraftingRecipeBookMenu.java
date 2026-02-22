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
        this.addResultSlot(124, 35);
        this.addCraftingGridSlots(30, 17);
        this.addStandardInventorySlots(playerInventory, 8, 84);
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
                        EntityReference<Player> reference = EntityReference.of(player);
                        int index = Math.max(blockEntity.pages.getOrDefault(reference, 0) - 1, 0);
                        blockEntity.pages.put(reference, index);
                        setRecipe(blockEntity, index);
                    }
                });
                yield true;
            }
            case 1 -> {
                access.execute((level, pos) -> {
                    if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                        EntityReference<Player> reference = EntityReference.of(player);
                        int index = Math.min(blockEntity.pages.getOrDefault(reference, 0) + 1, blockEntity.recipes.size());
                        blockEntity.pages.put(reference, index);
                        setRecipe(blockEntity, index);
                    }
                });
                yield true;
            }
            default -> super.clickMenuButton(player, id);
        };
    }

    public void setRecipe(BeecraftingRecipeBookBlockEntity blockEntity, int index) {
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
                        itemStack = new ItemStack(ingredient.values().get(0), ingredient.count());
                    } else itemStack = ItemStack.EMPTY;
                }
                craftSlots.setItem(x + y * patternWidth, itemStack);
            }
        }
    }

    //TODO: ONLY THE SCREEN
    @Override
    public void removed(Player player) {
        super.removed(player);
        access.execute((level, blockPos) -> clearContainer(player, craftSlots));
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
