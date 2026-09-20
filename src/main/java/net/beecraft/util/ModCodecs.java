package net.beecraft.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.beecraft.block.entity.custom.HoneyConverterBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModCodecs {
    public static final Codec<SimpleContainer> CONTAINER_CODEC = ItemStack.OPTIONAL_CODEC
            .listOf()
            .flatXmap(items -> DataResult.success(new SimpleContainer(items.toArray(new ItemStack[0]))), simpleContainer -> DataResult.success(simpleContainer.items));
    public static final StreamCodec<RegistryFriendlyByteBuf, SimpleContainer> CONTAINER_STREAM_CODEC = ItemStack.OPTIONAL_STREAM_CODEC
            .apply(ByteBufCodecs.list())
            .map(items -> new SimpleContainer(items.toArray(new ItemStack[0])), bundleContents -> bundleContents.items);

    public static final Codec<Map.Entry<Identifier, ItemCooldowns.CooldownInstance>> COOLDOWN_ENTRY_CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    Identifier.CODEC.fieldOf("key").forGetter(Map.Entry::getKey),
                    Codec.INT.fieldOf("start_time").forGetter(entry -> entry.getValue().startTime()),
                    Codec.INT.fieldOf("end_time").forGetter(entry -> entry.getValue().endTime())
            )
            .apply(instance, (key, startTime, endTime) -> Map.entry(key, new ItemCooldowns.CooldownInstance(startTime, endTime))));

    public static final Codec<HashMap<EntityReference<Player>, HoneyConverterBlockEntity.HoneyConversionState>> HONEY_CONVERSION_LIST_CODEC = ConversionListEntry.CODEC
            .listOf()
            .flatXmap(list -> {
                HashMap<EntityReference<Player>, HoneyConverterBlockEntity.HoneyConversionState> map = new HashMap<>();
                for (ConversionListEntry entry : list) map.put(entry.entityReference, entry.state);
                return DataResult.success(map);
            }, map -> {
                ArrayList<ConversionListEntry> list = new ArrayList<>();
                for (Map.Entry<EntityReference<Player>, HoneyConverterBlockEntity.HoneyConversionState> entry : map.entrySet()) {
                    list.add(new ConversionListEntry(entry.getKey(), entry.getValue()));
                }
                return DataResult.success(list);
            });

    public static final Codec<HashMap<EntityReference<Player>, List<Integer>>> STORED_HONEY_CONVERSION_LIST_CODEC = StoredConversionListEntry.CODEC
            .listOf()
            .flatXmap(list -> {
                HashMap<EntityReference<Player>, List<Integer>> map = new HashMap<>();
                for (StoredConversionListEntry entry : list) map.put(entry.entityReference, new ArrayList<>(entry.list));
                return DataResult.success(map);
            }, map -> {
                ArrayList<StoredConversionListEntry> list = new ArrayList<>();
                for (Map.Entry<EntityReference<Player>, List<Integer>> entry : map.entrySet()) {
                    list.add(new StoredConversionListEntry(entry.getKey(), entry.getValue()));
                }
                return DataResult.success(list);
            });

    public record ConversionListEntry(EntityReference<Player> entityReference, HoneyConverterBlockEntity.HoneyConversionState state) {
        public static final Codec<ConversionListEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        EntityReference.<Player>codec().fieldOf("entity_reference").forGetter(ConversionListEntry::entityReference),
                        HoneyConverterBlockEntity.HoneyConversionState.CODEC.fieldOf("state").forGetter(ConversionListEntry::state)
                )
                .apply(instance, ConversionListEntry::new));
    }

    public record StoredConversionListEntry(EntityReference<Player> entityReference, List<Integer> list) {
        public static final Codec<StoredConversionListEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        EntityReference.<Player>codec().fieldOf("entity_reference").forGetter(StoredConversionListEntry::entityReference),
                        Codec.INT.listOf().fieldOf("list").forGetter(StoredConversionListEntry::list)
                )
                .apply(instance, StoredConversionListEntry::new));
    }

    public static final Codec<Map.Entry<Holder<Attribute>, List<AttributeModifier>>> ATTRIBUTE_MODIFIER_ENTRY_CODEC = entryCodec(Attribute.CODEC, AttributeModifier.CODEC.listOf());

    public static <K, V> Codec<Map.Entry<K, V>> entryCodec(Codec<K> keyCodec, Codec<V> valueCodec) {
        return RecordCodecBuilder.create(instance -> instance.group(
                        keyCodec.fieldOf("key").forGetter(Map.Entry::getKey),
                        valueCodec.fieldOf("value").forGetter(Map.Entry::getValue)
                )
                .apply(instance, Map::entry));
    }
}
