package net.misteritems.beecraft.client.mixin;

import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.client.mixingainsboro.ModHumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(HumanoidRenderState.class)
public abstract class HumanoidRenderStateMixin implements ModHumanoidRenderState {
    @Unique
    public ItemStack belt = ItemStack.EMPTY;
    @Unique
    public ItemStack gloves = ItemStack.EMPTY;

    @Override
    public ItemStack beecraft$getBelt() {
        return belt;
    }

    @Override
    public void beecraft$setBelt(ItemStack belt) {
        this.belt = belt;
    }

    @Override
    public ItemStack beecraft$getGloves() {
        return gloves;
    }

    @Override
    public void beecraft$setGloves(ItemStack gloves) {
        this.gloves = gloves;
    }
}
