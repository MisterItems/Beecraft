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
    // pomegranate
    public static final ResourceKey<Enchantment> TRIGGERING = key("triggering");

    public static void bootstrap(BootstrapContext<Enchantment> context) {

        HolderGetter<Item> holderGetter = context.lookup(Registries.ITEM);

        register(
                context,
                TRIGGERING,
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
