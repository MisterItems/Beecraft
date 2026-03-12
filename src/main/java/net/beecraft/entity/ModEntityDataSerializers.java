package net.beecraft.entity;

import net.beecraft.Beecraft;
import net.beecraft.util.ModCodecs;
import net.beecraft.util.MoleType;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricTrackedDataRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.world.SimpleContainer;

public class ModEntityDataSerializers {
    public static final EntityDataSerializer<SimpleContainer> SIMPLE_CONTAINER = EntityDataSerializer.forValueType(ModCodecs.CONTAINER_STREAM_CODEC);
    public static final EntityDataSerializer<BeeType> BEE_TYPE = EntityDataSerializer.forValueType(BeeType.STREAM_CODEC);
    public static final EntityDataSerializer<boolean[]> BOOLEAN_ARRAY = EntityDataSerializer.forValueType(new StreamCodec<>() {
        @Override
        public boolean[] decode(RegistryFriendlyByteBuf buf) {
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
    public static final EntityDataSerializer<MoleType> MOLE_TYPE = EntityDataSerializer.forValueType(MoleType.STREAM_CODEC);

    public static void init() {
        FabricTrackedDataRegistry.register(Beecraft.id("simple_container"), SIMPLE_CONTAINER);
        FabricTrackedDataRegistry.register(Beecraft.id("bee_type"), BEE_TYPE);
        FabricTrackedDataRegistry.register(Beecraft.id("boolean_array"), BOOLEAN_ARRAY);
        FabricTrackedDataRegistry.register(Beecraft.id("sprout_rarity"), SPROUT_RARITY);
        FabricTrackedDataRegistry.register(Beecraft.id("mole_type"), MOLE_TYPE);
    }
}
