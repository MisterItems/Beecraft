package net.misteritems.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffect;
import org.jetbrains.annotations.NotNull;

public record EffectBonus(Holder<MobEffect> effect, int level) {
    public static final Codec<EffectBonus> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            MobEffect.CODEC.fieldOf("effect").forGetter(EffectBonus::effect),
            Codec.INT.fieldOf("level").forGetter(EffectBonus::level)
    ).apply(instance, EffectBonus::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, EffectBonus> STREAM_CODEC = new StreamCodec<>() {
        @NotNull
        @Override
        public EffectBonus decode(RegistryFriendlyByteBuf buf) {
            return new EffectBonus(MobEffect.STREAM_CODEC.decode(buf), buf.readInt());
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, EffectBonus bonus) {
            MobEffect.STREAM_CODEC.encode(buf, bonus.effect);
            buf.writeInt(bonus.level);
        }
    };
}
