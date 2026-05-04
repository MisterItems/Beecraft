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
    public static final ResourceKey<Enchantment> WELL_ROUNDED = key("well_rounded"); // rambutan
    public static final ResourceKey<Enchantment> STANK = key("stank"); // durian
    public static final ResourceKey<Enchantment> CLEMTANE = key("clemtane"); // passionfruit

    public static final ResourceKey<Enchantment> FRUITSPLOSION = key("fruitsplosion"); // pome + papaya
    public static final ResourceKey<Enchantment> TOOLIGHT = key("toolight"); // pome + starfruit
    public static final ResourceKey<Enchantment> TOOLON = key("toolon"); // pome + rambutan
    public static final ResourceKey<Enchantment> MITOSIS = key("mitosis"); // pome + durian
    public static final ResourceKey<Enchantment> FRUITOS = key("fruitos"); // papaya + dragonfruit
    public static final ResourceKey<Enchantment> LOW_HANGING = key("low_hanging"); // papaya + rambutan
    public static final ResourceKey<Enchantment> COAGEXCHANGE = key("coagexchange"); // papaya + durian
    public static final ResourceKey<Enchantment> WELL_TAKEN = key("well_taken"); // dragonfruit + rambutan
    public static final ResourceKey<Enchantment> SLIMEIFICATION = key("slimification"); // dragonfruit + durian
    public static final ResourceKey<Enchantment> HEAVENLY = key("heavenly"); // starfruit + rambutan
    public static final ResourceKey<Enchantment> BLOWTHROUGH = key("blowthrough"); // rambutan + durian

    public static final ResourceKey<Enchantment> QUANTAMETHES = key("quantamethes"); // pome + passion
    public static final ResourceKey<Enchantment> RAREX = key("rarex"); // papaya + passion
    public static final ResourceKey<Enchantment> LIMITATIONS = key("limitations"); // dragonfruit + passion
    public static final ResourceKey<Enchantment> HYDRO = key("hydro"); // starfruit + passion
    public static final ResourceKey<Enchantment> MISSING = key("missing"); // rambutan + passion
    public static final ResourceKey<Enchantment> FALSE = key("false"); // durian + passion


    public static void bootstrap(BootstrapContext<Enchantment> context) {

        HolderGetter<Item> holderGetter = context.lookup(Registries.ITEM);

        registerEnchant(context, TRIGGERING, holderGetter);
        registerEnchant(context, GATHERER, holderGetter);
        registerEnchant(context, TOKENIZING, holderGetter);
        registerEnchant(context, PHOTOSYNTHESIS, holderGetter);
        registerEnchant(context, WELL_ROUNDED, holderGetter);
        registerEnchant(context, STANK, holderGetter);
        registerEnchant(context, CLEMTANE, holderGetter);

        registerEnchant(context, FRUITSPLOSION, holderGetter);
        registerEnchant(context, TOOLIGHT, holderGetter);
        registerEnchant(context, TOOLON, holderGetter);
        registerEnchant(context, MITOSIS, holderGetter);
        registerEnchant(context, FRUITOS, holderGetter);
        registerEnchant(context, LOW_HANGING, holderGetter);
        registerEnchant(context, COAGEXCHANGE, holderGetter);
        registerEnchant(context, WELL_TAKEN, holderGetter);
        registerEnchant(context, SLIMEIFICATION, holderGetter);
        registerEnchant(context, HEAVENLY, holderGetter);
        registerEnchant(context, BLOWTHROUGH, holderGetter);

        registerEnchant(context, QUANTAMETHES, holderGetter);
        registerEnchant(context, RAREX, holderGetter);
        registerEnchant(context, LIMITATIONS, holderGetter);
        registerEnchant(context, HYDRO, holderGetter);
        registerEnchant(context, MISSING, holderGetter);
        registerEnchant(context, FALSE, holderGetter);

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
