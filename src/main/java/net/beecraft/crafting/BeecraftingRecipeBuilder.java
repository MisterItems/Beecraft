//package net.beecraft.crafting;
//
//import net.minecraft.advancements.Advancement;
//import net.minecraft.advancements.AdvancementRequirements;
//import net.minecraft.advancements.AdvancementRewards;
//import net.minecraft.advancements.Criterion;
//import net.minecraft.advancements.criterion.RecipeUnlockedTrigger;
//import net.minecraft.core.Holder;
//import net.minecraft.core.HolderGetter;
//import net.minecraft.data.recipes.RecipeBuilder;
//import net.minecraft.data.recipes.RecipeOutput;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.tags.TagKey;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.crafting.Ingredient;
//import net.minecraft.world.item.crafting.Recipe;
//import net.minecraft.world.item.crafting.ShapedRecipe;
//import net.minecraft.world.item.crafting.ShapedRecipePattern;
//import net.minecraft.world.level.ItemLike;
//import org.jspecify.annotations.Nullable;
//
//import java.util.*;
//
//public class BeecraftingRecipeBuilder implements RecipeBuilder {
//    private final HolderGetter<Item> items;
//    private final Item result;
//    private final int count;
//    private final List<String> rows = new ArrayList<>();
//    private final Map<Character, ItemWithCount> key = new LinkedHashMap<>();
//
//    public record ItemWithCount(Holder<Item> item, int count) {
//    }
//
//    private BeecraftingRecipeBuilder(HolderGetter<Item> items, ItemLike result, int count) {
//        this.items = items;
//        this.result = result.asItem();
//        this.count = count;
//    }
//
//    public static BeecraftingRecipeBuilder shaped(HolderGetter<Item> items, ItemLike result) {
//        return shaped(items, result, 1);
//    }
//
//    public static BeecraftingRecipeBuilder shaped(HolderGetter<Item> items, ItemLike result, int count) {
//        return new BeecraftingRecipeBuilder(items, result, count);
//    }
//
//    /**
//     * Adds a key to the recipe pattern.
//     */
//    public BeecraftingRecipeBuilder define(Character symbol, TagKey<Item> tag) {
//        return this.define(symbol, Ingredient.of(this.items.getOrThrow(tag)));
//    }
//
//    /**
//     * Adds a key to the recipe pattern.
//     */
//    public BeecraftingRecipeBuilder define(Character symbol, ItemLike item) {
//        return this.define(symbol, Ingredient.of(item));
//    }
//
//    /**
//     * Adds a key to the recipe pattern.
//     */
//    public BeecraftingRecipeBuilder define(Character symbol, Ingredient ingredient) {
//        if (this.key.containsKey(symbol)) {
//            throw new IllegalArgumentException("Symbol '" + symbol + "' is already defined!");
//        } else if (symbol == ' ') {
//            throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
//        } else {
//            this.key.put(symbol, ingredient);
//            return this;
//        }
//    }
//
//    /**
//     * Adds a new entry to the patterns for this recipe.
//     */
//    public BeecraftingRecipeBuilder pattern(String pattern) {
//        if (!this.rows.isEmpty() && pattern.length() != this.rows.getFirst().length()) {
//            throw new IllegalArgumentException("Pattern must be the same width on every line!");
//        } else {
//            this.rows.add(pattern);
//            return this;
//        }
//    }
//
//    public BeecraftingRecipeBuilder unlockedBy(String string, Criterion<?> criterion) {
//        this.criteria.put(string, criterion);
//        return this;
//    }
//
//    public BeecraftingRecipeBuilder group(@Nullable String string) {
//        this.group = string;
//        return this;
//    }
//
//    public BeecraftingRecipeBuilder showNotification(boolean showNotification) {
//        this.showNotification = showNotification;
//        return this;
//    }
//
//    @Override
//    public Item getResult() {
//        return this.result;
//    }
//
//    @Override
//    public void save(RecipeOutput output, ResourceKey<Recipe<?>> resourceKey) {
//        ShapedRecipePattern shapedRecipePattern = this.ensureValid(resourceKey);
//        Advancement.Builder builder = output.advancement()
//                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(resourceKey))
//                .rewards(AdvancementRewards.Builder.recipe(resourceKey))
//                .requirements(AdvancementRequirements.Strategy.OR);
//        this.criteria.forEach(builder::addCriterion);
//        ShapedRecipe shapedRecipe = new ShapedRecipe(
//                Objects.requireNonNullElse(this.group, ""),
//                RecipeBuilder.determineBookCategory(this.category),
//                shapedRecipePattern,
//                new ItemStack(this.result, this.count),
//                this.showNotification
//        );
//        output.accept(resourceKey, shapedRecipe, builder.build(resourceKey.identifier().withPrefix("recipes/" + this.category.getFolderName() + "/")));
//    }
//
//    private ShapedRecipePattern ensureValid(ResourceKey<Recipe<?>> recipe) {
//        if (this.criteria.isEmpty()) {
//            throw new IllegalStateException("No way of obtaining recipe " + recipe.identifier());
//        } else {
//            return ShapedRecipePattern.of(this.key, this.rows);
//        }
//    }
//}
