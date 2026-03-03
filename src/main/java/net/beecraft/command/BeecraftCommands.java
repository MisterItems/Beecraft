package net.beecraft.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.datafixers.util.Either;
import net.beecraft.block.entity.custom.BeecraftingRecipeBookBlockEntity;
import net.beecraft.block.entity.custom.BeecraftingTableBlockEntity;
import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.crafting.BeecraftingRecipes;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.payload.OpenStatsViewerPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ResourceOrTagArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;

public class BeecraftCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildContext) {
        dispatcher.register(Commands.literal("stats")
                .executes(
                        commandContext -> {
                            ServerPlayer player = commandContext.getSource().getPlayer();
                            if (player != null) {
                                ServerPlayNetworking.send(player, new OpenStatsViewerPayload());
                                return 1;
                            }
                            return 0;
                        }
                )
        );
        dispatcher.register(
                Commands.literal("sethoney")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("targets", EntityArgument.player())
                                .then(Commands.argument("amount", LongArgumentType.longArg(0))
                                        .executes(context -> {
                                            Collection<ServerPlayer> players = EntityArgument.getPlayers(context, "targets");
                                            long amount = LongArgumentType.getLong(context, "amount");
                                            for (ServerPlayer player : players) ((ModPlayer) player).beecraft$setHoney(amount);
                                            return 1;
                                        })
                                )
                        )
        );
        dispatcher.register(
                Commands.literal("modifyrecipes")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                .then(Commands.literal("list")
                                        .executes(context -> {
                                            BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                            CommandSourceStack source = context.getSource();
                                            ServerLevel level = source.getLevel();
                                            if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                                                source.sendSystemMessage(Component.literal("Recipe list for block " + pos.toShortString() + ":"));
                                                for (Holder<BeecraftingRecipe> identifier : blockEntity.unlockedRecipes)
                                                    identifier.unwrapKey().ifPresent(value -> source.sendSystemMessage(Component.literal(value.identifier().toString())));
                                                return 1;
                                            }
                                            if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                                                source.sendSystemMessage(Component.literal("Recipe list for block " + pos.toShortString() + ":"));
                                                for (Holder<BeecraftingRecipe> identifier : blockEntity.recipes)
                                                    identifier.unwrapKey().ifPresent(value -> source.sendSystemMessage(Component.literal(value.identifier().toString())));
                                                return 1;
                                            }
                                            source.sendFailure(Component.literal("No Beecrafting Table at block " + pos.toShortString()));
                                            return 0;
                                        })
                                )
                                .then(Commands.literal("add")
                                        .then(Commands.argument("recipe", ResourceOrTagArgument.resourceOrTag(buildContext, BeecraftingRecipes.REGISTRY_KEY))
                                                .executes(context -> {
                                                    BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                                    CommandSourceStack source = context.getSource();
                                                    ServerLevel level = source.getLevel();
                                                    if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                                                        ResourceOrTagArgument.Result<BeecraftingRecipe> recipeResult = ResourceOrTagArgument.getResourceOrTag(context, "recipe", BeecraftingRecipes.REGISTRY_KEY);
                                                        Either<Holder.Reference<BeecraftingRecipe>, HolderSet.Named<BeecraftingRecipe>> either = recipeResult.unwrap();
                                                        either.ifLeft(holder -> addRecipe(blockEntity, holder, source, pos));
                                                        either.ifRight(holders -> {
                                                            for (Holder<BeecraftingRecipe> holder : holders)
                                                                addRecipe(blockEntity, holder, source, pos);
                                                        });
                                                        blockEntity.setChanged();
                                                        return 1;
                                                    }
                                                    if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                                                        ResourceOrTagArgument.Result<BeecraftingRecipe> recipeResult = ResourceOrTagArgument.getResourceOrTag(context, "recipe", BeecraftingRecipes.REGISTRY_KEY);
                                                        Either<Holder.Reference<BeecraftingRecipe>, HolderSet.Named<BeecraftingRecipe>> either = recipeResult.unwrap();
                                                        either.ifLeft(holder -> addRecipe(blockEntity, holder, source, pos));
                                                        either.ifRight(holders -> {
                                                            for (Holder<BeecraftingRecipe> holder : holders)
                                                                addRecipe(blockEntity, holder, source, pos);
                                                        });
                                                        blockEntity.setChanged();
                                                        return 1;
                                                    }
                                                    source.sendFailure(Component.literal("No Beecrafting Table at block " + pos.toShortString()));
                                                    return 0;
                                                })
                                        )
                                )
                                .then(Commands.literal("remove")
                                        .then(Commands.argument("recipe", ResourceOrTagArgument.resourceOrTag(buildContext, BeecraftingRecipes.REGISTRY_KEY))
                                                .executes(context -> {
                                                    BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                                    CommandSourceStack source = context.getSource();
                                                    ServerLevel level = source.getLevel();
                                                    if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                                                        ResourceOrTagArgument.Result<BeecraftingRecipe> recipeResult = ResourceOrTagArgument.getResourceOrTag(context, "recipe", BeecraftingRecipes.REGISTRY_KEY);
                                                        Either<Holder.Reference<BeecraftingRecipe>, HolderSet.Named<BeecraftingRecipe>> either = recipeResult.unwrap();
                                                        either.ifLeft(holder -> removeRecipe(blockEntity, holder, source, pos));
                                                        either.ifRight(holders -> {
                                                            for (Holder<BeecraftingRecipe> holder : holders)
                                                                removeRecipe(blockEntity, holder, source, pos);
                                                        });
                                                        blockEntity.setChanged();
                                                        return 1;
                                                    }
                                                    if (level.getBlockEntity(pos) instanceof BeecraftingRecipeBookBlockEntity blockEntity) {
                                                        ResourceOrTagArgument.Result<BeecraftingRecipe> recipeResult = ResourceOrTagArgument.getResourceOrTag(context, "recipe", BeecraftingRecipes.REGISTRY_KEY);
                                                        Either<Holder.Reference<BeecraftingRecipe>, HolderSet.Named<BeecraftingRecipe>> either = recipeResult.unwrap();
                                                        either.ifLeft(holder -> removeRecipe(blockEntity, holder, source, pos));
                                                        either.ifRight(holders -> {
                                                            for (Holder<BeecraftingRecipe> holder : holders)
                                                                removeRecipe(blockEntity, holder, source, pos);
                                                        });
                                                        blockEntity.setChanged();
                                                        return 1;
                                                    }
                                                    source.sendFailure(Component.literal("No Beecrafting Table at block " + pos.toShortString()));
                                                    return 0;
                                                })
                                        )
                                )
                        )
        );
    }

    private static void removeRecipe(BeecraftingTableBlockEntity blockEntity, Holder<BeecraftingRecipe> recipe, CommandSourceStack source, BlockPos pos) {
        blockEntity.unlockedRecipes.remove(recipe);
        source.sendSystemMessage(Component.literal("Removed " + recipe.getRegisteredName() + " from recipe list for block " + pos.toShortString()));
    }

    private static void addRecipe(BeecraftingTableBlockEntity blockEntity, Holder<BeecraftingRecipe> recipe, CommandSourceStack source, BlockPos pos) {
        blockEntity.unlockedRecipes.add(recipe);
        source.sendSystemMessage(Component.literal("Added " + recipe.getRegisteredName() + " to recipe list for block " + pos.toShortString()));
    }

    private static void removeRecipe(BeecraftingRecipeBookBlockEntity blockEntity, Holder<BeecraftingRecipe> recipe, CommandSourceStack source, BlockPos pos) {
        blockEntity.recipes.remove(recipe);
        source.sendSystemMessage(Component.literal("Removed " + recipe.getRegisteredName() + " from recipe list for block " + pos.toShortString()));
    }

    private static void addRecipe(BeecraftingRecipeBookBlockEntity blockEntity, Holder<BeecraftingRecipe> recipe, CommandSourceStack source, BlockPos pos) {
        blockEntity.recipes.add(recipe);
        source.sendSystemMessage(Component.literal("Added " + recipe.getRegisteredName() + " to recipe list for block " + pos.toShortString()));
    }
}
