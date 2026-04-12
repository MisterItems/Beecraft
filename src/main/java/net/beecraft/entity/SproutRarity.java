package net.beecraft.entity;

import com.google.common.collect.ImmutableMap;
import io.netty.buffer.ByteBuf;
import net.beecraft.loot.ModLootTables;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.storage.loot.LootTable;

public enum SproutRarity implements StringRepresentable {
    UNSET("unset", ImmutableMap.of(), 1.0F),
    BASIC("basic", ImmutableMap.<String, ResourceKey<LootTable>>builder()
            .put("1", ModLootTables.SPROUT_APPLE_BASIC)
            .put("2", ModLootTables.SPROUT_APRICOT_BASIC)
            .put("3", ModLootTables.SPROUT_ELDERBERRY_BASIC)
            .put("4", ModLootTables.SPROUT_GRAPES_BASIC)
            .put("5", ModLootTables.SPROUT_OLIVE_BASIC)
            .put("6", ModLootTables.SPROUT_FIG_BASIC)
            .put("7", ModLootTables.SPROUT_BANANA_BASIC)
            .put("8", ModLootTables.SPROUT_CHERRY_BASIC)
            .put("9", ModLootTables.SPROUT_AVOCADO_BASIC)
            .put("10", ModLootTables.SPROUT_RAISINS_BASIC)
            .put("11", ModLootTables.SPROUT_SQUASH_BASIC)
            .put("12", ModLootTables.SPROUT_GUAVA_BASIC)
            .put("13", ModLootTables.SPROUT_MULTI_HYPHAE_BASIC)
            .put("14", ModLootTables.SPROUT_PEAR_BASIC)
            .put("15", ModLootTables.SPROUT_PLUM_BASIC)
            .put("16", ModLootTables.SPROUT_BEANS_BASIC)
            .put("17", ModLootTables.SPROUT_PICKLE_BASIC)
            .put("18", ModLootTables.SPROUT_AUBERGINE_BASIC)
            .put("19", ModLootTables.SPROUT_CAYENNE_PEPPER_BASIC)
            .put("20", ModLootTables.SPROUT_HABANERO_PEPPER_BASIC)
            .put("21", ModLootTables.SPROUT_TANGERINE_BASIC)
            .build(), 1.0F),

    RARE("rare", ImmutableMap.<String, ResourceKey<LootTable>>builder()
            .put("1", ModLootTables.SPROUT_APPLE_RARE)
            .put("2", ModLootTables.SPROUT_APRICOT_RARE)
            .put("3", ModLootTables.SPROUT_ELDERBERRY_RARE)
            .put("4", ModLootTables.SPROUT_GRAPES_RARE)
            .put("5", ModLootTables.SPROUT_OLIVE_RARE)
            .put("6", ModLootTables.SPROUT_FIG_RARE)
            .put("7", ModLootTables.SPROUT_BANANA_RARE)
            .put("8", ModLootTables.SPROUT_CHERRY_RARE)
            .put("9", ModLootTables.SPROUT_AVOCADO_RARE)
            .put("10", ModLootTables.SPROUT_RAISINS_RARE)
            .put("11", ModLootTables.SPROUT_SQUASH_RARE)
            .put("12", ModLootTables.SPROUT_GUAVA_RARE)
            .put("13", ModLootTables.SPROUT_MULTI_HYPHAE_RARE)
            .put("14", ModLootTables.SPROUT_PEAR_RARE)
            .put("15", ModLootTables.SPROUT_PLUM_RARE)
            .put("16", ModLootTables.SPROUT_BEANS_RARE)
            .put("17", ModLootTables.SPROUT_PICKLE_RARE)
            .put("18", ModLootTables.SPROUT_AUBERGINE_RARE)
            .put("19", ModLootTables.SPROUT_CAYENNE_PEPPER_RARE)
            .put("20", ModLootTables.SPROUT_HABANERO_PEPPER_RARE)
            .put("21", ModLootTables.SPROUT_TANGERINE_RARE)
            .build(), 2.0F),

    EPIC("epic", ImmutableMap.<String, ResourceKey<LootTable>>builder()
            .put("1", ModLootTables.SPROUT_APPLE_EPIC)
            .put("2", ModLootTables.SPROUT_APRICOT_EPIC)
            .put("3", ModLootTables.SPROUT_ELDERBERRY_EPIC)
            .put("4", ModLootTables.SPROUT_GRAPES_EPIC)
            .put("5", ModLootTables.SPROUT_OLIVE_EPIC)
            .put("6", ModLootTables.SPROUT_FIG_EPIC)
            .put("7", ModLootTables.SPROUT_BANANA_EPIC)
            .put("8", ModLootTables.SPROUT_CHERRY_EPIC)
            .put("9", ModLootTables.SPROUT_AVOCADO_EPIC)
            .put("10", ModLootTables.SPROUT_RAISINS_EPIC)
            .put("11", ModLootTables.SPROUT_SQUASH_EPIC)
            .put("12", ModLootTables.SPROUT_GUAVA_EPIC)
            .put("13", ModLootTables.SPROUT_MULTI_HYPHAE_EPIC)
            .put("14", ModLootTables.SPROUT_PEAR_EPIC)
            .put("15", ModLootTables.SPROUT_PLUM_EPIC)
            .put("16", ModLootTables.SPROUT_BEANS_EPIC)
            .put("17", ModLootTables.SPROUT_PICKLE_EPIC)
            .put("18", ModLootTables.SPROUT_AUBERGINE_EPIC)
            .put("19", ModLootTables.SPROUT_CAYENNE_PEPPER_EPIC)
            .put("20", ModLootTables.SPROUT_HABANERO_PEPPER_EPIC)
            .put("21", ModLootTables.SPROUT_TANGERINE_EPIC)
            .build(), 5.0F),

    LEGENDARY("legendary", ImmutableMap.<String, ResourceKey<LootTable>>builder()
            .put("1", ModLootTables.SPROUT_APPLE_LEGENDARY)
            .put("2", ModLootTables.SPROUT_APRICOT_LEGENDARY)
            .put("3", ModLootTables.SPROUT_ELDERBERRY_LEGENDARY)
            .put("4", ModLootTables.SPROUT_GRAPES_LEGENDARY)
            .put("5", ModLootTables.SPROUT_OLIVE_LEGENDARY)
            .put("6", ModLootTables.SPROUT_FIG_LEGENDARY)
            .put("7", ModLootTables.SPROUT_BANANA_LEGENDARY)
            .put("8", ModLootTables.SPROUT_CHERRY_LEGENDARY)
            .put("9", ModLootTables.SPROUT_AVOCADO_LEGENDARY)
            .put("10", ModLootTables.SPROUT_RAISINS_LEGENDARY)
            .put("11", ModLootTables.SPROUT_SQUASH_LEGENDARY)
            .put("12", ModLootTables.SPROUT_GUAVA_LEGENDARY)
            .put("13", ModLootTables.SPROUT_MULTI_HYPHAE_LEGENDARY)
            .put("14", ModLootTables.SPROUT_PEAR_LEGENDARY)
            .put("15", ModLootTables.SPROUT_PLUM_LEGENDARY)
            .put("16", ModLootTables.SPROUT_BEANS_LEGENDARY)
            .put("17", ModLootTables.SPROUT_PICKLE_LEGENDARY)
            .put("18", ModLootTables.SPROUT_AUBERGINE_LEGENDARY)
            .put("19", ModLootTables.SPROUT_CAYENNE_PEPPER_LEGENDARY)
            .put("20", ModLootTables.SPROUT_HABANERO_PEPPER_LEGENDARY)
            .put("21", ModLootTables.SPROUT_TANGERINE_LEGENDARY)
            .build(), 10.0F),

    SUPREME("supreme", ImmutableMap.<String, ResourceKey<LootTable>>builder()
            .put("1", ModLootTables.SPROUT_APPLE_SUPREME)
            .put("2", ModLootTables.SPROUT_APRICOT_SUPREME)
            .put("3", ModLootTables.SPROUT_ELDERBERRY_SUPREME)
            .put("4", ModLootTables.SPROUT_GRAPES_SUPREME)
            .put("5", ModLootTables.SPROUT_OLIVE_SUPREME)
            .put("6", ModLootTables.SPROUT_FIG_SUPREME)
            .put("7", ModLootTables.SPROUT_BANANA_SUPREME)
            .put("8", ModLootTables.SPROUT_CHERRY_SUPREME)
            .put("9", ModLootTables.SPROUT_AVOCADO_SUPREME)
            .put("10", ModLootTables.SPROUT_RAISINS_SUPREME)
            .put("11", ModLootTables.SPROUT_SQUASH_SUPREME)
            .put("12", ModLootTables.SPROUT_GUAVA_SUPREME)
            .put("13", ModLootTables.SPROUT_MULTI_HYPHAE_SUPREME)
            .put("14", ModLootTables.SPROUT_PEAR_SUPREME)
            .put("15", ModLootTables.SPROUT_PLUM_SUPREME)
            .put("16", ModLootTables.SPROUT_BEANS_SUPREME)
            .put("17", ModLootTables.SPROUT_PICKLE_SUPREME)
            .put("18", ModLootTables.SPROUT_AUBERGINE_SUPREME)
            .put("19", ModLootTables.SPROUT_CAYENNE_PEPPER_SUPREME)
            .put("20", ModLootTables.SPROUT_HABANERO_PEPPER_SUPREME)
            .put("21", ModLootTables.SPROUT_TANGERINE_SUPREME)
            .build(), 20.0F),

    ZENITH("zenith", ImmutableMap.of(), 1000.0F);

    public static final StreamCodec<ByteBuf, SproutRarity> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public SproutRarity decode(ByteBuf buf) {
            return values()[buf.readInt()];
        }

        @Override
        public void encode(ByteBuf buf, SproutRarity dop) {
            buf.writeInt(dop.ordinal());
        }
    };
    public final String name;
    public final ImmutableMap<String, ResourceKey<LootTable>> lootTables;
    public final float healthScale;

    SproutRarity(String name, ImmutableMap<String, ResourceKey<LootTable>> lootTables, float healthScale) {
        this.name = name;
        this.lootTables = lootTables;
        this.healthScale = healthScale;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
