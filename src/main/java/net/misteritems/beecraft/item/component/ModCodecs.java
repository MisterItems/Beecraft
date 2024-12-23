package net.misteritems.beecraft.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.item.BonusType;
import net.misteritems.beecraft.item.EffectBonus;

import java.util.List;

public class ModCodecs {
    public static final Codec<SimpleContainer> CONTAINER_CODEC = ItemStack.OPTIONAL_CODEC
            .listOf()
            .flatXmap(items -> DataResult.success(new SimpleContainer(items.toArray(new ItemStack[0]))), simpleContainer -> DataResult.success(simpleContainer.items));
    public static final StreamCodec<RegistryFriendlyByteBuf, SimpleContainer> CONTAINER_STREAM_CODEC = ItemStack.OPTIONAL_STREAM_CODEC
            .apply(ByteBufCodecs.list())
            .map(items -> new SimpleContainer(items.toArray(new ItemStack[0])), bundleContents -> bundleContents.items);

    public static final Codec<List<BonusType>> BONUSES_CODEC = BonusType.CODEC.listOf().flatXmap(DataResult::success, DataResult::success);
    public static final StreamCodec<FriendlyByteBuf, List<BonusType>> BONUSES_STREAM_CODEC = BonusType.STREAM_CODEC.apply(ByteBufCodecs.list()).map(types -> types, types -> types);

    public static final Codec<List<EffectBonus>> EFFECT_BONUSES_CODEC = EffectBonus.CODEC.listOf().flatXmap(DataResult::success, DataResult::success);
    public static final StreamCodec<RegistryFriendlyByteBuf, List<EffectBonus>> EFFECT_BONUSES_STREAM_CODEC = EffectBonus.STREAM_CODEC.apply(ByteBufCodecs.list()).map(effects -> effects, effects -> effects);
}
