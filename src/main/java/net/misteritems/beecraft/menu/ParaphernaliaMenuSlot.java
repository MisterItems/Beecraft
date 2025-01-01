package net.misteritems.beecraft.menu;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.Paraphernalia;
import net.misteritems.beecraft.item.component.ModComponents;
import org.jetbrains.annotations.Nullable;

public class ParaphernaliaMenuSlot extends Slot implements DisplacedSlot {
    private final LivingEntity owner;
    private final ParaphernaliaSlot slot;
    @Nullable
    private final ResourceLocation emptyIcon;
    private final ResourceLocation slotIcon;

    public ParaphernaliaMenuSlot(Container container, LivingEntity owner, ParaphernaliaSlot slot, int slotIndex, int x, int y, @Nullable ResourceLocation emptyIcon, ResourceLocation slotIcon) {
        super(container, slotIndex, x, y);
        this.owner = owner;
        this.slot = slot;
        this.emptyIcon = emptyIcon;
        this.slotIcon = slotIcon;
    }

    @Override
    public void setByPlayer(ItemStack newStack, ItemStack oldStack) {
        Paraphernalia.onEquipItem(owner, slot, oldStack, newStack);
        super.setByPlayer(newStack, oldStack);
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        Paraphernalia paraphernalia = stack.get(ModComponents.PARAPHERNALIA);
        return paraphernalia != null && paraphernalia.slot() == slot;
    }

    @Override
    public boolean mayPickup(Player player) {
        ItemStack itemStack = getItem();
        return (itemStack.isEmpty() || player.isCreative() || !EnchantmentHelper.has(itemStack, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)) && super.mayPickup(player);
    }

    @Nullable
    @Override
    public ResourceLocation getNoItemIcon() {
        return emptyIcon;
    }

    @Override
    @Nullable
    public ResourceLocation beecraft$getSlotIcon() {
        return slotIcon;
    }
}