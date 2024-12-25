package net.misteritems.beecraft.entity;

import com.google.common.collect.ImmutableMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.storage.loot.LootTable;
import net.misteritems.beecraft.loot.ModLootTables;
import org.jetbrains.annotations.NotNull;

public enum SproutRarity implements StringRepresentable {
    UNSET("unset", ImmutableMap.of()),
    BASIC("basic", ImmutableMap.of(
            "1", ModLootTables.SPROUT_APPLE_BASIC,
            "2", ModLootTables.SPROUT_APRICOT_BASIC
    )),
    RARE("rare", ImmutableMap.of()),
    EPIC("epic", ImmutableMap.of()),
    LEGENDARY("legendary", ImmutableMap.of()),
    SUPREME("supreme", ImmutableMap.of());

    public static final StreamCodec<ByteBuf, SproutRarity> STREAM_CODEC = new StreamCodec<>() {
        @NotNull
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

    SproutRarity(String name, ImmutableMap<String, ResourceKey<LootTable>> lootTables) {
        this.name = name;
        this.lootTables = lootTables;
    }

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }
}
