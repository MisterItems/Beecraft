package net.beecraft.crafting;

import com.mojang.serialization.Codec;
import net.beecraft.util.SoundContext;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;
import java.util.function.Supplier;

public record BeecraftingRecipe(BeecraftingPattern pattern, Supplier<ItemStack> result, @Nullable Function<SoundContext, ClientboundSoundPacket> craftSound) {
    public static final Codec<Holder<BeecraftingRecipe>> CODEC = BeecraftingRecipes.REGISTRY.holderByNameCodec();

    public static Builder builder(Supplier<ItemStack> result) {
        return new Builder(result);
    }

    public static class Builder {
        private final Supplier<ItemStack> result;
        private final BeecraftingPattern.Builder patternBuilder;
        private @Nullable Function<SoundContext, ClientboundSoundPacket> craftSound = null;

        public Builder(Supplier<ItemStack> result) {
            this.result = result;
            this.patternBuilder = BeecraftingPattern.builder();
        }

        public Builder pattern(String line) {
            patternBuilder.pattern(line);
            return this;
        }

        public Builder craftSound(Function<SoundContext, ClientboundSoundPacket> supplier) {
            craftSound = supplier;
            return this;
        }

        public Builder define(char c, HolderSet<Item> values, int count) {
            patternBuilder.define(c, values, count);
            return this;
        }

        public Builder define(char c, Holder<Item> holder, int count) {
            patternBuilder.define(c, holder, count);
            return this;
        }

        public Builder define(char c, ItemLike item, int count) {
            patternBuilder.define(c, item, count);
            return this;
        }

        public BeecraftingRecipe build() {
            return new BeecraftingRecipe(patternBuilder.build(), result, craftSound);
        }
    }
}
