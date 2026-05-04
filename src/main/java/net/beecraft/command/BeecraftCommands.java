package net.beecraft.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.datafixers.util.Either;
import net.beecraft.ability.BeecraftAbilities;
import net.beecraft.ability.BeecraftAbilityType;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.MolehillStage;
import net.beecraft.block.custom.MolehillBlock;
import net.beecraft.block.entity.custom.BeecraftingRecipeBookBlockEntity;
import net.beecraft.block.entity.custom.BeecraftingTableBlockEntity;
import net.beecraft.crafting.BeecraftingRecipe;
import net.beecraft.crafting.BeecraftingRecipes;
import net.beecraft.item.WandSkin;
import net.beecraft.item.component.ModComponents;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.networking.payload.OpenStatsViewerPayload;
import net.beecraft.util.MoleType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.commands.arguments.ResourceOrTagArgument;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

public class BeecraftCommands {
    public static final SuggestionProvider<CommandSourceStack> SUGGEST_WAND_SKINS = (context, builder) -> SharedSuggestionProvider.suggest(Arrays.stream(WandSkin.values()).map(WandSkin::getSerializedName).toList(), builder);
    public static final SuggestionProvider<CommandSourceStack> SUGGEST_MOLE_TYPES = (context, builder) -> SharedSuggestionProvider.suggest(Arrays.stream(MoleType.values()).map(MoleType::getSerializedName).toList(), builder);
    public static final SuggestionProvider<CommandSourceStack> SUGGEST_MOLEHILLS = (context, builder) -> SharedSuggestionProvider.suggest(((ModLevelData) context.getSource().getLevel().getLevelData()).beecraft$molehillPositions().keySet().stream().map(pos -> pos.getX() + " " + pos.getY() + " " + pos.getZ()), builder);

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildContext) {
        dispatcher.register(
                Commands.literal("testability")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("ability", ResourceArgument.resource(buildContext, BeecraftAbilities.REGISTRY_KEY))
                                .executes(context -> {
                                    Holder.Reference<BeecraftAbilityType<?>> abilityRef = ResourceArgument.getResource(context, "ability", BeecraftAbilities.REGISTRY_KEY);
                                    BeecraftAbilityType<?> abilityType = abilityRef.value();
                                    CommandSourceStack source = context.getSource();
                                    ServerPlayer player = source.getPlayer();
                                    if (player != null) {
                                        ((ModPlayer) player).beecraft$useAbility(abilityType);
                                        return 1;
                                    }
                                    return 0;
                                })
                        )
        );
        dispatcher.register(
                Commands.literal("setmix")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("target", EntityArgument.player())
                                .then(Commands.argument("mixItem", ItemArgument.item(buildContext))
                                        .executes(context -> {
                                            ServerPlayer target = EntityArgument.getPlayer(context, "target");
                                            Item mixItem = ItemArgument.getItem(context, "mixItem").getItem();
                                            ItemStack mixStack = new ItemStack(mixItem);
                                            ((ModPlayer) target).beecraft$setMix(mixStack);
                                            context.getSource().sendSystemMessage(Component.literal("Set target's mix to ").append(mixStack.getDisplayName()));
                                            return 1;
                                        })
                                )
                        )
        );
        dispatcher.register(Commands.literal("wandskin")
                .then(Commands.argument("skin", StringArgumentType.word()).suggests(SUGGEST_WAND_SKINS)
                        .executes(
                                context -> {
                                    CommandSourceStack source = context.getSource();
                                    String wandSkinName = StringArgumentType.getString(context, "skin");
                                    WandSkin wandSkin = WandSkin.CODEC.byName(wandSkinName);
                                    if (wandSkin == null) {
                                        source.sendFailure(Component.literal("Couldn't parse wand skin \"" + wandSkinName + "\""));
                                        return 0;
                                    }
                                    ServerPlayer player = source.getPlayer();
                                    if (player != null) {
                                        ItemStack handItem = player.getMainHandItem();
                                        if (handItem.has(ModComponents.WAND_SKIN))
                                            handItem.set(ModComponents.WAND_SKIN, wandSkin);
                                        return 1;
                                    }
                                    return 0;
                                }
                        ))
        );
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
                Commands.literal("molemania")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .executes(context -> {
                            ServerLevel level = context.getSource().getLevel();
                            Map<BlockPos, MoleType> molehillPositions = ((ModLevelData) level.getLevelData()).beecraft$molehillPositions();
                            for (Map.Entry<BlockPos, MoleType> entry : molehillPositions.entrySet()) {
                                BlockPos pos = entry.getKey();
                                MoleType moleType = entry.getValue();
                                BlockState state = level.getBlockState(pos);
                                if (state.isAir()) level.setBlock(pos, ModBlocks.MOLEHILL.defaultBlockState().setValue(MolehillBlock.TYPE, moleType).setValue(MolehillBlock.STAGE, MolehillStage.DISAPPEARING), 2);
                            }
                            return 1;
                        })
        );
        dispatcher.register(
                Commands.literal("sethoney")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("targets", EntityArgument.player())
                                .then(Commands.argument("amount", LongArgumentType.longArg())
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
                Commands.literal("modifymolehills")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.literal("add")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .then(Commands.argument("moleType", StringArgumentType.word()).suggests(SUGGEST_MOLE_TYPES)
                                                .executes(context -> {
                                                    CommandSourceStack source = context.getSource();
                                                    String moleTypeName = StringArgumentType.getString(context, "moleType");
                                                    MoleType moleType = MoleType.CODEC.byName(moleTypeName);
                                                    if (moleType == null) {
                                                        source.sendFailure(Component.literal("Couldn't parse mole type \"" + moleTypeName + "\""));
                                                        return 0;
                                                    }
                                                    BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                                    ServerLevel level = source.getLevel();
                                                    ModLevelData modLevelData = (ModLevelData) level.getLevelData();
                                                    modLevelData.beecraft$molehillPositions().put(pos, moleType);
                                                    source.sendSuccess(() -> Component.literal("Added ").append(moleType.createNameComponent()).append(" molehill at position: " + pos.getX() + " " + pos.getY() + " " + pos.getZ()), true);
                                                    return 1;
                                                })
                                        )
                                )
                        )
                        .then(Commands.literal("remove")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos()).suggests(SUGGEST_MOLEHILLS)
                                        .executes(context -> {
                                            BlockPos pos = BlockPosArgument.getBlockPos(context, "pos");
                                            CommandSourceStack source = context.getSource();
                                            ServerLevel level = source.getLevel();
                                            ModLevelData modLevelData = (ModLevelData) level.getLevelData();
                                            if (modLevelData.beecraft$molehillPositions().remove(pos) == null) {
                                                source.sendFailure(Component.literal("There is no molehill here"));
                                                return 0;
                                            }
                                            source.sendSuccess(() -> Component.literal("Removed molehill at position: " + pos.getX() + " " + pos.getY() + " " + pos.getZ()), true);
                                            return 1;
                                        })
                                )
                        ).then(Commands.literal("list")
                                .then(Commands.argument("moleType", StringArgumentType.word()).suggests(SUGGEST_MOLE_TYPES)
                                        .executes(context -> {
                                            CommandSourceStack source = context.getSource();
                                            String moleTypeName = StringArgumentType.getString(context, "moleType");
                                            MoleType moleType = MoleType.CODEC.byName(moleTypeName);
                                            if (moleType == null) {
                                                source.sendFailure(Component.literal("Couldn't parse mole type \"" + moleTypeName + "\""));
                                                return 0;
                                            }
                                            ServerLevel level = source.getLevel();
                                            ModLevelData modLevelData = (ModLevelData) level.getLevelData();
                                            source.sendSystemMessage(Component.literal("All ").append(moleType.createNameComponent()).append(" molehills:"));
                                            int count = 0;
                                            for (Map.Entry<BlockPos, MoleType> entry : modLevelData.beecraft$molehillPositions().entrySet()) {
                                                if (entry.getValue() == moleType) {
                                                    BlockPos pos = entry.getKey();
                                                    source.sendSystemMessage(Component.literal(pos.getX() + " " + pos.getY() + " " + pos.getZ()));
                                                    count++;
                                                }
                                            }
                                            source.sendSystemMessage(Component.literal("Count: " + count));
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
