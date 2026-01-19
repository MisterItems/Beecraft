package net.beecraft.menu;

import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.Paraphernalia;
import net.beecraft.item.component.ModComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.Nullable;

public class ParaphernaliaMenuSlot extends Slot implements DisplacedSlot {
    private final LivingEntity owner;
    private final ParaphernaliaSlot slot;
    @Nullable
    private final Identifier emptyIcon;
    private final Identifier slotIcon;

    public ParaphernaliaMenuSlot(Container container, LivingEntity owner, ParaphernaliaSlot slot, int slotIndex, int x, int y, @Nullable Identifier emptyIcon, Identifier slotIcon) {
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
    public Identifier getNoItemIcon() {
        return emptyIcon;
    }

    @Nullable
    @Override
    public Identifier beecraft$getSlotIcon() {
        return slotIcon;
    }
}