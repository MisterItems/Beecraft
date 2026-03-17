package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.beecraft.block.ModBlocks;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @WrapOperation(method = "shouldRenderBlockOutline", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"))
    private boolean fakeEmpty(ItemStack instance, Operation<Boolean> original, @Local(ordinal = 0) BlockInWorld blockInWorld) {
        return !blockInWorld.getState().is(ModBlocks.MOLEHILL) && original.call(instance);
    }

    @WrapOperation(method = "shouldRenderBlockOutline", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/world/item/ItemStack;canBreakBlockInAdventureMode(Lnet/minecraft/world/level/block/state/pattern/BlockInWorld;)Z"))
    private boolean renderIfMolehill(ItemStack instance, BlockInWorld block, Operation<Boolean> original, @Local(ordinal = 0) BlockInWorld blockInWorld) {
        return blockInWorld.getState().is(ModBlocks.MOLEHILL) || original.call(instance, block);
    }
}
