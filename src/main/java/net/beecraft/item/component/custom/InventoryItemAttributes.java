package net.beecraft.item.component.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

public record InventoryItemAttributes(Identifier identifier, List<Entry> modifiers, List<Identifier> incompatible) {
    public static final Codec<InventoryItemAttributes> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.fieldOf("identifier").forGetter(InventoryItemAttributes::identifier),
            Entry.CODEC.listOf().fieldOf("modifiers").forGetter(InventoryItemAttributes::modifiers),
            Identifier.CODEC.listOf().fieldOf("incompatible").forGetter(InventoryItemAttributes::incompatible)
    ).apply(instance, InventoryItemAttributes::new));
    //            InventoryItemAttributes.Entry.CODEC
//            .listOf()
//            .xmap(InventoryItemAttributes::new, InventoryItemAttributes::modifiers);
    public static final StreamCodec<RegistryFriendlyByteBuf, InventoryItemAttributes> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC,
            InventoryItemAttributes::identifier,
            InventoryItemAttributes.Entry.STREAM_CODEC.apply(ByteBufCodecs.list()),
            InventoryItemAttributes::modifiers,
            Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()),
            InventoryItemAttributes::incompatible,
            InventoryItemAttributes::new
    );

    public record Entry(Holder<Attribute> attribute, double amount, AttributeModifier.Operation operation) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(
                instance -> instance.group(
                                Attribute.CODEC.fieldOf("type").forGetter(Entry::attribute),
                                Codec.DOUBLE.fieldOf("amount").forGetter(Entry::amount),
                                AttributeModifier.Operation.CODEC.fieldOf("operation").forGetter(Entry::operation)
//                                AttributeModifier.MAP_CODEC.forGetter(Entry::modifier)
                        )
                        .apply(instance, Entry::new)
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, Entry> STREAM_CODEC = StreamCodec.composite(
                Attribute.STREAM_CODEC,
                Entry::attribute,
                ByteBufCodecs.DOUBLE,
                Entry::amount,
                AttributeModifier.Operation.STREAM_CODEC,
                Entry::operation,
//                AttributeModifier.STREAM_CODEC,
//                Entry::modifier,
                Entry::new
        );
    }
}
