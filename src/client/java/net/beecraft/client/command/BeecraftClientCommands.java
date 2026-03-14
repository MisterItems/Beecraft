package net.beecraft.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.beecraft.client.BeecraftClient;
import net.beecraft.client.config.BeecraftConfig;
import net.beecraft.client.config.value.ConfigValue;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BeecraftClientCommands {
    public static final SuggestionProvider<FabricClientCommandSource> SUGGEST_KEYS = (context, builder) -> SharedSuggestionProvider.suggest(BeecraftClient.config.values.keySet(), builder);

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        dispatcher.register(ClientCommandManager.literal("beeconfig")
                .then(ClientCommandManager.argument("name", StringArgumentType.string()).suggests(SUGGEST_KEYS)
                        .then(ClientCommandManager.literal("set")
                                .then(ClientCommandManager.argument("value", StringArgumentType.string())
                                        .executes(
                                                context -> {
                                                    FabricClientCommandSource source = context.getSource();
                                                    String name = StringArgumentType.getString(context, "name");
                                                    String value = StringArgumentType.getString(context, "value");
                                                    BeecraftConfig config = BeecraftClient.config;
                                                    ConfigValue configValue = config.values.get(name);
                                                    if (configValue == null) {
                                                        source.sendError(Component.literal("Could not find key \"" + name + "\""));
                                                        return 0;
                                                    }
                                                    String oldValue = configValue.asString();
                                                    if (!configValue.tryParseSet(value)) {
                                                        source.sendError(Component.literal("Could not parse value \"" + value + "\""));
                                                        return 0;
                                                    }
                                                    try {
                                                        File file = config.defaultPath().toFile();
                                                        file.createNewFile();
                                                        config.save(new FileWriter(file));
                                                    } catch (IOException e) {
                                                        throw new RuntimeException(e);
                                                    }
                                                    source.sendFeedback(Component.literal("Successfully changed value of " + name + " from " + oldValue + " to " + value));
                                                    return 1;
                                                }
                                        )
                                )
                        )
                        .then(ClientCommandManager.literal("reset")
                                .executes(
                                        context -> {
                                            FabricClientCommandSource source = context.getSource();
                                            String name = StringArgumentType.getString(context, "name");
                                            BeecraftConfig config = BeecraftClient.config;
                                            ConfigValue configValue = config.values.get(name);
                                            if (configValue == null) {
                                                source.sendError(Component.literal("Could not find key \"" + name + "\""));
                                                return 0;
                                            }
                                            String oldValue = configValue.asString();
                                            configValue.reset();
                                            try {
                                                File file = config.defaultPath().toFile();
                                                file.createNewFile();
                                                config.save(new FileWriter(file));
                                            } catch (IOException e) {
                                                throw new RuntimeException(e);
                                            }
                                            source.sendFeedback(Component.literal("Successfully reset value of " + name + " from " + oldValue + " to " + configValue.asString()));
                                            return 1;
                                        }
                                )
                        )
                        .then(ClientCommandManager.literal("get")
                                .executes(
                                        context -> {
                                            FabricClientCommandSource source = context.getSource();
                                            String name = StringArgumentType.getString(context, "name");
                                            BeecraftConfig config = BeecraftClient.config;
                                            ConfigValue configValue = config.values.get(name);
                                            if (configValue == null) {
                                                source.sendError(Component.literal("Could not find key \"" + name + "\""));
                                                return 0;
                                            }
                                            source.sendFeedback(Component.literal("The current value of " + name + " is " + configValue.asString()));
                                            return 1;
                                        }
                                )
                        )
                )
        );
    }
}
