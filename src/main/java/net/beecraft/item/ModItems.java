package net.beecraft.item;

import net.beecraft.Beecraft;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.custom.*;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.entity.equipment.ParaphernaliaSlotGroup;
import net.beecraft.food.ModFoods;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.component.ModConsumables;
import net.beecraft.item.component.custom.InventoryItemAttributes;
import net.beecraft.item.custom.*;
import net.beecraft.mixingainsboro.ModItemAttributeEntry;
import net.beecraft.util.ItemUtils;
import net.beecraft.util.MoleType;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.AdventureModePredicate;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ModItems {
    public static final Item POLLEN_BLOCK_SINGLE = registerItem("pollen_block_single", createBlockItemWithCustomItemName(ModBlocks.POLLEN_SINGLE));
    public static final Item POLLEN_BLOCK_DOUBLE = registerItem("pollen_block_double", createBlockItemWithCustomItemName(ModBlocks.POLLEN_DOUBLE));
    public static final Item POLLEN_BLOCK_TRIPLE = registerItem("pollen_block_triple", createBlockItemWithCustomItemName(ModBlocks.POLLEN_TRIPLE));
    public static final Item POLLEN_BLOCK_QUADRUPLE = registerItem("pollen_block_quadruple", createBlockItemWithCustomItemName(ModBlocks.POLLEN_QUADRUPLE));
    public static final Item POLLEN_BLOCK_QUINTUPLE = registerItem("pollen_block_quintuple", createBlockItemWithCustomItemName(ModBlocks.POLLEN_QUINTUPLE));
    public static final Item SLIME_LAYER = registerBlock(ModBlocks.SLIME_LAYER, (block, properties) -> new PropertyDescriptionItem<>(block, properties, SlimeLayerBlock.TYPE));
    public static final Item REDSTONE_LAYER = registerBlock(ModBlocks.REDSTONE_LAYER, (block, properties) -> new PropertyDescriptionItem<>(block, properties, RedstoneLayerBlock.TYPE));
    public static final Item ATOMIC_LAYER = registerBlock(ModBlocks.ATOMIC_LAYER);
    public static final Item SEEDLING = registerBlock(ModBlocks.SEEDLING, (block, properties) -> new PropertyDescriptionItem<>(block, properties, SeedlingBlock.TYPE));
    public static final Item TOKEN = registerBlock(ModBlocks.TOKEN, (block, properties) -> new PropertyDescriptionItem<>(block, properties, TokenBlock.TYPE));
    public static final Item BEE_FORCE_FIELD = registerBlock(ModBlocks.BEE_FORCE_FIELD);
    public static final Item TOOL_FORCE_FIELD = registerBlock(ModBlocks.TOOL_FORCE_FIELD);
    public static final Item HONEY_CONVERTER = registerBlock(ModBlocks.HONEY_CONVERTER);
    public static final Item HONEY_ATM = registerBlock(ModBlocks.HONEY_ATM, (block, properties) -> new PropertyDescriptionItem<>(block, properties, HoneyATMBlock.PART));
    public static final Item BEECRAFTING_TABLE = registerBlock(ModBlocks.BEECRAFTING_TABLE);
    public static final Item BEECRAFTING_RECIPE_BOOK = registerBlock(ModBlocks.BEECRAFTING_RECIPE_BOOK);
    public static final Item RUNE_TABLE = registerBlock(ModBlocks.RUNE_TABLE);
    public static final Item BLENDER = registerBlock(ModBlocks.BLENDER, (block, properties) -> new PropertyDescriptionItem<>(block, properties, BlenderBlock.PART));
    public static final Item MOLEHILL = registerBlock(ModBlocks.MOLEHILL, (block, properties) -> new PropertyDescriptionItem<>(block, properties, MolehillBlock.TYPE));
    public static final Item DENSE_SLIME = registerBlock(ModBlocks.DENSE_SLIME);
    public static final Item WEATHER_FORECAST = registerBlock(ModBlocks.WEATHER_FORECAST);

    //TOOLS
    public static final Item SCOOPER = registerItem("scooper", properties -> new CollectorItem(properties, 2.0F, -3F, 1.0F,
            List.of("§7Your first collector.",
                    "",
                    "§7Collects a single pollen block by one layer.")));
    public static final Item RAKE = registerItem("rake", properties -> new CollectorItem(properties, 3.0F, -3F, 1.0F,
            List.of("§7A trusty rake.",
                    "",
                    "§7Collects one layer off two pollen blocks at once.")));
    public static final Item MAGNET = registerItem("magnet", properties -> new CollectorItem(properties, 1.5F, -3F, 1.0F,
            List.of("§7An attractive magnet.",
                    "",
                    "§7Collects one layer from three blocks, changes which blocks.",
                    "§7depending on player rotation.")));
    public static final Item BROOM = registerItem("broom", properties -> new CollectorItem(properties, 2.0F, -2.4F, 1.0F,
            List.of("§7A stiff broom.",
                    "",
                    "§7Collects one layer from five blocks in a five block plus pattern.")));
    public static final Item SWORD_COLLECTOR = registerItem("sword_collector", properties -> new CollectorItem(properties, 4.5F, -2.4F, 10F,
                    List.of("§7A sharp sword.",
                            "",
                            "§7Collects really fast from a single block.",
                            "§7Seedlings only spawn x0.5 as frequently.")),
            new Item.Properties().component(ModComponents.BLOCKS_BROKEN, 0)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.MAINHAND)
                    ))));
    public static final Item SHEARS_COLLECTOR = registerItem("shears_collector", properties -> new CollectorItem(properties, 2.0F, -3F, 1.5F,
            List.of("§7Some trusty shears.",
                    "",
                    "§7Collects one layers off the block broken, also collects two",
                    "§7layer from the two blocks on the sides.",
                    "§7Also collects pollen faster than normal.")));
    public static final Item SCYTHE = registerItem("scythe", properties -> new CollectorItem(properties, 5.5F, -2.4F, 2.5F,
            List.of("§7A fiesty scythe.",
                    "",
                    "§7Collects from four blocks, two layers off of two of them, and",
                    "§7one layer off of the other two in an arc pattern.")));
    public static final Item LARGE_MALLET = registerItem("large_mallet", properties -> new CollectorItem(properties, 6.0F, -3.2F, 1.5F,
            List.of("§7A tough mallet.",
                    "",
                    "§7Collects one layer from nine blocks in a square pattern.")));
    public static final Item HONEY_SCEPTRE = registerItem("honey_sceptre", properties -> new CollectorItem(properties, 3.5F, -3.0F, 1.5F,
            List.of("§7A spectacular honey dipper that has instant conversion properties.",
                    "",
                    "§7Collects one layer from thirteen blocks in a circle pattern."
            )));
    public static final Item GOLDEN_SAW = registerItem("golden_saw", properties -> new CollectorItem(properties, 5.5F, -1.6F, 4F,
                    List.of("§7I guess gold means honey.",
                            "",
                            "§7Collects one layers from five blocks in a line.",
                            "§7Grants 20% extra pollen from all sources.",
                            "§7Also grants another 100% yellow pollen.",
                            "",
                            "§7§l[ABILITY]§7 Every fifteenth swing causes a massive swing that breaks",
                            "§7two layers in a three by five area")),
            new Item.Properties().component(ModComponents.BLOCKS_BROKEN, 0)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));
    public static final Item FRYING_PAN = registerItem("frying_pan", properties -> new CollectorItem(properties, 7.5F, -2.0F, 2F,
                    List.of("§7A bonkulous frying pan.",
                            "",
                            "§7Collects one layer from nine blocks in a square pattern.",
                            "§7Grants 40% extra pollen from all sources.",
                            "§7Also grants another 200% green pollen.",
                            "",
                            "§7§l[ABILITY] §7Every fifteenth swing gives you much higher mining speed for a short time.")),
            new Item.Properties().component(ModComponents.BLOCKS_BROKEN, 0)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));
    public static final Item PLATINUM_SCEPTRE = registerItem("platinum_sceptre",
            properties -> new CollectorItem(properties, 5.5F, -2.0F, 2F,
                    List.of("§7A close cousin to the Honey Sceptre.",
                            "",
                            "§7Collects one layer from thirteen blocks in a circle pattern.",
                            "§7Grants an extra 100% pollen from all sources.",
                            "§7On top of that you also get 150% extra pink pollen.",
                            "§7You also have a 20% chance to instantly convert pollen.",
                            "§7Using this tool to break slime gives you 25% more of it.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY]§7 Get 100% instant conversion for five",
                            "§7seconds, cooldown of 25 seconds."
                    )),
            new Item.Properties().useCooldown(25.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.PINK_POLLEN, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));
    public static final Item TRAJECTORIAL_NEWTONS_SCOOPER = registerItem("trajectorial_newtons_scooper", properties -> new CollectorItem(properties, 7.5F, -2.3F, 2F,
                    List.of("§7A tool with great mathematical collecting.",
                            "",
                            "§7Collects pollen in an arrow pattern facing towards you.",
                            "§7Grants 225% more pollen from all sources.",
                            "§7You also get 135% more pollen from white flowers.",
                            "§7Also grants 50% more honey from slime.",
                            "§7And finally, you also have a 25% chance to instantly convert pollen.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY]§7 Grants you an effect for 10 seconds,",
                            "§7which sets your instant conversion chance to 0%, but you get",
                            "§7x1.5 pollen and x1.5 honey from slime for the duration of the effect.",
                            "§7Ability has a cooldown of 35 seconds."
                    )),
            new Item.Properties().useCooldown(35.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 1.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));

    public static final Item REDSTONE_DOOHICKEY = registerItem("redstone_doohickey", properties -> new CollectorItem(properties, 6.5F, -2.5F, 2.75F,
                    List.of("§7The ultimate electrical collector - dedicated to pairing with redstone.",
                            "",
                            "§7Collects one layer from a three by three area very fast.",
                            "§7Grants a massive boost of 350% more pollen.",
                            "§7This doohickey also mechanically boosts yellow flowers by 150%.",
                            "§7All pollen collected has a 15% chance to instantly convert.",
                            "§7Repeater ability collects 400% more pollen.",
                            "",
                            "§7§l[ABILITY] §7Can mine yellow petaled flowers indirectly.",
                            "",
                            "§7§l[ABILITY] §7Improves the effectiveness of redstone layers by x2.",
                            "§7Additionally multiplies drops beneath redstone layers",
                            "§7depending on the redstone layer type.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[ABILITY] §7Redstone Layers are breakable, and when you break it,",
                            "§7it will break the pollen below the layer, and effects you",
                            "§7with an incrementing amount of the pollen boost effect.",
                            "§7Electrical layers breaks extra blocks.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7Gives an effect which lasts for 15 seconds,",
                            "§7redstone tokens collected while the effect is active are activated",
                            "§7twice, and redstone layers are 200% more effective. ",
                            "§7The ability can be activated every 60 seconds."
                    )),
            new Item.Properties().useCooldown(60.0F)
                    .component(DataComponents.CAN_BREAK, new AdventureModePredicate(List.of(BlockPredicate.Builder.block().of(BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK), ModBlocks.REDSTONE_LAYER).build())))
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.REPEATER_ABILITY_BONUS, 4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));
    public static final Item EXPLOSCYTHE = registerItem("exploscythe", properties -> new CollectorItem(properties, 12.5F, -1.5F, 2.75F,
                    List.of("§7An insanely cool scythe - made to provide explosive benefits to bombs.",
                            "",
                            "§7Collects one layer in a scythe shape pattern very fast.",
                            "§7Grants a massive pollen boost of 400%.",
                            "§7Any kind of bomb ability is multiplied by x1.3.",
                            "§7For some reason - green flowers are boosted by a further 150%.",
                            "§7All pollen collected has a 15% chance to instantly convert.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[ABILITY] §7Breaking any pollen with this tool grants you",
                            "§7bomb boost II.",
                            "",
                            "§7§l[ABILITY] §7When holding this tool, bomb tokens have a",
                            "§710% chance to spawn another bomb token above it. The second",
                            "§7bomb token acts the same as a normal bomb token. Megabombs",
                            "§7can only explode again as a smaller bomb.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7RUN AROUND THE FIELD, as the pollen below",
                            "§7you explodes for four seconds straight. Afterwards, ability goes",
                            "§7on cooldown for 80 seconds"
                    )),
            new Item.Properties().useCooldown(80.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.BOMB_ABILITY_BONUS, 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.MAINHAND)
                    ))));
    public static final Item COAGO_BALLER = registerItem("coago_baller", properties -> new CollectorItem(properties, 4.5F, -2.75F, 2.75F,
                    List.of("§7Made out of the densest slime ever made by the slimiest hives ever.",
                            "",
                            "§7Collects one layer of pollen in a target shape.",
                            "§7To begin with, provides 250% extra pollen.",
                            "§7Since purple flowers holster many beneficiaries to slime,",
                            "§7purple flowers also get a boost of 150%.",
                            "",
                            "§7Due to the coago-baller's dense slime, slime engulfed",
                            "§7by it has a 300% boost, and gets multiplied by x2",
                            "§7at the end.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[ABILITY] §7When coagulated slime layers are broken,",
                            "§7they have a 1% chance to trigger the slimedrops token.",
                            "§7",
                            "§7§l[ABILITY] §7Breaking a slime layer that has reached",
                            "§7max height gets their drops multiplied by",
                            "§7a factor of x1.5, and has a 10% chance to trigger the",
                            "§7slimedrop ability.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7Spawns a truckload of slime",
                            "§7layers around you, §c(watch out, tokens within your",
                            "§crange may be deleted)§7, afterwards, the ability goes.",
                            "§7on cooldown for 60 seconds."
                    )),
            new Item.Properties().useCooldown(60.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND, "simple"),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.MAINHAND, "mult")
                    ))));

    public static final Item OOZED_OUT_COAGO_BALLER = registerItem("oozed_out_coago_baller", properties -> new CollectorItem(properties, 2F, -3F, 2.75F,
                    List.of("§7Show your true power, by making the world slime.",
                            "",
                            "§7Collects two layers from pollen in a triple-ball shape.",
                            "§7To begin with, provides 500% extra pollen",
                            "§7The coago-balls can also collect 300% more purple",
                            "§7flower pollen.",
                            "§7When collecting a token while using this",
                            "§7collector makes a 10% chance to trigger the token",
                            "§7two times.",
                            "§7Also grants 35% rare fruit chance.",
                            "",
                            "§7Slime that has been mined by these three ferocious",
                            "§7balls also boost the slime picked up by a",
                            "§7whopping 700%, and get multiplied by x2 afterwards.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[ABILITY] §7Breaking a layer effects you with",
                            "§7level II Oozed.",
                            "",
                            "§7§l[ABILITY] §7When coagulated slime layers are broken,",
                            "§7they have a chance to trigger the slimedrops token.",
                            "",
                            "§7§l[ABILITY] §7Breaking a slime layer that has reached",
                            "§7max height gets their drops multiplied by",
                            "§7a factor of x1.85, and has a 10% chance to trigger the",
                            "§7slimedrop ability.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7Spawns a truckload of slime",
                            "§7layers around you, (even more than the regular",
                            "§7coago-baller), §c(watch out, tokens within your",
                            "§crange may be deleted)§7, afterwards, the ability goes.",
                            "§7on cooldown for 60 seconds.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7You also temporary gain the",
                            "§7effect Oozed at level X for 20 seconds, the slowness",
                            "§7stacks, but so does the slime multiplier.",
                            "§7Shares the same cooldown as the first right",
                            "§7click ability."
                    )),
            new Item.Properties().useCooldown(60.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 7, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND, "simple"),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.MAINHAND, "mult"),
                            equipmentAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));

    public static final Item EXPLOSCYTHE_EX = registerItem("exploscythe_ex", properties -> new CollectorItem(properties, 15F, -1.25F, 2.75F,
                    List.of("§7Use this tool and see the world explode.",
                            "",
                            "§7Every swing of this scythe collects multiple layers",
                            "§7of pollen in an extremely cool sprout pattern.",
                            "§7Grants a insane pollen boost of 700%.",
                            "§7Any kind of bomb ability is multiplied by x1.75.",
                            "§7For some reason - green flowers are boosted by a further 400%.",
                            "§7All pollen collected also has a 25% chance to instantly convert.",
                            "§7the pollen which has just been collected.",
                            "§7Grants 35% rare fruit chance.",
                            "§7When collecting a token while using this",
                            "§7collector makes a 10% chance to trigger the token",
                            "§7two times.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[ABILITY] §7Breaking any pollen with this tool grants you",
                            "§7bomb boost II.",
                            "",
                            "§7§l[ABILITY] §7When holding this tool, bomb tokens have a",
                            "§725% chance to spawn another bomb token above it. The second",
                            "§7bomb token acts the same as a normal bomb token. Mega bombs",
                            "§7can only explode again as a smaller bomb.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7RUN AROUND THE FIELD, as the pollen below",
                            "§7you explodes for eight seconds straight. Afterwards, ability goes",
                            "§7on cooldown for 40 seconds",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7When activated, grants you",
                            "§7'Pollen Boost+' X for the next 10 seconds. 'Pollen Boost+'",
                            "§7functions the same as normal Pollen Boost - providing",
                            "§7extra pollen per level.",
                            "§7Shares the same cooldown as the first right click ability."
                    )),
            new Item.Properties().useCooldown(40.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 7, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.BOMB_ABILITY_BONUS, 0.8, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.MAINHAND)
                    ))));

    public static final Item REDSTONE_THINGAMAJIG = registerItem("redstone_thingamajig", properties -> new CollectorItem(properties, 9F, -3F, 2.75F,
                    List.of("§7I dont think you can even understand what you just made.",
                            "",
                            "§7When collecting pollen, break three layers in a square pattern.",
                            "§7Grants a massive pollen boost of 750%.",
                            "§7Somehow, this thingamabob also boosts yellow flowers by 350%.",
                            "§7The pollen collected also has a 25% chance to instantly",
                            "§7convert the pollen collected.",
                            "§7Grants 35% rare fruit chance.",
                            "§7Repeater ability collects 900% more pollen.",
                            "§7When collecting a token while using this",
                            "§7collector makes a 10% chance to trigger the token",
                            "§7two times.",
                            "",
                            "§7§l[ABILITY] §7Can mine yellow petaled flowers indirectly.",
                            "",
                            "§7§l[ABILITY] §7Improves the effectiveness of redstone layers by x3.5.",
                            "§7Additionally multiplies drops beneath redstone layers",
                            "§7depending on the redstone layer type to a greater",
                            "§7extent than the Redstone Doohickey.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[ABILITY] §7Redstone Layers are breakable, and when broken, it",
                            "§7breaks the pollen below the layer, and effects you",
                            "§7with an incrementing amount of the pollen boost effect.",
                            "§7The pollen boost and pollen boost+ effects get refreshed to",
                            "§7last for 25 seconds each time a layer is broken.",
                            "§7Electrical layers breaks extra blocks.",
                            "§7Breaking a redstone layer when having pollen boost X will",
                            "§7instead refresh the pollen boost timer, and start increasing a",
                            "§7secondary effect called 'Pollen Boost+', up to X, which",
                            "§7increases pollen the same way normal Pollen Boost does.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7Gives an effect which lasts for 15 seconds,",
                            "§7redstone tokens collected while the effect is active are activated",
                            "§7twice. The ability can be activated every 30 seconds.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7Right clicking will also crystalise",
                            "§7redstone layers around you in a 7x7 area.",
                            "§7Shares the same cooldown as the first right click ability."
                    )),
            new Item.Properties().useCooldown(30.0F)
                    .component(DataComponents.CAN_BREAK, new AdventureModePredicate(List.of(BlockPredicate.Builder.block().of(BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK), ModBlocks.REDSTONE_LAYER).build())))
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 7.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.REPEATER_ABILITY_BONUS, 9, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, 2.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND)
                    ))));

    public static final Item HYPER_PARABOLIC_SINGULARITY_SCOOPER = registerItem("hyper_parabolic_singularity_scooper", properties -> new CollectorItem(properties, 9.5F, -2.3F, 15F,
                    List.of("§7A tool with unfathomable integratory collecting.",
                            "",
                            "§7Grants 345% more pollen from all sources.",
                            "§7You also get 285% more pollen from white flowers.",
                            "§7Also grants 75% more honey from slime.",
                            "§7And finally, you also have a 30% chance to instantly convert pollen.",
                            "",
                            "§7Mines pollen REALLY fast.",
                            "§7But has a x0.5 chance to spawn seedlings.",
                            "",
                            "§7§l[ABILITY] §7Automatically converts drops into compressed pollen.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY]§7 Effects you with Optimisation II, which",
                            "§7sets your instant conversion chance to 0%, but you get x2 more",
                            "§7pollen and honey from slime for 10 seconds.",
                            "§7Ability has a cooldown of 35 seconds."
                    )),
            new Item.Properties().useCooldown(35.0F)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 3.45, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 2.85, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.75, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.MAINHAND),
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.MAINHAND)
                    ))));

    public static final Item POLLEN_CHARM = registerItem("pollen_charm", properties -> new DescriptionItem(properties,
                    List.of("§7Grants boosts when held in your offhand slot.",
                            "",
                            "§7Grants 30% more pollen.",
                            "§7Also grants 25% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));
    public static final Item GOLDEN_HONEY_CHARM = registerItem("golden_honey_charm", properties -> new DescriptionItem(properties,
                    List.of("§7Grants boosts when held in your offhand slot.",
                            "",
                            "§7Grants 85% more pollen.",
                            "§7Also grants 65% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.85, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.65, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));
    public static final Item PLATINUM_HONEY_CHARM = registerItem("platinum_honey_charm", properties -> new DescriptionItem(properties,
                    List.of("§7Grants boosts when held in your offhand slot.",
                            "",
                            "§7Grants 250% more pollen.",
                            "§7Also grants 250% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 2.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));
    public static final Item PRISMATIC_WAX_CHARM = registerItem("prismatic_wax_charm", properties -> new DescriptionItem(properties,
                    List.of("§7Grants boosts when held in your offhand slot.",
                            "",
                            "§7Grants 650% more pollen.",
                            "§7Also grants 550% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 6.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 5.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));

    public static final Item POLLEN = registerItem("pollen", properties -> new DescriptionItem(properties,
                    List.of("§7Can be exchanged at the hives for 1 honey each.")),
            new Item.Properties().component(ModComponents.POLLEN, 1));
    public static final Item COMPRESSED_POLLEN = registerItem("compressed_pollen", properties -> new DescriptionItem(properties,
                    List.of("§7Can be exchanged at the hives for 16 honey each.")),
            new Item.Properties().component(ModComponents.POLLEN, 16));
    public static final Item SUPER_COMPRESSED_POLLEN = registerItem("super_compressed_pollen", properties -> new DescriptionItem(properties,
                    List.of("§7Can be exchanged at the hives for 256 honey each.")),
            new Item.Properties().component(ModComponents.POLLEN, 256));
    public static final Item SUPER_DUPER_COMPRESSED_POLLEN = registerItem("super_duper_compressed_pollen", properties -> new DescriptionItem(properties,
                    List.of("§7Can be exchanged at the hives for 4,096 honey each.")),
            new Item.Properties().component(ModComponents.POLLEN, 4096));
    public static final Item GOD_POLLEN = registerItem("god_pollen", properties -> new DescriptionItem(properties,
                    List.of("§7Can be exchanged at the hives for 65,536 honey each.")),
            new Item.Properties().component(ModComponents.POLLEN, 65536));
    public static final Item PLATINUM_GOD_POLLEN = registerItem("platinum_god_pollen", properties -> new DescriptionItem(properties,
                    List.of("§7Can be exchanged at the hives for 1,048,576 honey each.")),
            new Item.Properties().component(ModComponents.POLLEN, 1048576));
    //    public static final Item HONEY = registerItem("honey", properties -> new DescriptionItem(properties,
//            List.of("§7Yummy honey, if you have this, the command is still processing.")));
//    public static final Item HONEY_JAR = registerItem("honey_jar", properties -> new DescriptionItem(properties,
//            List.of("§7Condensed honey, if yopropu have this, the command is still processing.")));
//    public static final Item HONEY_CANISTER = registerItem("honey_canister", properties -> new DescriptionItem(properties,
//            List.of("§7Very condensed honey, if you have this, the command is still processing.")));
    public static final Item SLIME_DROPS = registerItem("slime_drops", properties -> new SlimeDropItem(properties,
            List.of("§7Right click to place slime drops on your field at random.",
                    "§7Works better when standing in the middle of a field.")));
    public static final Item ROYAL_JELLY = registerItem("royal_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Use in any of the first three hive slots to roll a random bee.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));
    public static final Item MAJESTIC_JELLY = registerItem("majestic_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Use in any of the first six hive slots to roll a random bee of a higher quality.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));
    public static final Item SACRILEGIOUS_JELLY = registerItem("sacrilegious_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Use in any of the first nine hive slots to roll a random bee of a very high quality.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));
    public static final Item BLASPHEMOUS_JELLY = registerItem("blasphemous_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Use in any of the first twelve hive slots to roll a random bee of an extremely very high quality.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));
    public static final Item EVENTS_JELLY = registerItem("events_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Use in the event bee slot, which contains a variety of special bees.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));
    public static final Item EVOLVED_JELLY = registerItem("evolved_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Can only be used in the first three hive slots!",
                            "§7Hatches into very proficient bees, who take heavy pride in their work.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));
    public static final Item MUTATED_JELLY = registerItem("mutated_jelly", properties -> new DescriptionItem(properties,
                    List.of("§7Can only be used in the first six hive slots!",
                            "§7Hatches into odd, but powerful bees that never miss a day of work.")),
            new Item.Properties().component(ModComponents.JELLY_BIAS, JellyBias.NONE));

    public static final Item MARIO_TOKEN = registerItem("mario_token", properties -> new DescriptionItem(properties,
            List.of("§7Use at the vending machine next to mario to exchange",
                    "§7this token for some goodies.")));

    public static final Item MUTATED_SPIDER_EYE = registerItem("mutated_spider_eye", properties -> new DescriptionItem(properties,
            List.of("§7A heavily mutated spider eye, dropped by mutated spiders.")));
    public static final Item LARGE_BONE = registerItem("large_bone", properties -> new DescriptionItem(properties,
            List.of("§7An unusually large bone, dropped by skeleton guards.")));
    public static final Item PUTRID_FLESH = registerItem("putrid_flesh", properties -> new DescriptionItem(properties,
            List.of("§7Some disgusting flesh, dropped by zombie guards.")));
    public static final Item WITHER_REMAINS = registerItem("wither_remains", properties -> new DescriptionItem(properties,
            List.of("§7Parts of a wither bone, its slowly turning to powder, dropped.",
                    "§7by a wither skeleton guard.")));
    public static final Item PLAGUED_SPIDER_EYE = registerItem("plagued_spider_eye", properties -> new DescriptionItem(properties,
            List.of("§7A venomous spider eye, dropped by plagued spiders.")));
    public static final Item PLATINUM_INGOT = registerItem("platinum_ingot", properties -> new DescriptionItem(properties,
            List.of("§7This feels very familiar... Dropped by the iron fist.")));
    public static final Item FROZEN_FEMUR = registerItem("frozen_femur", properties -> new DescriptionItem(properties,
            List.of("§7Brr, his femur froze. Dropped by stray guards.")));
    public static final Item DRIED_CLOTH = registerItem("dried_cloth", properties -> new DescriptionItem(properties,
            List.of("§7Very, very dusty.")));
    public static final Item ZOGLIN_CAGE = registerItem("zoglin_cage", properties -> new DescriptionItem(properties,
            List.of("§7It was never meant to be.")));

    public static final Item SPROUT_MATTER = registerItem("sprout_matter", properties -> new DescriptionItem(properties,
            List.of("§7A little bit of a sprout, left over after it explodes.")));
    public static final Item STUPID_MATTER = registerItem("stupid_matter", properties -> new DescriptionItem(properties,
            List.of("§7Absolutely useless... Probably.")));

    public static final Item HONEY_PACK = registerItem("honey_pack", properties -> new HoneyPackItem(properties,
            List.of("§7Stores all of your bees, place royal jellies into the Honey",
                    "§7pack to roll a random bee. Unlock new slots by getting higher tiers",
                    "§7of royal jellies.",
                    "§7You can also evict bees with the button next to the item input to",
                    "§7get rid of any item or bee that you don't want in there.")));
    public static final Item HONEY_WORMHOLE = registerItem("honey_wormhole", properties -> new HoneyWormholeItem(properties,
            List.of("§7Provides a huge storage for every item... Except pollen.")), new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).stacksTo(1));
    public static final Item PLATINUM_WORMHOLE = registerItem("platinum_wormhole", properties -> new PlatinumWormholeItem(properties,
            List.of("§7Provides an enormous storage for every item... Except pollen.")), new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).stacksTo(1));
    public static final Item POLLEN_COMPRESSOR = registerItem("pollen_compressor", properties -> new DescriptionItem(properties,
            List.of("§7Automatically compresses sixteen pollen into a compressed pollen.",
                    "§7Compressed pollen can be converted to honey at the hives",
                    "§7just like normal pollen.")), new Item.Properties().stacksTo(1));
    public static final Item SUPER_POLLEN_COMPRESSOR = registerItem("super_pollen_compressor", properties -> new DescriptionItem(properties,
            List.of("§7Automatically compresses sixteen compressed pollen into a super compressed pollen.",
                    "§7Super compressed pollen can be converted to honey at the hives",
                    "§7just like normal pollen.")), new Item.Properties().stacksTo(1));
    public static final Item MULTI_PURPOSE_COMPRESSOR = registerItem("multi_purpose_compressor", properties -> new DescriptionItem(properties,
            List.of("§7The ultimate inventory saver.",
                    "",
                    "§7Combines all of the compressors used to make this item.",
                    "§7Turns sixteen pollen to one compressed pollen.",
                    "§7Turns sixteen compressed pollen to one super compressed",
                    "§7pollen.",
                    "§7Turns sixteen super compressed pollen to one super duper",
                    "§7compressed pollen.",
                    "",
                    "§7Turns 64 of any fruit into its jam type."
            )), new Item.Properties().stacksTo(1));
    public static final Item ALL_PURPOSE_COMPRESSOR = registerItem("all_purpose_compressor", properties -> new DescriptionItem(properties,
            List.of("§7I didnt think it would go this far...",
                    "",
                    "§7Combines all of the compressors used to make this item.",
                    "§7Turns sixteen pollen to one compressed pollen.",
                    "§7Turns sixteen compressed pollen to one super compressed",
                    "§7pollen.",
                    "§7Turns sixteen super compressed pollen to one super duper",
                    "§7compressed pollen.",
                    "§7Turns sixteen super duper compressed pollen to one",
                    "§7god pollen.",
                    "",
                    "§7Turns 64 of any fruit into its jam type."
            )), new Item.Properties().stacksTo(1));
    public static final Item TOTAL_PURPOSE_COMPRESSOR = registerItem("total_purpose_compressor", properties -> new DescriptionItem(properties,
            List.of("§7Okay... This MUST be the final one.",
                    "",
                    "§7Combines all of the compressors used to make this item.",
                    "§7Turns sixteen pollen to one compressed pollen.",
                    "§7Turns sixteen compressed pollen to one super compressed",
                    "§7pollen.",
                    "§7Turns sixteen super compressed pollen to one super duper",
                    "§7compressed pollen.",
                    "§7Turns sixteen super duper compressed pollen to one",
                    "§7god pollen.",
                    "§7Turns sixteen god pollen to one platinum god pollen.",
                    "",
                    "§7Turns 64 of any fruit into its jam type."
            )), new Item.Properties().stacksTo(1));

    public static final Item FRUIT_JAMMER = registerItem("fruit_jammer", properties -> new DescriptionItem(properties,
            List.of("§7Compresses fruits inside your inventory into jam.")));
    public static final Item HONEY_CONDENSER = registerItem("honey_condenser", properties -> new DescriptionItem(properties,
            List.of("§7Condenses honey into jars, though that makes no sense.")));

    public static final Item STRENGTH_TALISMAN = registerItem("strength_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A magical talisman, rewarded by the Coal Miner.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Artificially gives 40% more overall pollen.",
                            "§7Gives you strength I permanently."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("strength_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.4, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item WELL_FED_TALISMAN_MK1 = registerItem("well_fed_talisman_mk1", properties -> new DescriptionItem(properties,
                    List.of("§7The king of all minor buffs.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a measly 1% extra pollen.",
                            "§7Also gives a small 1% chance to double token pickups."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("well_fed_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.01, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.01, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item WELL_FED_TALISMAN_MK2 = registerItem("well_fed_talisman_mk2", properties -> new DescriptionItem(properties,
                    List.of("§7The king of all minor buffs.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a measly 2% extra pollen.",
                            "§7Also gives a small 2% chance to double token pickups."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("well_fed_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.02, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.02, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item WELL_FED_TALISMAN_MK3 = registerItem("well_fed_talisman_mk3", properties -> new DescriptionItem(properties,
                    List.of("§7The king of all minor buffs.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a measly 3% extra pollen.",
                            "§7Also gives a small 3% chance to double token pickups."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("well_fed_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.03, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.03, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item WELL_FED_TALISMAN_MK4 = registerItem("well_fed_talisman_mk4", properties -> new DescriptionItem(properties,
                    List.of("§7The king of all minor buffs.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a measly 4% extra pollen.",
                            "§7Also gives a small 4% chance to double token pickups."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("well_fed_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.04, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.04, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item WELL_FED_TALISMAN_MK5 = registerItem("well_fed_talisman_mk5", properties -> new DescriptionItem(properties,
                    List.of("§7The king of all minor buffs.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a measly 5% extra pollen.",
                            "§7Also gives a small 5% chance to double token pickups."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("well_fed_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.05, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.05, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item IRISH_FAMINE_TALISMAN_OFF = registerItem("irish_famine_talisman_off", properties -> new FamineItem(properties,
                    List.of("§7I can feel the hunger growing...",
                            "§7Grants an effect when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7change the status of the",
                            "§7talisman by right clicking it to disable it",
                            "§7or enable it.",
                            "§7Currently: You can get fruits, the talisman",
                            "§7is inactive.",
                            "§cDo not leave this in your inventory accidentally."
                    )),
            new Item.Properties().stacksTo(1));
    public static final Item IRISH_FAMINE_TALISMAN = registerItem("irish_famine_talisman", properties -> new FamineItem(properties,
                    List.of("§7I can feel the hunger growing...",
                            "§7Grants an effect when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7change the status of the",
                            "§7talisman by right clicking it to disable it",
                            "§7or enable it.",
                            "§7Currently: You no longer get fruits, but still get",
                            "§7rare fruits.",
                            "§cDo not leave this in your inventory accidentally."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("irish_famine"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, -9999, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, -9999, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item IRISH_FAMINE_TALISMAN_ALL = registerItem("irish_famine_talisman_all", properties -> new FamineItem(properties,
                    List.of("§7I can feel the hunger growing...",
                            "§7Grants an effect when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7§l[RIGHT CLICK ABILITY] §7change the status of the",
                            "§7talisman by right clicking it to disable it",
                            "§7or enable it.",
                            "§7Currently: You cannot drop fruits or rare",
                            "§7fruits, worst famine of all...",
                            "§cDo not leave this in your inventory accidentally."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("irish_famine"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, -9999, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, -9999, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, -9999, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item ASWEKKISTANIAN_TALISMAN_MK1 = registerItem("aswekkistanian_talisman_mk1", properties -> new DescriptionItem(properties,
                    List.of("§7What??? Is Aswekkistan even a place?",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 40% more pollen from breaking layers.",
                            "§7And grants 50% more pink pollen.",
                            "§7Also grants 80% more honey from slime.",
                            "§7And finally, grants 0.75% chance to duplicate seedlings"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("aswekkistanian_talisman"), List.of(Beecraft.id("cryptos_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.4, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PINK_POLLEN, 0.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.8, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_DUPE, 0.0075, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item ASWEKKISTANIAN_TALISMAN_MK2 = registerItem("aswekkistanian_talisman_mk2", properties -> new DescriptionItem(properties,
                    List.of("§7What??? Is Aswekkistan even a place?",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 85% more pollen from breaking layers.",
                            "§7And grants 95% more pink pollen.",
                            "§7Also grants 170% more honey from slime.",
                            "§7And finally, grants 1.5% chance to duplicate seedlings"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("aswekkistanian_talisman"), List.of(Beecraft.id("cryptos_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.85, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PINK_POLLEN, 0.95, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 1.7, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_DUPE, 0.015, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item ASWEKKISTANIAN_TALISMAN_MK3 = registerItem("aswekkistanian_talisman_mk3", properties -> new DescriptionItem(properties,
                    List.of("§7What??? Is Aswekkistan even a place?",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 145% more pollen from breaking layers.",
                            "§7And grants 175% more pink pollen.",
                            "§7also grants 130% more red pollen.",
                            "§7Additionally grants 290% more honey from slime.",
                            "§7And finally, grants 2.5% chance to duplicate seedlings"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("aswekkistanian_talisman"), List.of(Beecraft.id("cryptos_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 1.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PINK_POLLEN, 1.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 2.9, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_DUPE, 0.025, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item WEST_TALISMAN_MK1 = registerItem("west_talisman_mk1", properties -> new DescriptionItem(properties,
                    List.of("§7Best talisman in the western hemisphere.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 30% more pollen from breaking layers.",
                            "§7Also grants a 4% chance to double the pollen",
                            "§7that you just collected.",
                            "§7Also increases fruit chances, and chances to",
                            "§7spawn seedlings by 15%."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("west_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.3, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.04, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item WEST_TALISMAN_MK2 = registerItem("west_talisman_mk2", properties -> new DescriptionItem(properties,
                    List.of("§7Best talisman in the western hemisphere.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 60% more pollen from breaking layers.",
                            "§7Also grants a 8% chance to double the pollen",
                            "§7that you just collected.",
                            "§7Also increases fruit chances, and chances to",
                            "§7spawn seedlings by 30%."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("west_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.6, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.08, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, 0.3, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, 0.3, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item WEST_TALISMAN_MK3 = registerItem("west_talisman_mk3", properties -> new DescriptionItem(properties,
                    List.of("§7Best talisman in the western hemisphere.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 100% more pollen from breaking layers.",
                            "§7Also grants a 15% chance to double the pollen",
                            "§7that you just collected.",
                            "§7Also increases fruit chances, and chances to",
                            "§7spawn seedlings by 50%."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("west_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 1, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, 0.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, 0.5, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item ULTIMATE_TALISMAN_MKINF = registerItem("ultimate_talisman_mkinf", properties -> new DescriptionItem(properties,
                    List.of("§7Holy &$?%.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a massive 335% pollen boost.",
                            "§7Also grants a 27% chance to double pollen.",
                            "§7Also grants 75% more blue pollen.",
                            "§7Also makes it so theres a 10% chance to",
                            "§7double token activation.",
                            "§7Chances of getting fruit and spawning seedlings",
                            "§7from pollen is also increased by 50%",
                            "§7And finally, grants 160% more slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("ultimate_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 3.35, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.27, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.1, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, 0.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, 0.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 1.6, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item ULTIMATE_TALISMAN_MKINFSQUARED = registerItem("ultimate_talisman_mkinfsquared", properties -> new DescriptionItem(properties,
                    List.of("§7How does it keep getting better!?!?!.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants a massive 400% pollen boost.",
                            "§7Also grants a 35% chance to double pollen.",
                            "§7Also grants 100% more blue pollen.",
                            "§7Also makes it so theres a 20% chance to",
                            "§7double token activation",
                            "§7Chances of getting fruit & seedlings is also",
                            "§7increased by 85%.",
                            "§7And finally, grants 250% more slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("ultimate_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 4, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.35, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 1, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.2, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.FRUIT_CHANCE, 0.85, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_CHANCE, 0.85, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 2.5, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item CRYPTOS_TALISMAN = registerItem("cryptos_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7For all things weird and nasty.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants you 550% more overall pollen.",
                            "§7Also gives you a 30% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 32% more commonly.",
                            "§7Additionally gives 45% more green pollen.",
                            "§7Additionally gives 45% more purple pollen.",
                            "§7Additionally gives 45% more blue pollen.",
                            "§7Additionally gives 175% more red pollen.",
                            "§7Additionally gives 175% more pink pollen.",
                            "§7Also gives 490% more honey from slime",
                            "§7And grants a 5% chance to trigger a token twice.",
                            "§7And finally... a 2.5% chance to duplicate seedlings."

                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("cryptos_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 5.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.30, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.32, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RED_POLLEN, 1.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PINK_POLLEN, 1.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 4.9, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.05, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_DUPE, 0.025, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item CRYPTOS_TALISMAN_MKINF = registerItem("cryptos_talisman_mkinf", properties -> new DescriptionItem(properties,
                    List.of("§7For all things weird and nasty.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants you 700% more overall pollen.",
                            "§7Also gives you a 35% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 40% more commonly.",
                            "§7Additionally gives 75% more green pollen.",
                            "§7Additionally gives 75% more purple pollen.",
                            "§7Additionally gives 75% more blue pollen.",
                            "§7Additionally gives 250% more red pollen.",
                            "§7Additionally gives 250% more pink pollen.",
                            "§7Also gives 600% more honey from slime",
                            "§7And grants a 7% chance to trigger a token twice.",
                            "§7And finally... a 3% chance to duplicate seedlings."

                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("cryptos_talisman"), List.of(), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 7, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.35, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.4, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RED_POLLEN, 2.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PINK_POLLEN, 2.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 6, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.07, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.SEEDLING_DUPE, 0.03, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item COLLECTION_TALISMAN_MK1 = registerItem("collection_talisman_mk1", properties -> new DescriptionItem(properties,
                    List.of("§7Powered by the determination to collect.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 25% more pollen.",
                            "§7Also grants 35% more blue pollen.",
                            "§7Also grants you 20% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("collection_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.35, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.2, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item COLLECTION_TALISMAN_MK2 = registerItem("collection_talisman_mk2", properties -> new DescriptionItem(properties,
                    List.of("§7Powered by the determination to collect.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 50% more pollen.",
                            "§7Also grants 55% more blue pollen.",
                            "§7Also grants you 40% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("collection_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.55, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.4, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item COLLECTION_TALISMAN_MK3 = registerItem("collection_talisman_mk3", properties -> new DescriptionItem(properties,
                    List.of("§7Powered by the determination to collect.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Grants 75% more pollen.",
                            "§7Also grants 75% more blue pollen.",
                            "§7Also grants you 60% more honey from slime."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("collection_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.6, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item MAD_SCIENTIST_TALISMAN_MK1 = registerItem("mad_scientist_talisman_mk1", properties -> new DescriptionItem(properties,
                    List.of("§7Dr. Atomic's first version of his talisman.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Artificially gives 35% more overall pollen.",
                            "§7Also modifies slime to give 30% more honey.",
                            "§7There is also a 5% chance to double the",
                            "§7pollen you get."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("mad_scientist_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.35, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.05, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.3, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item MAD_SCIENTIST_TALISMAN_MK2 = registerItem("mad_scientist_talisman_mk2", properties -> new DescriptionItem(properties,
                    List.of("§7Dr. Atomic's second version of his talisman.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Artificially gives 70% more overall pollen.",
                            "§7Also modifies slime to give 60% more honey.",
                            "§7There is also a 10% chance to double the",
                            "§7pollen you just got.",
                            "§7There is also a 5% chance to active a",
                            "§7token twice."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("mad_scientist_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.7, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.1, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.6, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.05, AttributeModifier.Operation.ADD_VALUE)
                    ))));
    public static final Item MAD_SCIENTIST_TALISMAN_MK3 = registerItem("mad_scientist_talisman_mk3", properties -> new DescriptionItem(properties,
                    List.of("§7Dr. Atomic's third, and last version of his talisman.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans.",
                            "",
                            "§7Artificially gives 120% more overall pollen.",
                            "§7Also modifies slime to give 100% more honey.",
                            "§7There is also a 15% chance to double the",
                            "§7pollen you just got.",
                            "§7There is also a 10% chance to active a",
                            "§7token twice."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("mad_scientist_talisman"), List.of(Beecraft.id("ultimate_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 1.2, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 1, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.1, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item GRASSLANDS_MOLE_TALISMAN = registerItem("grasslands_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of grasslands moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 30% more overall pollen.",
                            "§7Also gives you a 3% chance to trigger tool",
                            "§7breaking twice."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("grass_lands_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.3, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.03, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item BAMBOO_MOLE_TALISMAN = registerItem("bamboo_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of bamboo moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 50% more overall pollen.",
                            "§7Also gives you a 6% chance to trigger tool",
                            "§7breaking twice.",
                            "§7Additionally gives 25% more green pollen."
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("bamboo_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.5, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.06, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item MUSHROOM_MOLE_TALISMAN = registerItem("mushroom_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of mushroom moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 85% more overall pollen.",
                            "§7Also gives you a 9% chance to trigger tool",
                            "§7breaking twice.",
                            "§7Additionally gives 25% more green pollen.",
                            "§7Additionally gives 25% more purple pollen.",
                            "§7Also gives 50% more honey from slime"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("mushroom_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 0.85, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.09, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.5, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item VOLCANIC_MOLE_TALISMAN = registerItem("volcanic_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of volcanic moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 105% more overall pollen.",
                            "§7Also gives you a 12% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 6% more commonly.",
                            "§7Additionally gives 25% more green pollen.",
                            "§7Additionally gives 25% more purple pollen.",
                            "§7Also gives 50% more honey from slime"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("volcanic_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 1.05, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.12, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.1, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 0.5, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item HYPHAE_MOLE_TALISMAN = registerItem("hyphae_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of hyphae moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 125% more overall pollen.",
                            "§7Also gives you a 15% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 12% more commonly.",
                            "§7Additionally gives 25% more green pollen.",
                            "§7Additionally gives 25% more purple pollen.",
                            "§7Also gives 125% more honey from slime"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("hyphae_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 1.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.15, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.17, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 1.25, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item ICY_MOLE_TALISMAN = registerItem("icy_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of icy moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 185% more overall pollen.",
                            "§7Also gives you a 18% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 16% more commonly.",
                            "§7Additionally gives 25% more green pollen.",
                            "§7Additionally gives 25% more purple pollen.",
                            "§7Additionally gives 25% more blue pollen.",
                            "§7Also gives 125% more honey from slime"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("icy_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 1.85, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.18, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.26, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 1.25, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item SPIKY_MOLE_TALISMAN = registerItem("spiky_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of spiky moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 245% more overall pollen.",
                            "§7Also gives you a 21% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 20% more commonly.",
                            "§7Additionally gives 45% more green pollen.",
                            "§7Additionally gives 45% more purple pollen.",
                            "§7Additionally gives 45% more blue pollen.",
                            "§7Also gives 125% more honey from slime"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("spiky_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 2.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.21, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.38, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 1.25, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item EQUINOX_MOLE_TALISMAN = registerItem("equinox_mole_talisman", properties -> new DescriptionItem(properties,
                    List.of("§7A dirty talisman with the scent of yin yang moles.",
                            "§7Grants boosts when inside your inventory.",
                            "§2Boosts stack with other talismans, §cbut not with",
                            "§cother mole talismans",
                            "",
                            "§7Grants you 400% more overall pollen.",
                            "§7Also gives you a 30% chance to trigger tool",
                            "§7breaking twice.",
                            "§7You also get rare fruits 32% more commonly.",
                            "§7Additionally gives 45% more green pollen.",
                            "§7Additionally gives 45% more purple pollen.",
                            "§7Additionally gives 45% more blue pollen.",
                            "§7Additionally gives 45% more red pollen.",
                            "§7Also gives 200% more honey from slime"
                    )),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.INVENTORY_ITEM_ATTRIBUTES, new InventoryItemAttributes(Beecraft.id("equinox_mole_talisman"), List.of(Beecraft.id("mole_talisman")), List.of(
                            inventoryItemAttribute(ModAttributes.POLLEN, 4.0, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 0.30, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.50, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.GREEN_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.PURPLE_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.BLUE_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.RED_POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE),
                            inventoryItemAttribute(ModAttributes.HONEY_FROM_SLIME, 2, AttributeModifier.Operation.ADD_VALUE)
                    ))));

    public static final Item CONDENSED_FIFTY = registerItem("condensed_fifty_honey", properties -> new DescriptionItem(properties,
            List.of("§7Worth 50 honey when used for crafting.")));
    public static final Item CONDENSED_ONE_THOUSAND = registerItem("condensed_one_thousand_honey", properties -> new DescriptionItem(properties,
            List.of("§7Worth 1000 honey when used for crafting.")));
    public static final Item CONDENSED_FIFTY_THOUSAND = registerItem("condensed_fifty_thousand_honey", properties -> new DescriptionItem(properties,
            List.of("§7Worth 50,000 honey when used for crafting.")));
    public static final Item CONDENSED_ONE_MILLION = registerItem("condensed_one_million_honey", properties -> new DescriptionItem(properties,
            List.of("§7Worth 1,000,000 honey when used for crafting.")));
    public static final Item CONDENSED_FIFTY_MILLION = registerItem("condensed_fifty_million_honey", properties -> new DescriptionItem(properties,
            List.of("§7Worth 50,000,000 honey when used for crafting.")));
    public static final Item CONDENSED_ONE_BILLION = registerItem("condensed_one_billion_honey", properties -> new DescriptionItem(properties,
            List.of("§7Worth 1,000,000,000 honey when used for crafting.")));

    public static final Item WARP_WAND = registerItem("warp_wand", properties -> new WarpWandItem(properties,
                    List.of("§7Use to teleport to the field inscribed by the name.")),
            new Item.Properties().stacksTo(1).component(ModComponents.WAND_SKIN, WandSkin.DEFAULT)
    );
    public static final Item SMALL_DIAMOND_KEY = registerItem("small_diamond_key", properties -> new DescriptionItem(properties,
            List.of("§7Used to magically pass to the Desert Field.")), new Item.Properties().stacksTo(1));
    public static final Item LARGE_DIAMOND_KEY = registerItem("large_diamond_key", properties -> new DescriptionItem(properties,
            List.of("§7Used to magically pass to the Red Desert Field.")), new Item.Properties().stacksTo(1));
    public static final Item SALTY_KEY = registerItem("salty_key", properties -> new DescriptionItem(properties,
            List.of("§7Used to magically pass to the Desert Field, Red Desert Field",
                    "§7and the Salt Spikes Field.")), new Item.Properties().stacksTo(1));
    public static final Item OBSIDIAN_KEY = registerItem("obsidian_key", properties -> new DescriptionItem(properties,
            List.of("§7Used to magically pass to the Desert Field, Red Desert Field,",
                    "§7Salt Spikes Field and the Obsidian Spikes Field.")), new Item.Properties().stacksTo(1));

    public static final Item BEE_SLOT_1 = registerItem("bee_slot_1", properties -> new BeeSlotItem(properties, 0,
            List.of("§7Consume to unlock the first hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_2 = registerItem("bee_slot_2", properties -> new BeeSlotItem(properties, 1,
            List.of("§7Consume to unlock the second hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_3 = registerItem("bee_slot_3", properties -> new BeeSlotItem(properties, 2,
            List.of("§7Consume to unlock the third hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_4 = registerItem("bee_slot_4", properties -> new BeeSlotItem(properties, 3,
            List.of("§7Consume to unlock the fourth hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_5 = registerItem("bee_slot_5", properties -> new BeeSlotItem(properties, 4,
            List.of("§7Consume to unlock the fifth hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_6 = registerItem("bee_slot_6", properties -> new BeeSlotItem(properties, 5,
            List.of("§7Consume to unlock the sixth hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_7 = registerItem("bee_slot_7", properties -> new BeeSlotItem(properties, 6,
            List.of("§7Consume to unlock the seventh hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_8 = registerItem("bee_slot_8", properties -> new BeeSlotItem(properties, 7,
            List.of("§7Consume to unlock the eighth hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_9 = registerItem("bee_slot_9", properties -> new BeeSlotItem(properties, 8,
            List.of("§7Consume to unlock the ninth hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_10 = registerItem("bee_slot_10", properties -> new BeeSlotItem(properties, 9,
            List.of("§7Consume to unlock the tenth hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_11 = registerItem("bee_slot_11", properties -> new BeeSlotItem(properties, 10,
            List.of("§7Consume to unlock the eleventh hive slot inside of the Honey Pack.")));
    public static final Item BEE_SLOT_12 = registerItem("bee_slot_12", properties -> new BeeSlotItem(properties, 11,
            List.of("§7Consume to unlock the twelve hive slot inside of the Honey Pack.")));

    public static final Item BEE_SLOT_13 = registerItem("bee_slot_13", properties -> new BeeSlotItem(properties, 12,
            List.of("§7Consume to unlock the event hive slot inside of the Honey Pack.")));

    public static final Item COPPER_TALISMAN = registerItem("copper_talisman", properties -> new TalismanItem(properties,
            List.of(BonusTypeGroup.POLLEN), List.of(), 0));
    public static final Item IRON_TALISMAN = registerItem("iron_talisman", properties -> new TalismanItem(properties,
            List.of(BonusTypeGroup.POLLEN, BonusTypeGroup.OTHER), List.of(), 1));
    public static final Item GOLD_TALISMAN = registerItem("gold_talisman", properties -> new TalismanItem(properties,
            List.of(BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.OTHER), List.of(), 2));
    public static final Item DIAMOND_TALISMAN = registerItem("diamond_talisman", properties -> new TalismanItem(properties,
            List.of(BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.OTHER),
            List.of(List.of(
                    new EffectBonus(ModMobEffects.LESSER_INSTANT_CONVERSION, 0),
                    new EffectBonus(ModMobEffects.POLLEN_BOOST, 0),
                    new EffectBonus(ModMobEffects.OOZED, 1),
                    new EffectBonus(ModMobEffects.CRIT_CHANCE, 0))),
            3));
    public static final Item EMERALD_TALISMAN = registerItem("emerald_talisman", properties -> new TalismanItem(properties,
            List.of(BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.OTHER, BonusTypeGroup.OTHER),
            List.of(List.of(
                    new EffectBonus(ModMobEffects.LESSER_INSTANT_CONVERSION, 2),
                    new EffectBonus(ModMobEffects.POLLEN_HOUR, 0),
                    new EffectBonus(ModMobEffects.OOZED, 2),
                    new EffectBonus(ModMobEffects.CRIT_CHANCE, 1))),
            4));
    public static final Item NETHERITE_TALISMAN = registerItem("netherite_talisman", properties -> new TalismanItem(properties,
            List.of(BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.POLLEN, BonusTypeGroup.OTHER, BonusTypeGroup.OTHER, BonusTypeGroup.OTHER),
            List.of(List.of(
                    new EffectBonus(ModMobEffects.BOMB_CHAIN, 0),
                    new EffectBonus(ModMobEffects.OOZED, 3),
                    new EffectBonus(ModMobEffects.BOMB_BOOST, 3),
                    new EffectBonus(ModMobEffects.COMPARING, 3),
                    new EffectBonus(ModMobEffects.CRIT_CHANCE, 3))),
            5));


    public static final Item POLLEN_HELMET = registerItem("pollen_helmet", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A basic pollen helmet, covered in honey for some reason.",
                            "",
                            "§7Grants 20% more pollen.",
                            "§7Also grants 10% more pollen from white flowers.",
                            "§7Somehow, you also find fruits, and spawn seedlings",
                            "§7100% more often.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.POLLEN, ArmorType.HELMET), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.FRUIT_CHANCE, 1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, 1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD)
                    ))));
    public static final Item POLLEN_CHESTPLATE = registerItem("pollen_chestplate", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A basic pollen chestplate, covered in honey for some reason.",
                            "",
                            "§7Grants 25% more pollen.",
                            "§7As a bonus, grants infinite resistance I, (mine a pollen block",
                            "§7to activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.POLLEN, ArmorType.CHESTPLATE), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST)
                    ))));
    public static final Item POLLEN_LEGGINGS = registerItem("pollen_leggings", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A pair of basic pollen leggings, covered in honey for some reason.",
                            "",
                            "§7Grants 20% more pollen.",
                            "§7Grants a 5% for bee tokens to trigger twice.",
                            "§7Also grants a +3 bonus drops from seedlings.",
                            "§7Also grants a small, but noticeable 3% instant conversion chance.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.POLLEN, ArmorType.LEGGINGS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.05, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.SEEDLING_BONUS, 3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.03, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS)
                    ))));
    public static final Item POLLEN_BOOTS = registerItem("pollen_boots", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Some basic pollen boots, covered in honey for some reason.",
                            "",
                            "§7Grants 15% more pollen overall.",
                            "§7Also grants 10% more honey from slime.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.POLLEN, ArmorType.BOOTS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET)
                    ))));

    public static final Item GOLDEN_HONEY_HELMET = registerItem("golden_honey_helmet", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A crisp, golden honey helmet, shining in glistening honey.",
                            "",
                            "§7Grants a 75% pollen bonus.",
                            "§7Also grants 40% more pollen from white flowers.",
                            "§7Wearing this also grants a 30% yellow pollen bonus.",
                            "§7On top of that, finding fruits, and spawning",
                            "§7seedlings is 150% easier while while wearing this.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.GOLDEN_HONEY, ArmorType.HELMET), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.75, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 0.4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 0.3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.FRUIT_CHANCE, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD)
                    ))));
    public static final Item GOLDEN_HONEY_CHESTPLATE = registerItem("golden_honey_chestplate", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A crisp, golden honey chestplate, shining in glistening honey.",
                            "",
                            "§7Grants 80% extra pollen",
                            "§7Also grants 35% more green pollen",
                            "§7As a bonus, grants infinite resistance I, (mine a pollen block",
                            "§7to activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.GOLDEN_HONEY, ArmorType.CHESTPLATE), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.80, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 0.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST)
                    ))));
    public static final Item GOLDEN_HONEY_LEGGINGS = registerItem("golden_honey_leggings", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A pair of crisp, golden honey leggings, shining in glistening honey.",
                            "",
                            "§7Grants 55% extra pollen",
                            "§7Grants a 10% for bee tokens to trigger twice.",
                            "§7Also grants 45% more pollen from pink flowers.",
                            "§7Also grants a +6 bonus drops from seedlings.",
                            "§7Also grants a 6% chance to instantly convert pollen to honey.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.GOLDEN_HONEY, ArmorType.LEGGINGS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.55, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.SEEDLING_BONUS, 6, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.06, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS)
                    ))));
    public static final Item GOLDEN_HONEY_BOOTS = registerItem("golden_honey_boots", properties -> new DescriptionItem(
                    properties,
                    List.of("§7A pair of crisp, golden honey boots, shining in glistening honey.",
                            "",
                            "§7Grants 60% more pollen overall.",
                            "§7Also grants 25% more honey from slime.",
                            "§7Pollen from purple flowers are also boosted by 40%.",
                            "§7Also grants infinite speed I, (mine a pollen block to",
                            "§7activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.GOLDEN_HONEY, ArmorType.BOOTS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 0.6, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 0.4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET)
                    ))));

    public static final Item PLATINUM_HONEY_HELMET = registerItem("platinum_honey_helmet", properties -> new DescriptionItem(
                    properties,
                    List.of("§7The shiniest, most glorious helmet ever made.",
                            "",
                            "§7Grants a 250% pollen bonus.",
                            "§7Also grants 150% more honey from slime.",
                            "§7Also grants 70% more pollen from white flowers.",
                            "§7Wearing this also grants a 85% yellow pollen bonus.",
                            "§7This helmet was forged with football helmet technology,",
                            "§7Making it have extra high defence.",
                            "§7On top of that, you find fruits, and spawn seedlings",
                            "§7200% faster when using this helmet.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PLATINUM_HONEY, ArmorType.HELMET), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 0.7, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 0.85, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.FRUIT_CHANCE, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD)
                    ))));
    public static final Item PLATINUM_HONEY_CHESTPLATE = registerItem("platinum_honey_chestplate", properties -> new DescriptionItem(
                    properties,
                    List.of("§7The shiniest, most glorious chestplate ever made.",
                            "",
                            "§7Grants 265% extra pollen",
                            "§7Also grants 150% more honey from slime.",
                            "§7Also grants 85% more green pollen",
                            "§7As a bonus, grants infinite resistance I, (mine a pollen block",
                            "§7to activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PLATINUM_HONEY, ArmorType.CHESTPLATE), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.65, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 0.85, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST)
                    ))));
    public static final Item PLATINUM_HONEY_LEGGINGS = registerItem("platinum_honey_leggings", properties -> new DescriptionItem(
                    properties,
                    List.of("§7The shiniest, most glorious pair of leggings ever made.",
                            "",
                            "§7Grants 210% extra pollen",
                            "§7Also grants 150% more honey from slime.",
                            "§7Grants a 17% for bee tokens to trigger twice.",
                            "§7Also grants 90% more pollen from pink flowers.",
                            "§7Also grants a +9 bonus drops from seedlings.",
                            "§7Also grants a 10% chance to instantly convert pollen to honey.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PLATINUM_HONEY, ArmorType.LEGGINGS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 1.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.17, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.SEEDLING_BONUS, 9, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.1, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS)
                    ))));
    public static final Item PLATINUM_HONEY_BOOTS = registerItem("platinum_honey_boots", properties -> new DescriptionItem(
                    properties,
                    List.of("§7The shiniest, most glorious pair of boots ever made.",
                            "",
                            "§7Grants 265% more pollen overall.",
                            "§7Also grants 200% more honey from slime.",
                            "§7Pollen from purple flowers are also boosted by 90%.",
                            "§7Also grants infinite speed II, (mine a pollen block to",
                            "§7activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PLATINUM_HONEY, ArmorType.BOOTS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 2.65, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 0.9, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 2.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET)
                    ))));

    public static final Item PRISMATIC_WAX_HELMET = registerItem("prismatic_wax_helmet", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Words cant describe the material which this is made from.",
                            "",
                            "§7Grants a 650% pollen bonus.",
                            "§7Also grants 350% more honey from slime.",
                            "§7Also grants 200% more pollen from white flowers.",
                            "§7Wearing this also grants a 200% yellow pollen bonus.",
                            "§7This helmet was forged with football helmet technology,",
                            "§7Making it have extra high defence.",
                            "§7On top of that, you find fruits, and spawn seedlings",
                            "§7350% faster when using this helmet.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PRISMATIC_WAX, ArmorType.HELMET), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 6.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.FRUIT_CHANCE, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD)
                    ))));
    public static final Item PRISMATIC_WAX_CHESTPLATE = registerItem("prismatic_wax_chestplate", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Words cant describe the material which this is made from.",
                            "",
                            "§7Grants 625% extra pollen",
                            "§7Also grants 350% more honey from slime.",
                            "§7Also grants 200% more green pollen",
                            "§7As a bonus, grants infinite resistance II, (mine a pollen block",
                            "§7to activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PRISMATIC_WAX, ArmorType.CHESTPLATE), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 6.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST)
                    ))));
    public static final Item PRISMATIC_WAX_LEGGINGS = registerItem("prismatic_wax_leggings", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Words cant describe the material which this is made from.",
                            "",
                            "§7Grants 535% extra pollen",
                            "§7Also grants 350% more honey from slime.",
                            "§7Grants a 35% for bee tokens to trigger twice.",
                            "§7Also grants 200% more pollen from pink flowers.",
                            "§7Also grants a +20 bonus drops from seedlings.",
                            "§7Also grants a 15% chance to instantly convert pollen to honey.")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PRISMATIC_WAX, ArmorType.LEGGINGS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 5.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 3.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.35, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.PINK_POLLEN, 2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.SEEDLING_BONUS, 20, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS)
                    ))));
    public static final Item PRISMATIC_WAX_BOOTS = registerItem("prismatic_wax_boots", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Words cant describe the material which this is made from.",
                            "",
                            "§7Grants 565% more pollen overall.",
                            "§7Also grants 550% more honey from slime.",
                            "§7Pollen from purple flowers are also boosted by 200%.",
                            "§7Also grants infinite speed III, (mine a pollen block to",
                            "§7activate the effect).")),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.PRISMATIC_WAX, ArmorType.BOOTS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 5.65, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 2.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 5.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET)
                    ))));

    public static final Item CELESTIAL_NECTARITE_HELMET = registerItem("celestial_nectarite_helmet", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Something ungraspable, something unspeakable, you sense the end is near.",
                            "",
                            "§7Grants a 1325% pollen bonus.",
                            "§7Also grants 745% more honey from slime.",
                            "§7Also grants 450% more pollen from white flowers.",
                            "§7Wearing this also grants a 505% yellow pollen bonus.",
                            "§7This helmet was forged with football helmet technology,",
                            "§7Making it have extra high defence.",
                            "§7On top of that, you find fruits, and spawn seedlings",
                            "§7400% faster when using this helmet.",
                            "§7",
                            "§7§l[TIERED-ABILITY] §7Summons celestial rifts around you while in",
                            "§7a field. Standing near the rift will grant you the effect",
                            "§7Rift Phasing, which can level up when your duration",
                            "§7reaches 10 seconds.",
                            "§7Each level of Rift Phasing multiplies ALL of your stats by x1.01.",
                            "§7You have a higher max level of rift phasing the more pieces of",
                            "§7armor you have, with a final cap of level 50, which multiplies",
                            "§7all stats by x1.5.",
                            "§7Additionally, having more armor pieces makes the rifts spawn",
                            "§7significantly faster."
                    )),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.CELESTIAL_NECTARITE, ArmorType.HELMET), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 13.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 7.45, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.WHITE_POLLEN, 4.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 5.05, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.FRUIT_CHANCE, 4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.SEEDLING_CHANCE, 4, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD),
                            equipmentAttribute(ModAttributes.CELESTIAL_TIER, 1.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.HEAD)
                    ))));
    public static final Item CELESTIAL_NECTARITE_CHESTPLATE = registerItem("celestial_nectarite_chestplate", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Something ungraspable, something unspeakable, you sense the end is near.",
                            "",
                            "§7Grants 1475% extra pollen",
                            "§7Also grants 730% more honey from slime.",
                            "§7Also grants 450% more green pollen",
                            "§7And grants 270% more red pollen",
                            "§7As a bonus, grants infinite resistance II, (mine a pollen block",
                            "§7to activate the effect).",
                            "§7",
                            "§7§l[TIERED-ABILITY] §7Summons celestial rifts around you while in",
                            "§7a field. Standing near the rift will grant you the effect",
                            "§7Rift Phasing, which can level up when your duration",
                            "§7reaches 10 seconds.",
                            "§7Each level of Rift Phasing multiplies ALL of your stats by x1.01.",
                            "§7You have a higher max level of rift phasing the more pieces of",
                            "§7armor you have, with a final cap of level 50, which multiplies",
                            "§7all stats by x1.5.",
                            "§7Additionally, having more armor pieces makes the rifts spawn",
                            "§7significantly faster."
                    )),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.CELESTIAL_NECTARITE, ArmorType.CHESTPLATE), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 14.75, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 7.3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 4.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.RED_POLLEN, 2.7, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST),
                            equipmentAttribute(ModAttributes.CELESTIAL_TIER, 1.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.CHEST)
                    ))));
    public static final Item CELESTIAL_NECTARITE_LEGGINGS = registerItem("celestial_nectarite_leggings", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Something ungraspable, something unspeakable, you sense the end is near.",
                            "",
                            "§7Grants 1495% extra pollen",
                            "§7Also grants 890% more honey from slime.",
                            "§7Grants a 50% for bee tokens to trigger twice.",
                            "§7Also grants 415% more pollen from pink flowers.",
                            "§7Also grants 300% more pollen from blue flowers.",
                            "§7Also grants a +30 bonus drops from seedlings.",
                            "§7Also grants a 22% chance to instantly convert pollen to honey.",
                            "§7",
                            "§7§l[TIERED-ABILITY] §7Summons celestial rifts around you while in",
                            "§7a field. Standing near the rift will grant you the effect",
                            "§7Rift Phasing, which can level up when your duration",
                            "§7reaches 10 seconds.",
                            "§7Each level of Rift Phasing multiplies ALL of your stats by x1.01.",
                            "§7You have a higher max level of rift phasing the more pieces of",
                            "§7armor you have, with a final cap of level 50, which multiplies",
                            "§7all stats by x1.5.",
                            "§7Additionally, having more armor pieces makes the rifts spawn",
                            "§7significantly faster."
                    )),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.CELESTIAL_NECTARITE, ArmorType.LEGGINGS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 14.95, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 8.9, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.PINK_POLLEN, 4.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.BLUE_POLLEN, 3, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.SEEDLING_BONUS, 30, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.22, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS),
                            equipmentAttribute(ModAttributes.CELESTIAL_TIER, 1.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.LEGS)
                    ))));
    public static final Item CELESTIAL_NECTARITE_BOOTS = registerItem("celestial_nectarite_boots", properties -> new DescriptionItem(
                    properties,
                    List.of("§7Something ungraspable, something unspeakable, you sense the end is near.",
                            "",
                            "§7Grants 1385% more pollen overall.",
                            "§7Also grants 1015% more honey from slime.",
                            "§7Pollen from purple flowers are also boosted by 650%.",
                            "§7Also grants infinite speed IV, (mine a pollen block to",
                            "§7activate the effect).",
                            "§7",
                            "§7§l[TIERED-ABILITY] §7Summons celestial rifts around you while in",
                            "§7a field. Standing near the rift will grant you the effect",
                            "§7Rift Phasing, which can level up when your duration",
                            "§7reaches 10 seconds.",
                            "§7Each level of Rift Phasing multiplies ALL of your stats by x1.01.",
                            "§7You have a higher max level of rift phasing the more pieces of",
                            "§7armor you have, with a final cap of level 50, which multiplies",
                            "§7all stats by x1.5.",
                            "§7Additionally, having more armor pieces makes the rifts spawn",
                            "§7significantly faster."
                    )),
            ItemUtils.apply(new Item.Properties().component(DataComponents.UNBREAKABLE, Unit.INSTANCE).humanoidArmor(ModArmorMaterials.CELESTIAL_NECTARITE, ArmorType.BOOTS), properties ->
                    ItemUtils.addAttributes(properties, List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 13.85, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 6.5, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 10.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET),
                            equipmentAttribute(ModAttributes.CELESTIAL_TIER, 1.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.FEET)
                    ))));

    public static final Item POLLEN_BELT = registerItem("pollen_belt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.POLLEN_BELT,
                    properties,
                    List.of("§7A basic pollen belt, covered in honey for some reason.", "",
                            "§7Grants 15% more pollen when in your belt slot.",
                            "§7Also grants 5% chance to instantly convert pollen to honey."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 0.15, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.05, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT)
                    ))));

    public static final Item POLLEN_GLOVES = registerItem("pollen_gloves", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.GLOVES, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.POLLEN_GLOVES, properties,
                    List.of("§7A pair of basic pollen gloves, covered in honey for some reason.",
                            "",
                            "§7Grants 15% more pollen when in your gloves slot.",
                            "§7Also grants 4% chance to double the pollen."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 0.15, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.04, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES)
                    ))));

    public static final Item GOLDEN_HONEY_BELT = registerItem("golden_honey_belt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.GOLDEN_HONEY_BELT, properties,
                    List.of("§7A crisp, golden honey belt, shining in glistening honey.",
                            "",
                            "§7Grants 45% more pollen when in your belt slot.",
                            "§7Also grants 10% chance to instantly convert pollen to honey.",
                            "§7And finally, grants a 4% chance to double token pickups."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 0.45, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.04, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.1, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT)
                    ))));
    public static final Item GOLDEN_HONEY_GLOVES = registerItem("golden_honey_gloves", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.GLOVES, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.GOLDEN_HONEY_GLOVES, properties,
                    List.of("§7A pair of crisp, golden honey gloves, shining in glistening honey.",
                            "",
                            "§7Grants 50% more pollen when in your gloves slot.",
                            "§7Also grants 8% chance to double the pollen.",
                            "§7Finally, grants 25% more honey from slime."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 0.5, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.08, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.HONEY_FROM_SLIME, 0.25, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES)
                    ))));

    public static final Item PLATINUM_HONEY_BELT = registerItem("platinum_honey_belt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.PLATINUM_HONEY_BELT, properties,
                    List.of("§7The shiniest, most glorious belt ever made.",
                            "",
                            "§7Grants 210% more pollen when in your belt slot.",
                            "§7Also grants 15% chance to instantly convert pollen to honey.",
                            "§7And finally, grants a 8% chance to double token pickups."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 2.1, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.08, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT)
                    ))));
    public static final Item PLATINUM_HONEY_GLOVES = registerItem("platinum_honey_gloves", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.GLOVES, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.PLATINUM_HONEY_GLOVES, properties,
                    List.of("§7The shiniest, most glorious pair of gloves ever made.",
                            "",
                            "§7Grants 225% more pollen when in your gloves slot.",
                            "§7Also grants 15% chance to double the pollen.",
                            "§7Finally, grants 65% more honey from slime."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 2.25, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.15, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.HONEY_FROM_SLIME, 0.65, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES)
                    ))));

    public static final Item PRISMATIC_WAX_BELT = registerItem("prismatic_wax_belt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.PRISMATIC_WAX_BELT, properties,
                    List.of("§7Words cant describe the material which this is made from.",
                            "",
                            "§7Grants 625% more pollen when in your belt slot.",
                            "§7Also grants 20% chance to instantly convert pollen to honey.",
                            "§7And finally, grants a 20% chance to double token pickups."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 6.25, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.2, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.2, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT)
                    ))));
    public static final Item PRISMATIC_WAX_GLOVES = registerItem("prismatic_wax_gloves", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.GLOVES, SoundEvents.ARMOR_EQUIP_CHAIN, ModEquipmentAssets.PRISMATIC_WAX_GLOVES, properties,
                    List.of("§7Words cant describe the material which this is made from.",
                            "",
                            "§7Grants 645% more pollen when in your gloves slot.",
                            "§7Also grants 35% chance to double the pollen.",
                            "§7Finally, grants 200% more honey from slime."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 6.45, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.DOUBLE_POLLEN_CHANCE, 0.35, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES),
                            paraphernaliaAttribute(ModAttributes.HONEY_FROM_SLIME, 2, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.GLOVES)
                    ))));

    public static final Item INCENDIARY_BOMBSHELL_BELT = registerItem("incendiary_bombshell_belt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.GENERIC_EXPLODE, ModEquipmentAssets.INCENDIARY_BOMBSHELL_BELT, properties,
                    List.of("§7Bro one spark and you dead.",
                            "",
                            "§7Grants 1450% more pollen when in your belt slot.",
                            "§7Also grants 30% chance to instantly convert pollen to honey.",
                            "§7Additionally, grants a 30% chance to double token pickups.",
                            "§7And finally, grants a 3% chance to dupe a seedling once snipped.",
                            "",
                            "§7§l[ABILITY] §7Each collected bomb token grants you one stack of",
                            "§7bomb stack, which stacks to level 100 in total.",
                            "§7Every level of the effect grants you + x1.0025 bomb ability bonus,",
                            "§7up to x1.25. The stack effect lasts for a minute",
                            "§7when refreshed.",
                            "",
                            "§7§l[ABILITY] §7After walking a distance of 350 blocks through pollen,",
                            "§7a random pollen block around you blossoms, guaranteeing 5 rare fruits",
                            "§7to drop the next time it is broken by a tool."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 14.5, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.3, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.3, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.SEEDLING_DUPE, 0.03, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT)
                    ))));
    public static final Item SLIMEGROWTH_SLUDGEBELT = registerItem("slimegrowth_sludgebelt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.ARMOR_EQUIP_WOLF, ModEquipmentAssets.SLIMEGROWTH_SLUDGEBELT, properties,
                    List.of("§7Are your pants wet? No... they are slimy.",
                            "",
                            "§7Grants 765% more pollen when in your belt slot.",
                            "§7Collecting honey from slime is boosted by a further 765%.",
                            "§7Also grants 5% chance to instantly convert pollen to honey.",
                            "§7Additionally, grants a 35% chance to double token pickups.",
                            "§7And finally, grants a 3% chance to dupe a seedling once snipped.",
                            "",
                            "§7Breaking coagulated layers further multiplies the honey",
                            "§7from slime by x1.25.",
                            "",
                            "§7§l[ABILITY] §7Collecting twenty slime-type tokens will",
                            "§7grow the slime around you in a 5x5 area by three layers,",
                            "§7and will further coagulate and sculkify the slime.",
                            "",
                            "§7§l[ABILITY] §7After walking a distance of 350 blocks through pollen,",
                            "§7a random pollen block around you blossoms, guaranteeing 5 rare fruits",
                            "§7to drop the next time it is broken by a tool."
                    )),
            new Item.Properties().component(ModComponents.SLIME_TOKENS, 0)
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 7.65, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.HONEY_FROM_SLIME, 4, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.05, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.35, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.SEEDLING_DUPE, 0.03, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT)
                    ))));
    public static final Item VOLTAIC_ELECTRIBELT = registerItem("voltaic_electribelt", properties -> new ParaphernaliaItem(
                    ParaphernaliaSlot.BELT, SoundEvents.ARMOR_EQUIP_TURTLE, ModEquipmentAssets.VOLTAIC_ELECTRIBELT, properties,
                    List.of("§7Your hips are charged with static electricity.",
                            "",
                            "§7Grants 1390% more pollen when in your belt slot.",
                            "§7Also grants 25% chance to instantly convert pollen to honey.",
                            "§7Additionally, grants a 25% chance to double token pickups.",
                            "§7And finally, grants a 3% chance to dupe a seedling once snipped.",
                            "",
                            "§7Also further enhances redstone layers by increasing their",
                            "§7effectiveness by a further x3.5.",
                            "",
                            "§7§l[ABILITY] §7Introducing the newest tech phenomenon!",
                            "§7Redstolocation! Mine a pollen block to upgrade the redstone",
                            "§7layers above it in a plus shape.",
                            "§7Layers that are not crystallized become crystallized,",
                            "§7otherwise the redstone type moves up a tier.",
                            "§7Having the overclocked effect will cause you to level up",
                            "§7redstone layers in a 3x3 area instead.",
                            "",
                            "§7§l[ABILITY] §7After walking a distance of 350 blocks through pollen,",
                            "§7a random pollen block around you blossoms, guaranteeing 5 rare fruits",
                            "§7to drop the next time it is broken by a tool."
                    )),
            new Item.Properties()
                    .attributes(new ItemAttributeModifiers(List.of(
                            paraphernaliaAttribute(ModAttributes.POLLEN, 13.9, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.INSTANT_CONVERT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.MULTI_TOKEN_ACTIVATE, 0.25, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.SEEDLING_DUPE, 0.03, AttributeModifier.Operation.ADD_VALUE, ParaphernaliaSlot.BELT),
                            paraphernaliaAttribute(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, 2.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, ParaphernaliaSlot.BELT)
                    ))));

    public static final Item JIYGAS_INTELLECTUAL = registerItem("jiygas_intellectual", properties -> new DescriptionItem(properties,
                    List.of("§7Holding this makes you feel like a real piece of redstone.",
                            "",
                            "§7Grants 1345% more pollen.",
                            "§7Grants 455% more yellow pollen.",
                            "§7Grants 375% more blue pollen.",
                            "§7Grants 380% more red pollen.",
                            "§7Also grants +25% more rare fruit chance.",
                            "§7Redstone layers are also 400% as effective.",
                            "§7The additive repeater bonus is also multiplied by x2.0.",
                            "",
                            "§7Additionally, there is a 20% chance of redstone tokens",
                            "§7triggering twice.",
                            "",
                            "§7§l[ABILITY] §7Every 64th repeater token summons pistons which",
                            "§7concentrate some blocks around the field you are in.",
                            "§7Concentrated pollen blocks produce x20 pollen from repeaters",
                            "§7and always stay at max height."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 13.45, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.YELLOW_POLLEN, 4.55, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.BLUE_POLLEN, 3.75, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.RED_POLLEN, 3.80, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.REPEATER_ABILITY_BONUS, 1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS, 4.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE, 0.2, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));
    public static final Item BIOFILM_NUCLEOTIDE = registerItem("biofilm_nucleotide", properties -> new DescriptionItem(properties,
                    List.of("§7Look at it spin! Its like, spinning and stuff...",
                            "",
                            "§7Grants 315% more pollen.",
                            "§7Also grants 565% more purple pollen.",
                            "§7Also grants 805% more honey from slime.",
                            "§7Also grants +25% more rare fruit chance.",
                            "",
                            "§7Purple flowers boost slime by x2.5 instead of x2.",
                            "",
                            "§7§l[ABILITY] §7After picking up 48 coagulated slime tokens",
                            "§7the ability activates which sucks up all the slime on the field",
                            "§7and condenses it into a giant 2x2x2 square of sludge.",
                            "§7The sludge's value is worth ALL of the slime collected,",
                            "§7multiplied by x3."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 3.15, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.PURPLE_POLLEN, 5.65, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.HONEY_FROM_SLIME, 8.05, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));
    public static final Item STEELCASEMENT_CORE = registerItem("steelcasement_core", properties -> new DescriptionItem(properties,
                    List.of("§7Careful, don't clo-, well that does it.",
                            "",
                            "§7Grants 1295% more pollen.",
                            "§7Also grants 425% more green pollen.",
                            "§7Also grants 405% more blue pollen.",
                            "§7Also grants 380% more red pollen.",
                            "§7Also grants +25% more rare fruit chance.",
                            "",
                            "§7Also guarantees that your tool breaks pollen twice.",
                            "",
                            "§7§l[ABILITY] §7Every cumulative 120 seconds of gunpowderful",
                            "§7gained engulfs the entire field in steel, which reduces",
                            "§7the amount of pollen broken by all sources by 50%, but",
                            "§7multiplies bomb abilities by x3."
                    )),
            new Item.Properties().stacksTo(1)
                    .attributes(new ItemAttributeModifiers(List.of(
                            equipmentAttribute(ModAttributes.POLLEN, 12.95, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.GREEN_POLLEN, 4.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.BLUE_POLLEN, 4.05, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.RED_POLLEN, 3.80, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.MULTI_TOOL_ACTIVATE, 1.0, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND),
                            equipmentAttribute(ModAttributes.RARE_FRUIT_CHANCE, 0.25, AttributeModifier.Operation.ADD_VALUE, EquipmentSlot.OFFHAND)
                    ))));

    public static final Item BASIC_BEE_ICON = registerItem("basic_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§8COMMON",
                    "§7Spawns no tokens. But still collects pollen.")));
    public static final Item HANK_BEE_ICON = registerItem("hank_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§8COMMON",
                    "§7Spawns a bomb token, which collects pollen in a plus pattern.")));
    public static final Item SLIME_BEE_ICON = registerItem("slime_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§6AMAZING",
                    "§7Can spawn slime tokens, which activate the slimedrop ability.",
                    "",
                    "§7Slimedrop ability makes it rain down ten slimedrops onto the field.",
                    "§7Slime layers can stack up to eight layers.")));
    public static final Item BOOST_BEE_ICON = registerItem("boost_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2GREAT",
                    "§7Can spawn boost tokens, which grants 15% more pollen",
                    "§7per token, up to 150%, (Effect lasts for 15 seconds).")));
    public static final Item SPEED_BEE_ICON = registerItem("speed_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§8COMMON",
                    "§7Can spawn speed tokens, which gives you the",
                    "§7speed effect, up to speed V at five tokens, (Effect lasts for 15 seconds).",
                    "",
                    "§7This bee also collects pollen at a faster rate than a normal bee.")));
    public static final Item REDSTONE_BEE_ICON = registerItem("redstone_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2GREAT",
                    "§7Can spawn redstone tokens, which spawns a cloud of redstone",
                    "§7layers, which makes pollen grow twice as fast.",
                    "",
                    "§7The layers also makes the pollen below it drop x1.5 more pollen.",
                    "",
                    "§7Redstone tokens used beneath a layer are also boosted.")));
    public static final Item DEMO_BEE_ICON = registerItem("demo_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§6AMAZING",
                    "§7Can spawn two different tokens, being",
                    "§7a normal bomb, and a gunpowdery token, which",
                    "§7makes you explode for a short time.",
                    "§7The effect's time left is additive with each token pickup.",
                    "§7Picking up bomb tokens with the effect heavily",
                    "§7boosts the bomb token into a super bomb.")));
    public static final Item REPEATER_BEE_ICON = registerItem("repeater_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§6AMAZING",
                    "§7Can spawn a repeater token, which breaks the",
                    "§7pollen below adjacent redstone layers.")));
    public static final Item FLOWER_BEE_ICON = registerItem("flower_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§6AMAZING",
                    "§7Can spawn lesser instant conversion tokens which",
                    "§7grant the player a chance to instant convert pollen, up to the",
                    "§7max lesser instant conversion V")));
    public static final Item COAGULATED_BEE_ICON = registerItem("coagulated_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dINCREDIBLE",
                    "§7Can spawn coagulated tokens, which tries to",
                    "§7convert nearby slime layers to coagulated slime layers.")));
    public static final Item KAMIKAZE_BEE_ICON = registerItem("kamikaze_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dINCREDIBLE",
                    "§7Can spawn two different tokens, being a regular bomb,",
                    "§7and a bomb boost token, which makes bombs,",
                    "§7and all bomb effects (like gunpowdery) trigger",
                    "§7multiple times.")));
    public static final Item TURBO_BEE_ICON = registerItem("turbo_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dINCREDIBLE",
                    "§7Can spawn two different tokens: speed tokens, and",
                    "§7boost tokens, the bee itself also collects faster than",
                    "§7a normal bee.")));
    public static final Item MANLY_BEE_ICON = registerItem("manly_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dINCREDIBLE",
                    "§7Doesn't spawn any tokens, but when collecting",
                    "§7pollen, it breaks extra pollen, this bee also",
                    "§7breaks faster than most bees.")));
    public static final Item COMPARATOR_BEE_ICON = registerItem("comparator_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dINCREDIBLE",
                    "§7This bee can spawn two different tokens, electric tokens",
                    "§7and comparator tokens.",
                    "§7Electric tokens spawn electric layers which function as",
                    "§7an upgraded version of a redstone layer. They can also",
                    "§7help repeater pulses arc over one block gaps. Comparator",
                    "§7tokens give you a chance to trigger redstone tokens twice",
                    "§7at a max of level V.")));

    public static final Item ATOMIC_BEE_ICON = registerItem("atomic_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§bOUTSTANDING",
                    "§7Can spawn atomic tokens, which spawns atomic",
                    "§7layers when picked up. Atomic Layers boost",
                    "§7the pollen beneath it by two times if its white,",
                    "§7and by three times if the flower isn't white.")));
    public static final Item FORMIDI_BOMB_BEE_ICON = registerItem("formidi_bomb_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§bOUTSTANDING",
                    "§7Can spawn a bomb chaning token, which gives you",
                    "§7the bomb chaining effect. Picking up bombs while",
                    "§7under the effect levels up the effect. Reaching",
                    "§7level X, or making the effect run out, causes",
                    "§7an explosion proportionate to the level of the effect.")));
    public static final Item NOTE_BLOCK_BEE_ICON = registerItem("note_block_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§bOUTSTANDING",
                    "§7Can spawn crit chance tokens, which boost your",
                    "§7crit chance. Up to level five, making a 25%",
                    "§7chance to crit a pollen collection.",
                    "§7A crit doubles pollen and instantly converts it to honey.")));
    public static final Item CRYSTAL_BEE_ICON = registerItem("crystal_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§bOUTSTANDING",
                    "§7Spawns crystal tokens, which convert the redstone",
                    "§7and electric layers above the token in a 5x5 area",
                    "§7into crystal layers, which give an increased pollen drops.")));
    public static final Item OOZED_BEE_ICON = registerItem("oozed_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§bOUTSTANDING",
                    "§7Can spawn either - slimedrop tokens, or oozed tokens.",
                    "§7Oozing tokens can stack to V, and gives you a",
                    "§7small speed reduction, but grants you x1.35 slime per level,",
                    "§7up to x2.75 at level V")));

    public static final Item MONSOON_BEE_ICON = registerItem("monsoon_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Doesn't spawn any tokens, but whenever this bee",
                    "§7collects, it grows the flowers around the collection spot",
                    "§7in a circular area by quite a lot.",
                    "§7This bee collects extremely fast!")));
    public static final Item MISSING_TEXTURE_BEE_ICON = registerItem("missing_texture_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Can spawn any token from a certain token pool.",
                    "§7Has a 100% chance of spawning a token after",
                    "§7collecting pollen. This bee collects extremely fast")));
    public static final Item CLOCKWORK_BEE_ICON = registerItem("clockwork_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Spawns two different tokens: speed tokens, and",
                    "§7haste tokens. Haste tokens give you haste V for 15 seconds.",
                    "§7Speed tokens can stack up to five, to get the speed V.")));
    public static final Item MICROWAVED_BEE_ICON = registerItem("microwaved_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Spawns boost, speed and crit chance tokens, at higher rates",
                    "§7than any other bee. Collects relatively fast.")));
    public static final Item BLOSSOM_BEE_ICON = registerItem("blossom_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Spawns blossom tokens. The blossoming effect can stack",
                    "§7up to V and grants +4% fruit chance per level which",
                    "§7lasts for 10 seconds.",
                    "§7Collects relatively fast.")));
    public static final Item EXHAUSTED_BEE_ICON = registerItem("exhausted_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Spawns fatigue tokens. Having any level of fatigue",
                    "§7makes you have mining fatigue I, but it grants an",
                    "§7additional effect: Fatigue Empowerment, which can stack",
                    "§7to V and grants +1% multi token activation chance",
                    "§7for 20 seconds.",
                    "§7Collects really slow.")));
    public static final Item COINFLIP_BEE_ICON = registerItem("coinflip_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§2EVENT",
                    "§7Spawns coinflip tokens, which can either roll heads",
                    "§7or tails. Rolling heads will grant x1.1 overall pollen",
                    "§7and honey from slime. Rolling tails will grant x0.9",
                    "§7overall pollen and honey from slime, both will last",
                    "§7five seconds each.",
                    "§7Collects relatively slow.")));

    public static final Item BOTE_BLOOST_BEE_ICON = registerItem("bote_bloost_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§aE§bV§aO§bL§aV§bE§aD",
                    "§7Can spawn two different tokens, boost",
                    "§7and crit-chance. This bee also collects much",
                    "§7quicker than other bees.")));
    public static final Item POWER_ROD_BEE_ICON = registerItem("power_rod_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§aE§bV§aO§bL§aV§bE§aD",
                    "§7Can spawn two different tokens, electric",
                    "§7and atomic. This bee can also collect faster",
                    "§7than other bees.")));
    public static final Item QUASAR_BEE_ICON = registerItem("quasar_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§aE§bV§aO§bL§aV§bE§aD",
                    "§7Can only spawn quasar tokens.",
                    "§7Quasar tokens search for the pollen blocks",
                    "§7with the most pollen on them, and break all",
                    "§7of their layers. Having gunpowderful",
                    "§7causes the quasar effeect to happen to",
                    "§7more blocks.")));
    public static final Item SLUDGE_BEE_ICON = registerItem("sludge_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§aE§bV§aO§bL§aV§bE§aD",
                    "§7Can spawn slime and sludge tokens.",
                    "§7Sludge tokens take the slime in a 7x7 area around",
                    "§7it and compact it into a single dense sludge block.",
                    "§7",
                    "§7Slime absorbed by the sludge is multiplied by x10.",
                    "§7",
                    "§7You can absorb other sludge blocks to combine them",
                    "§7together to create sludge blocks with a higher value.",
                    "§7",
                    "§7The value of the sludge block is dependant on the value",
                    "§7of the slime WHEN you compacted it, not when you mined ",
                    "§7the sludge. (E.g.: having Oozed V when you absorb is more",
                    "§7important rather than when you break the sludge."
            )));

    public static final Item DETONATOR_BEE_ICON = registerItem("detonator_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dM§cU§dT§cA§dT§cE§dD",
                    "§7Spawns gunpowderful and combustable tokens.",
                    "§7Combustable tokens converts all of your current seconds",
                    "§7of your gunpowderful effect in to combustable, which",
                    "§7makes bomb tokens work even better, and breaks even more",
                    "§7pollen beneath you."
            )));
    public static final Item IONIZED_BEE_ICON = registerItem("ionized_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dM§cU§dT§cA§dT§cE§dD",
                    "§7Spawns ionizing tokens, which act similar to repeater tokens",
                    "§7but can break a total of 32 blocks instead of 24 blocks.",
                    "§7Additionally, it can jump inbetween redstone layers.",
                    "§7When jumping between redstone layers, it creates a purple",
                    "§7spark, which breaks pollen and multiplies the broken",
                    "§7pollen by x10."
            )));
    public static final Item SCULK_BEE_ICON = registerItem("sculk_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dM§cU§dT§cA§dT§cE§dD",
                    "§7Spawns slime and sculk tokens.",
                    "§7Sculk tokens give you an effect - sculkified.",
                    "§7While you are sculkified, you convert nearby slime layers",
                    "§7in to sculkified layers (layers can be both coagulated and",
                    "§7sculkified).",
                    "§7Sculkified slime layers grant x1.5 more honey from slime."
            )));
    public static final Item UNIFORM_BEE_ICON = registerItem("uniform_bee_icon", properties -> new DescriptionItem(properties,
            List.of("§dM§cU§dT§cA§dT§cE§dD",
                    "§7Spawn uniform tokens.",
                    "§7Uniform tokens averages out your stats, by converting",
                    "§7your pollen stats in to miscilanious stats.",
                    "§7It converts 2% of your stats over per level, up to 10%."
            )));

    public static final Item OAK_APPLE = registerItem("oak_apple", properties -> new DescriptionItem(properties,
            List.of("§7An oak apple, gotten in the Plains Field.")));
    public static final Item APRICOT = registerItem("apricot", properties -> new DescriptionItem(properties,
            List.of("§7An apricot, gotten in the Birch Field.")));
    public static final Item ELDERBERRIES = registerItem("elderberries", properties -> new DescriptionItem(properties,
            List.of("§7Some elderberries, gotten in the Taiga Field.")));
    public static final Item GRAPES = registerItem("grapes", properties -> new DescriptionItem(properties,
            List.of("§7Some grapes, gotten in the Dark Oak Field.")));
    public static final Item OLIVE = registerItem("olive", properties -> new DescriptionItem(properties,
            List.of("§7An olive, gotten in the Acacia Field.")));
    public static final Item BANANA = registerItem("banana", properties -> new DescriptionItem(properties,
            List.of("§7A banana, gotten in the Jungle Field.")));
    public static final Item FIG = registerItem("fig", properties -> new DescriptionItem(properties,
            List.of("§7A fig, gotten in the Azalea Field.")));
    public static final Item CHERRIES = registerItem("cherries", properties -> new DescriptionItem(properties,
            List.of("§7Some cherries, gotten in the Cherry Field.")));
    public static final Item AVOCADO = registerItem("avocado", properties -> new DescriptionItem(properties,
            List.of("§7An avocado, gotten in the Bamboo Field.")));
    public static final Item RAISINS = registerItem("raisins", properties -> new DescriptionItem(properties,
            List.of("§7Some raisins, gotten in the Mangrove Field.")));
    public static final Item SQUASH = registerItem("squash", properties -> new DescriptionItem(properties,
            List.of("§7A squash, gotten in the Mushroom Field.")));
    public static final Item GUAVA = registerItem("guava", properties -> new DescriptionItem(properties,
            List.of("§7A guava, gotten in the Volcano Field.")));
    public static final Item MULTI_HYPHAE = registerItem("multi_hyphae", properties -> new DescriptionItem(properties,
            List.of("§7Some multi-hyphae, gotten in the Nether Mushroom Fields.")));
    public static final Item PEAR = registerItem("pear", properties -> new DescriptionItem(properties,
            List.of("§7A pear, gotten in the Pale Garden Field.")));
    public static final Item PLUM = registerItem("plum", properties -> new DescriptionItem(properties,
            List.of("§7A plum, gotten in the Tundra Field.")));
    public static final Item BEANS = registerItem("beans", properties -> new DescriptionItem(properties,
            List.of("§7Some beans, gotten in the Ice Spikes Field.")));
    public static final Item PICKLE = registerItem("pickle", properties -> new DescriptionItem(properties,
            List.of("§7A pickle, gotten in the Desert Field.")));
    public static final Item AUBERGINE = registerItem("aubergine", properties -> new DescriptionItem(properties,
            List.of("§7A aubergine, gotten in the Red Desert Field.")));
    public static final Item CAYENNE_PEPPER = registerItem("cayenne_pepper", properties -> new DescriptionItem(properties,
            List.of("§7A cayenne pepper, gotten in the Salt Spikes Field.")));
    public static final Item HABANERO_PEPPER = registerItem("habanero_pepper", properties -> new DescriptionItem(properties,
            List.of("§7A habanero pepper, gotten in the Obsidian Spikes Field.")));
    public static final Item TANGERINE = registerItem("tangerine", properties -> new DescriptionItem(properties,
            List.of("§7A tangerine, gotten in the Multi-Hive Field.")));
    public static final Item SLIME_WAD = registerItem("slime_wad", properties -> new DescriptionItem(properties,
            List.of("§7A piece of slime that was left after someone used a slimedrop.")));
    public static final Item MOLE_RESIDUE = registerItem("mole_residue", properties -> new MoleNamedItem(properties,
            List.of(
                    "§7Extracted mole essence.",
                    "§7It's pointing to the local blackstone structure.",
                    "§7(look at its little pointy finger)"
            )), new Item.Properties().component(ModComponents.MOLE_TYPE, MoleType.GRASSLANDS));
    public static final Item MOLE = registerItem("mole", properties -> new MoleNamedItem(properties,
                    List.of("§7He's just mole.",
                            "§7And you should stuff him in the converter.")),
            new Item.Properties().stacksTo(1).component(ModComponents.MOLE_TYPE, MoleType.GRASSLANDS));

    public static final Item POMEGRANATE = registerItem("pomegranate", properties -> new DescriptionItem(properties,
            List.of("§7A pomegranate, a rare fruit that can be obtained in",
                    "§7the Plains, Birch and Taiga Fields.")));
    public static final Item PAPAYA = registerItem("papaya", properties -> new DescriptionItem(properties,
            List.of("§7A papaya, a rare fruit that can be obtained in",
                    "§7the Dark Oak, Acacia and Azalea Fields.")));
    public static final Item DRAGONFRUIT = registerItem("dragonfruit", properties -> new DescriptionItem(properties,
            List.of("§7A dragonfruit, a rare fruit that can be obtained in",
                    "§7the Jungle, Cherry and Bamboo Fields.")));
    public static final Item STARFRUIT = registerItem("starfruit", properties -> new DescriptionItem(properties,
            List.of("§7A starfruit, a rare fruit that can be obtained in",
                    "§7the Mangrove, Mushroom, Volcano and Multi-Hyphae Fields.")));
    public static final Item RAMBUTAN = registerItem("rambutan", properties -> new DescriptionItem(properties,
            List.of("§7A rambutan, a rare fruit that can be obtained in",
                    "§7the Tundra, Ice Spikes Fields, Desert and Red Desert Fields.")));
    public static final Item DURIAN = registerItem("durian", properties -> new DescriptionItem(properties,
            List.of("§7A durian, a rare fruit that can be obtained in",
                    "§7the Pale Garden, Salt Spikes and Obsidian Spikes Fields.")));
    public static final Item PASSIONFRUIT = registerItem("passionfruit", properties -> new DescriptionItem(properties,
            List.of("§7A passionfruit, a rare fruit that can be obtained in",
                    "§7the Multi-Hive Field.")));

    public static final Item OAK_APPLE_JAM = registerItem("oak_apple_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some oak apple jam, made from 64 oak apples.")));
    public static final Item APRICOT_JAM = registerItem("apricot_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some apricot jam, made from 64 apricots.")));
    public static final Item ELDERBERRY_JAM = registerItem("elderberry_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some elderberry jam, made from 64 elderberries.")));
    public static final Item GRAPE_JAM = registerItem("grape_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some grape jam, made from 64 grapes.")));
    public static final Item OLIVE_JAM = registerItem("olive_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some olive jam, made from 64 olives.",
                    "§7This is disgusting.")));
    public static final Item BANANA_JAM = registerItem("banana_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some banana jam, made from 64 bananas.")));
    public static final Item FIG_JAM = registerItem("fig_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some fig jam, made from 64 fig.")));
    public static final Item CHERRIES_JAM = registerItem("cherries_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some cherry jam, made from 64 cherries.")));
    public static final Item AVOCADO_JAM = registerItem("avocado_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some avocado jam, made from 64 avocado.")));
    public static final Item RAISIN_JAM = registerItem("raisin_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some raisin jam, made from 64 raisins.",
                    "§7Who the hell eats this.")));
    public static final Item SQUASH_JAM = registerItem("squash_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some squash jam, made from 64 squashes.")));
    public static final Item GUAVA_JAM = registerItem("guava_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some guava jam, made from 64 guavas.")));
    public static final Item MULTI_HYPHAE_JAM = registerItem("multi_hyphae_jam", properties -> new DescriptionItem(properties,
                    List.of("§7Some multi-hyphae jam, made from 64 multi-hyphaes.",
                            "§cThis is poison.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.MULTI_HYPHAE_JAM));
    public static final Item PEAR_JAM = registerItem("pear_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some pear jam, made from 64 pears.")));
    public static final Item PLUM_JAM = registerItem("plum_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some plum jam, made from 64 plums.")));
    public static final Item BEANS_JAM = registerItem("beans_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some beans jam, made from 64 beans.")));
    public static final Item PICKLE_JAM = registerItem("pickle_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some pickle jam, made from 64 pickles.",
                    "§7Mmm, pickle juices.")));
    public static final Item AUBERGINE_JAM = registerItem("aubergine_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some aubergine jam, made from 64 aubergine.",
                    "§7Sounds like a springy trap.")));
    public static final Item CAYENNE_PEPPER_JAM = registerItem("cayenne_pepper_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some cayenne pepper jam, made from 64 cayenne peppers.")));
    public static final Item HABANERO_PEPPER_JAM = registerItem("habanero_pepper_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some habanero pepper jam, made from 64 habanero peppers.")));
    public static final Item TANGERINE_JAM = registerItem("tangerine_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some tangerine jam, made from 64 tangerines.")));
    public static final Item UNUSUALLY_LARGE_SLIME_CHUNK = registerItem("unusually_large_slime_chunk", properties -> new DescriptionItem(properties,
            List.of("§7Making this seems kind of like a waste, but you gotta.",
                    "§7do whatever it takes to complete quests I guess.")));

    public static final Item POMEGRANATE_JAM = registerItem("pomegranate_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some pomegranate jam, you might be able to use this",
                    "§7to make some magical things.")));
    public static final Item PAPAYA_JAM = registerItem("papaya_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some papaya jam, you might be able to use this",
                    "§7to make some magical things.")));
    public static final Item DRAGONFRUIT_JAM = registerItem("dragonfruit_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some dragonfruit jam, you might be able to use this",
                    "§7to make some magical things.")));
    public static final Item STARFRUIT_JAM = registerItem("starfruit_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some starfruit jam, you might be able to use this",
                    "§7to make some magical things.")));
    public static final Item RAMBUTAN_JAM = registerItem("rambutan_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some rambutan jam, you might be able to use this",
                    "§7to make some magical things.")));
    public static final Item DURIAN_JAM = registerItem("durian_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some durian jam, you might be able to use this",
                    "§7to make some magical things.")));
    public static final Item PASSIONFRUIT_JAM = registerItem("passionfruit_jam", properties -> new DescriptionItem(properties,
            List.of("§7Some passionfruit jam, you might be able to use this",
                    "§7to make some magical things.")));

    public static final Item RARIUM_HYPERMIX = registerItem("rarium_hypermix", properties -> new DescriptionItem(properties,
            List.of("§7Makes you feel rambunctious, exuberant and quite possibly, boisterous")));

    public static final Item WHITE_POWDER = registerItem("white_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of white powder (don't ask for its exact recipe).",
                            "§7Grants 100% more white pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.WHITE_POWDER));
    public static final Item YELLOW_POWDER = registerItem("yellow_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of yellow powder (kinda smells like fish).",
                            "§7Grants 100% more yellow pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.YELLOW_POWDER));
    public static final Item GREEN_POWDER = registerItem("green_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of green powder (looks like poison).",
                            "§7Grants 100% more green pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.GREEN_POWDER));
    public static final Item PINK_POWDER = registerItem("pink_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of pink powder (reminds you of forbidden things).",
                            "§7Grants 100% more pink pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.PINK_POWDER));
    public static final Item PURPLE_POWDER = registerItem("purple_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of purple powder (I ate the this part of the description).",
                            "§7Grants 100% more purple pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.PURPLE_POWDER));
    public static final Item BLUE_POWDER = registerItem("blue_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of blue powder (Its slowly disintegrating).",
                            "§7Grants 100% more blue pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.BLUE_POWDER));
    public static final Item RED_POWDER = registerItem("red_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of red powder (When my eyes turn run, RED).",
                            "§7Grants 100% more red pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.RED_POWDER));
    public static final Item ORANGE_POWDER = registerItem("orange_powder", properties -> new DescriptionItem(properties,
                    List.of("§7A little bit of orange powder (You're so orange...).",
                            "§7Grants 100% more orange pollen for 10 minutes when consumed.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.ORANGE_POWDER));
    public static final Item RAINBOW_SMOOTHIE = registerItem("rainbow_smoothie", properties -> new DescriptionItem(properties,
                    List.of("§7A smoothie, tastes like silicon.",
                            "§7Grants 150% more overall pollen for 15 minutes when consumed.",
                            "§7Effect stacks with other consumable items.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.RAINBOW_SMOOTHIE));
    public static final Item EVIL_MIX = registerItem("evil_mix", properties -> new DescriptionItem(properties,
                    List.of("§7A devilish mix of random rare mob parts, smells like cotton candy.",
                            "§7Grants a temporary 10% chance to trigger tokens twice.",
                            "§7Also grants a 7% chance to double pollen.",
                            "§7And finally, grants 25% more honey from slime.",
                            "§7All of these effects last for 10 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.EVIL_MIX));
    public static final Item SUPER_EVIL_MIX = registerItem("super_evil_mix", properties -> new DescriptionItem(properties,
                    List.of("§7An even more devilish mix, jam-packed with nutrients (apparently).",
                            "§7Grants a temporary 20% chance to trigger tokens twice.",
                            "§7Also grants a 15% chance to double pollen.",
                            "§7And finally, grants 55% more honey from slime.",
                            "§7All of these effects last for 15 minutes.",
                            "§cEffect does not stack with the Evil Mix effect.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.SUPER_EVIL_MIX));
    public static final Item DASTARDLY_DAIQUIRI = registerItem("dastardly_daiquiri", properties -> new DescriptionItem(properties,
                    List.of("§7A fruity daiquiri, even if its not made from fruits.",
                            "§7Grants x1.5 more fruit chance.",
                            "§7Also increases seedling spawn rates by double.",
                            "§7And finally, grants +6 bonus drops from seedlings.",
                            "§7This effect lasts for 10 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.DASTARDLY_DAIQUIRI));
    public static final Item TREACHEROUS_TONIC = registerItem("treacherous_tonic", properties -> new DescriptionItem(properties,
                    List.of("§7An diabolical mix that is mostly hot chocolate.",
                            "§7Grants x1.65 more fruit chance.",
                            "§7Also grants +65% more rare fruit chance.",
                            "§7Also increases seedling spawn rates by double.",
                            "§7And grants +9 bonus drops from seedlings.",
                            "§7This effect lasts for 15 minutes.",
                            "§cEffect does not stack with the Dastardly Daiquiri effect.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.TREACHEROUS_TONIC));
    public static final Item COCA_COLA = registerItem("coca_cola", properties -> new DescriptionItem(properties,
                    List.of("§7A fizzy drink, quite literary tastes the same as pepsi.",
                            "§7Grants a 25% instant conversion chance.",
                            "§7Also grants 30% more honey from slime.",
                            "§7This effect lasts for 5 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.FIZZY_DRINK));
    public static final Item PEPSI = registerItem("pepsi", properties -> new DescriptionItem(properties,
                    List.of("§7A fizzy drink, quite literary tastes the same as coca-cola.",
                            "§7Grants a 25% instant conversion chance.",
                            "§7Also grants 30% more honey from slime.",
                            "§7This effect lasts for 5 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.FIZZY_DRINK));
    public static final Item ASWEKK_BREW = registerItem("aswekk_brew", properties -> new DescriptionItem(properties,
                    List.of("§7An alcoholic drink, doesnt taste the same as pepsi OR coca-cola.",
                            "§7Grants a -80% instant conversion chance.",
                            "§7Also grants 250% more pollen.",
                            "§7This effect lasts for 5 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.ASWEKK_BREW));
    public static final Item VIAL_OF_UNSTABLE_SLIME = registerItem("vial_of_unstable_slime", properties -> new DescriptionItem(properties,
                    List.of("§7A very unstable substance, which tastes... Sweet?.",
                            "§7Multiplies honey from slime by x1.35.",
                            "§7This effect lasts for 10 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.UNSTABLE_SLIME));
    public static final Item ZENITH_MIX = registerItem("zenith_mix", properties -> new DescriptionItem(properties,
                    List.of("§7Pure chemistry...",
                            "§7Grants a massive 500% more pollen.",
                            "§7Also multiplied all of your pollen output by x1.5.",
                            "§7This effect lasts for 25 minutes.",
                            "§7This boost stacks with all other buffs.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.ZENITH_MIX));
    public static final Item JOLO_MIX = registerItem("jolo_mix", properties -> new DescriptionItem(properties,
                    List.of("§7Im joloing it",
                            "§7Grants -100% pollen for 10 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.JOLO_MIX));
    public static final Item TRUE_MIX = registerItem("true_mix", properties -> new DescriptionItem(properties,
                    List.of("§7So true...",
                            "§7Grants 6% yellow pollen.",
                            "§7Grants 7% pink pollen.",
                            "§7These effects last for 10 minutes.",
                            "§7Also uhh, spawns a salmon.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.TRUE_MIX));
    public static final Item TRUE_MIX_NEO = registerItem("true_mix_neo", properties -> new DescriptionItem(properties,
                    List.of("§7So.. neo.",
                            "§7Grants 300% yellow pollen.",
                            "§7Grants 300% pink pollen.",
                            "§7But grants x0.1 white pollen.",
                            "§7These effects last for 10 minutes.",
                            "§7Also tends to enlarge one.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.TRUE_MIX_NEO));
    public static final Item WIGABOO_MIX = registerItem("wigaboo_mix", properties -> new DescriptionItem(properties,
                    List.of("§7Formed from lots of wigaboo work.",
                            "§7Grants 500% more white pollen.",
                            "§7Grants -500% to every other pollen type.",
                            "§7These effects last for 10 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.WIGABOO_MIX));
    public static final Item SALSA = registerItem("salsa", properties -> new DescriptionItem(properties,
                    List.of("§7Hot hot!",
                            "§7Grants +350% red pollen.",
                            "§7Also grants x1.1 overall pollen.",
                            "§7This effect lasts for 15 minutes.")),
            new Item.Properties().food(ModFoods.NO_FOOD, ModConsumables.SALSA));

    public static final Item MAGIC_SPROUT = registerItem("magic_sprout", properties -> new SproutItem(properties,
            List.of("§7Use when on top of a pollen block to plant a",
                    "§7sprout of a random rarity."
            )));

    public static final Item MINIATURE_TUBING = registerItem("miniature_tubing", properties -> new DescriptionItem(properties,
            List.of("§7Small tubing that can be used in many ways."
            )));
    public static final Item FLUX_JOINT = registerItem("flux_joint", properties -> new DescriptionItem(properties,
            List.of("§7A small joint that is powered using flux energy.",
                    "§7Can be made in to some... things."
            )));
    public static final Item PULSAR_ANTENNA = registerItem("pulsar_antenna", properties -> new DescriptionItem(properties,
            List.of("§7A more advanced configuration of technology that can",
                    "§7transmit frequencies of 0.2Hz to 200kHz.",
                    "§7Can be used to make combobulations."
            )));
    public static final Item TRANSMOGRIFIED_GRAPH = registerItem("transmogrified_graph", properties -> new DescriptionItem(properties,
            List.of("§7A technological marvel which can stand a graph within",
                    "§7the air. Can be used to do calculations in machines",
                    "§7mid-usage.",
                    "§7Can be used to make some doodads"
            )));
    public static final Item REDUX_CHAMBER = registerItem("redux_chamber", properties -> new DescriptionItem(properties,
            List.of("§7Holds a little bit of rift generation properties",
                    "§7by using the yellow colour-length to transmit a",
                    "§7workspace for rifts, kinda like a projector.",
                    "§7Can be used to make some whatchamacallits."
            )));
    public static final Item RIFT_CORE = registerItem("rift_core", properties -> new DescriptionItem(properties,
            List.of("§7Can generate rifts when stable within a celestial chasis.",
                    "§7Must be in constant motion so the rift does not release",
                    "§7enough energy to de-power.",
                    "§7Can be combined with a celestial chasis to make it able",
                    "§7to spawn rifts."
            )));

    public static final Item RUNE = registerItem("rune", properties -> new RuneItem(properties,
                    List.of("§7")),
            new Item.Properties().stacksTo(1)
                    .component(ModComponents.RUNE_ENTRY, new RuneEntry(RuneType.TRIGGERING, 1))); // TRIGGERING is default

    public static final Item WEATHER_INFO = registerItem("weather_info", new Item.Properties().component(ModComponents.WEATHER, null).stacksTo(1));

    /// ///////////////////////////////////////////////
    private static Function<Item.Properties, Item> createBlockItemWithCustomItemName(Block block) {
        return properties -> new BlockItem(block, properties.useItemDescriptionPrefix());
    }

    private static ResourceKey<Item> itemID(String string) {
        return ResourceKey.create(Registries.ITEM, Beecraft.id(string));
    }

    private static ResourceKey<Item> blockIdToItemId(ResourceKey<Block> resourceKey) {
        return ResourceKey.create(Registries.ITEM, resourceKey.identifier());
    }

    public static Item registerBlock(Block block) {
        return registerBlock(block, BlockItem::new);
    }

    public static Item registerBlock(Block block, Item.Properties properties) {
        return registerBlock(block, BlockItem::new, properties);
    }

    public static Item registerBlock(Block block, UnaryOperator<Item.Properties> unaryOperator) {
        return registerBlock(block, (blockx, properties) -> new BlockItem(blockx, unaryOperator.apply(properties)));
    }

    public static Item registerBlock(Block block, Block... blocks) {
        Item item = registerBlock(block);
        for (Block block2 : blocks) Item.BY_BLOCK.put(block2, item);
        return item;
    }

    public static Item registerBlock(Block block, BiFunction<Block, Item.Properties, Item> biFunction) {
        return registerBlock(block, biFunction, new Item.Properties());
    }

    public static Item registerBlock(Block block, BiFunction<Block, Item.Properties, Item> biFunction, Item.Properties properties) {
        return registerItem(blockIdToItemId(block.builtInRegistryHolder().key()), propertiesx -> biFunction.apply(block, propertiesx), properties.useBlockDescriptionPrefix());
    }

    public static Item registerItem(String string, Function<Item.Properties, Item> function) {
        return registerItem(itemID(string), function, new Item.Properties());
    }

    public static Item registerItem(String string, Function<Item.Properties, Item> function, Item.Properties properties) {
        return registerItem(itemID(string), function, properties);
    }

    public static Item registerItem(String string, Item.Properties properties) {
        return registerItem(itemID(string), Item::new, properties);
    }

    public static Item registerItem(String string) {
        return registerItem(itemID(string), Item::new, new Item.Properties());
    }

    public static Item registerItem(ResourceKey<Item> resourceKey, Function<Item.Properties, Item> function) {
        return registerItem(resourceKey, function, new Item.Properties());
    }

    public static Item registerItem(ResourceKey<Item> resourceKey, Function<Item.Properties, Item> function, Item.Properties properties) {
        Item item = function.apply(properties.setId(resourceKey));
        if (item instanceof BlockItem blockItem) blockItem.registerBlocks(Item.BY_BLOCK, item);
        return Registry.register(BuiltInRegistries.ITEM, resourceKey, item);
    }

    public static ItemAttributeModifiers.Entry paraphernaliaAttribute(Holder<Attribute> attribute, double amount, AttributeModifier.Operation operation, ParaphernaliaSlot slot) {
        ItemAttributeModifiers.Entry entry = new ItemAttributeModifiers.Entry(attribute, new AttributeModifier(Beecraft.id("paraphernalia." + slot.getSerializedName()), amount, operation), null);
        ((ModItemAttributeEntry) (Object) entry).beecraft$setParaphernaliaSlot(ParaphernaliaSlotGroup.bySlot(slot));
        return entry;
    }

    public static ItemAttributeModifiers.Entry equipmentAttribute(Holder<Attribute> attribute, double amount, AttributeModifier.Operation operation, EquipmentSlot slot) {
        return new ItemAttributeModifiers.Entry(attribute, new AttributeModifier(Beecraft.id("equipment." + slot.getSerializedName()), amount, operation), EquipmentSlotGroup.bySlot(slot));
    }

    public static ItemAttributeModifiers.Entry equipmentAttribute(Holder<Attribute> attribute, double amount, AttributeModifier.Operation operation, EquipmentSlot slot, String suffix) {
        return new ItemAttributeModifiers.Entry(attribute, new AttributeModifier(Beecraft.id("equipment." + slot.getSerializedName() + "." + suffix), amount, operation), EquipmentSlotGroup.bySlot(slot));
    }

    public static InventoryItemAttributes.Entry inventoryItemAttribute(Holder<Attribute> attribute, double amount, AttributeModifier.Operation operation) {
        return new InventoryItemAttributes.Entry(attribute, amount, operation);
    }

    public static void init() {
    }
}
