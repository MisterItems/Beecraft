package net.beecraft.entity;

import com.mojang.serialization.Codec;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public class EntityParaphernalia {
    public static final Codec<EntityParaphernalia> CODEC = Codec.unboundedMap(ParaphernaliaSlot.CODEC, ItemStack.CODEC).xmap((map) -> {
        EnumMap<ParaphernaliaSlot, ItemStack> enumMap = new EnumMap<>(ParaphernaliaSlot.class);
        enumMap.putAll(map);
        return new EntityParaphernalia(enumMap);
    }, (entityParaphernalia) -> {
        Map<ParaphernaliaSlot, ItemStack> map = new EnumMap<>(entityParaphernalia.items);
        map.values().removeIf(ItemStack::isEmpty);
        return map;
    });
    private final EnumMap<ParaphernaliaSlot, ItemStack> items;

    private EntityParaphernalia(EnumMap<ParaphernaliaSlot, ItemStack> items) {
        super();
        this.items = items;
    }

    public EntityParaphernalia() {
        this(new EnumMap<>(ParaphernaliaSlot.class));
    }

    public ItemStack set(ParaphernaliaSlot slot, ItemStack stack) {
        return Objects.requireNonNullElse(items.put(slot, stack), ItemStack.EMPTY);
    }

    public ItemStack get(ParaphernaliaSlot slot) {
        return items.getOrDefault(slot, ItemStack.EMPTY);
    }

    public boolean isEmpty() {
        for (ItemStack itemStack : items.values()) if (!itemStack.isEmpty()) return false;
        return true;
    }

    public void tick(Entity entity) {
        for (Map.Entry<ParaphernaliaSlot, ItemStack> entry : items.entrySet()) {
            ItemStack itemStack = entry.getValue();
            if (!itemStack.isEmpty()) itemStack.inventoryTick(entity.level(), entity, null);
        }
    }

    public void setAll(EntityParaphernalia equipment) {
        items.clear();
        items.putAll(equipment.items);
    }

    public void dropAll(LivingEntity entity) {
        for (ItemStack itemStack : items.values()) entity.drop(itemStack, true, false);
        clear();
    }

    public void clear() {
        items.replaceAll((equipmentSlot, itemStack) -> ItemStack.EMPTY);
    }
}
