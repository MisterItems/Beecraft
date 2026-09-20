package net.beecraft.client.mixin;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.MapCodec;
import net.beecraft.Beecraft;
import net.beecraft.block.ModBlocks;
import net.beecraft.client.renderer.entity.honeyconverter.HoneyConverterSpecialRenderer;
import net.beecraft.client.renderer.mole.item.MoleSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpecialModelRenderers.class)
public abstract class SpecialModelRenderersMixin {
    @Shadow
    @Final
    public static ExtraCodecs.LateBoundIdMapper<Identifier, MapCodec<? extends SpecialModelRenderer.Unbaked>> ID_MAPPER;

    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "INVOKE:FIRST", target = "Lcom/google/common/collect/ImmutableMap;builder()Lcom/google/common/collect/ImmutableMap$Builder;"))
    private static ImmutableMap.Builder<Block, SpecialModelRenderer.Unbaked> addBeecraft(ImmutableMap.Builder<Block, SpecialModelRenderer.Unbaked> original) {
        return original.put(ModBlocks.HONEY_CONVERTER, new HoneyConverterSpecialRenderer.Unbaked());
    }

    @Inject(method = "bootstrap", at = @At(value = "TAIL"))
    private static void addBeecraft(CallbackInfo ci) {
        ID_MAPPER.put(Beecraft.id("honey_converter"), HoneyConverterSpecialRenderer.Unbaked.MAP_CODEC);
        ID_MAPPER.put(Beecraft.id("mole"), MoleSpecialRenderer.Unbaked.MAP_CODEC);
    }
}
