package net.beecraft.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.beecraft.block.entity.custom.BeecraftingTableBlockEntity;
import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.crafting.BeecraftingRecipes;
import net.beecraft.mixingainsboro.ModPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ResourceKeyArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;

public class BeecraftCommands {
    private static final DynamicCommandExceptionType ERROR_INVALID_RECIPE = new DynamicCommandExceptionType(
            object -> Component.translatableEscape("recipe.notFound", object)
    );

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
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
                                                for (Identifier identifier : blockEntity.unlockedRecipes)
                                                    source.sendSystemMessage(Component.literal(identifier.toString()));
                                                return 1;
                                            }
                                            source.sendFailure(Component.literal("No Beecrafting Table at block " + pos.toShortString()));
                                            return 0;
                                        })
                                )
                                .then(Commands.literal("add")
                                        .then(Commands.argument("recipe", ResourceKeyArgument.key(BeecraftingRecipes.REGISTRY_KEY))
                                                .executes(context -> {
                                                    BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                                    CommandSourceStack source = context.getSource();
                                                    ServerLevel level = source.getLevel();
                                                    if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                                                        ResourceKey<BeecraftingRecipe> recipe = ResourceKeyArgument.getRegistryKey(context, "recipe", BeecraftingRecipes.REGISTRY_KEY, ERROR_INVALID_RECIPE);
                                                        Identifier identifier = recipe.identifier();
                                                        blockEntity.unlockedRecipes.add(identifier);
                                                        source.sendSystemMessage(Component.literal("Added " + identifier + " to recipe list for block " + pos.toShortString()));
                                                        blockEntity.setChanged();
                                                        return 1;
                                                    }
                                                    source.sendFailure(Component.literal("No Beecrafting Table at block " + pos.toShortString()));
                                                    return 0;
                                                })
                                        )
                                )
                                .then(Commands.literal("remove")
                                        .then(Commands.argument("recipe", ResourceKeyArgument.key(BeecraftingRecipes.REGISTRY_KEY))
                                                .executes(context -> {
                                                    BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                                    CommandSourceStack source = context.getSource();
                                                    ServerLevel level = source.getLevel();
                                                    if (level.getBlockEntity(pos) instanceof BeecraftingTableBlockEntity blockEntity) {
                                                        ResourceKey<BeecraftingRecipe> recipe = ResourceKeyArgument.getRegistryKey(context, "recipe", BeecraftingRecipes.REGISTRY_KEY, ERROR_INVALID_RECIPE);
                                                        Identifier identifier = recipe.identifier();
                                                        blockEntity.unlockedRecipes.remove(identifier);
                                                        source.sendSystemMessage(Component.literal("Removed " + identifier + " from recipe list for block " + pos.toShortString()));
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
}
