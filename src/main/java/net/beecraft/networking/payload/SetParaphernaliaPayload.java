package net.beecraft.networking.payload;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.networking.ModPackets;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public record SetParaphernaliaPayload(int entity, List<Pair<ParaphernaliaSlot, ItemStack>> slots) implements CustomPacketPayload {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ModPackets.SET_PARAPHERNALIA;
    }

    public SetParaphernaliaPayload(RegistryFriendlyByteBuf buffer) {
        this(buffer.readVarInt(), Lists.newArrayList());
        int i;
        do {
            i = buffer.readByte();
            ParaphernaliaSlot slot = ParaphernaliaSlot.values()[i & 127];
            ItemStack itemStack = ItemStack.OPTIONAL_STREAM_CODEC.decode(buffer);
            this.slots.add(Pair.of(slot, itemStack));
        } while ((i & -128) != 0);
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        buffer.writeVarInt(this.entity);
        int i = this.slots.size();

        for (int j = 0; j < i; j++) {
            Pair<ParaphernaliaSlot, ItemStack> pair = this.slots.get(j);
            ParaphernaliaSlot slot = pair.getFirst();
            boolean bl = j != i - 1;
            int k = slot.ordinal();
            buffer.writeByte(bl ? k | -128 : k);
            ItemStack.OPTIONAL_STREAM_CODEC.encode(buffer, pair.getSecond());
        }
    }
}
