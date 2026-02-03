package net.beecraft.enchantment;

import net.beecraft.Beecraft;
import net.beecraft.tag.ModItemTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchantments {
    public static final ResourceKey<Enchantment> TRIGGERING = key("triggering"); // pomegranate
    public static final ResourceKey<Enchantment> GATHERER = key("gatherer"); // papaya
    public static final ResourceKey<Enchantment> TOKENIZING = key("tokenizing"); // dragonfruit
    public static final ResourceKey<Enchantment> PHOTOSYNTHESIS = key("photosynthesis"); // starfruit
    public static final ResourceKey<Enchantment> WELL_ROUNDED = key("well_rounded"); // starfruit


    public static void bootstrap(BootstrapContext<Enchantment> context) {

        HolderGetter<Item> holderGetter = context.lookup(Registries.ITEM);

        registerEnchant(context, TRIGGERING, holderGetter);
        registerEnchant(context, GATHERER, holderGetter);
        registerEnchant(context, TOKENIZING, holderGetter);
        registerEnchant(context, PHOTOSYNTHESIS, holderGetter);
        registerEnchant(context, WELL_ROUNDED, holderGetter);

    }

    private static void registerEnchant(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> customEnch, HolderGetter<Item> holderGetter) {
        register(
                context,
                customEnch,
                Enchantment.enchantment(
                        Enchantment.definition(
                                holderGetter.getOrThrow(ModItemTags.COLLECTOR_ITEM),
                                1,
                                5,
                                Enchantment.dynamicCost(1, 1),
                                Enchantment.dynamicCost(1, 1),
                                1,
                                EquipmentSlotGroup.MAINHAND
                        )
                )
        );
    }

    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        context.register(key, builder.build(key.identifier()));
    }

    private static ResourceKey<Enchantment> key(String name) {
        return ResourceKey.create(Registries.ENCHANTMENT, Beecraft.id(name));
    }
}
