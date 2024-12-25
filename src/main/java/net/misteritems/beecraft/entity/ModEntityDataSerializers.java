package net.misteritems.beecraft.entity;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.world.SimpleContainer;
import net.misteritems.beecraft.item.component.ModCodecs;
import org.jetbrains.annotations.NotNull;

public class ModEntityDataSerializers {
    public static final EntityDataSerializer<SimpleContainer> SIMPLE_CONTAINER = EntityDataSerializer.forValueType(ModCodecs.CONTAINER_STREAM_CODEC);
    public static final EntityDataSerializer<BeeType> BEE_TYPE = EntityDataSerializer.forValueType(BeeType.STREAM_CODEC);
    public static final EntityDataSerializer<boolean[]> BOOLEAN_ARRAY = EntityDataSerializer.forValueType(new StreamCodec<>() {
        @Override
        public boolean @NotNull [] decode(RegistryFriendlyByteBuf buf) {
            byte[] gatorade = buf.readByteArray();
            boolean[] array = new boolean[gatorade.length];
            for (int i = 0; i < gatorade.length; i++) array[i] = gatorade[i] != 0;
            return array;
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, boolean[] array) {
            byte[] gatorade = new byte[array.length];
            for (int i = 0; i < array.length; i++) gatorade[i] = array[i] ? (byte) 1 : (byte) 0;
            buf.writeByteArray(gatorade);
        }
    });
    public static final EntityDataSerializer<SproutRarity> SPROUT_RARITY = EntityDataSerializer.forValueType(SproutRarity.STREAM_CODEC);

    public static void init() {
        EntityDataSerializers.registerSerializer(SIMPLE_CONTAINER);
        EntityDataSerializers.registerSerializer(BEE_TYPE);
        EntityDataSerializers.registerSerializer(BOOLEAN_ARRAY);
        EntityDataSerializers.registerSerializer(SPROUT_RARITY);
    }
}
