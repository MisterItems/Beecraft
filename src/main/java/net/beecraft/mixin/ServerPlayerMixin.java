package net.beecraft.mixin;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.Beecraft;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.component.custom.InventoryItemAttributes;
import net.beecraft.mixingainsboro.ModAttributeMap;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.TrackedInventoryItemAttributeModifier;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends PlayerMixin {
    @Shadow
    public abstract ServerLevel level();

    protected ServerPlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "restoreFrom", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;getEntityData()Lnet/minecraft/network/syncher/SynchedEntityData;", ordinal = 0))
    private void keepPersistentEntityData(ServerPlayer that, boolean keepEverything, CallbackInfo ci) {
        ((ModPlayer) that).beecraft$removeBees();
        for (EntityDataAccessor<?> data : beecraft$getPersistentEntityData()) copyData(data, that);
        beecraft$respawnBees();
    }

    @Inject(method = "drop(Lnet/minecraft/world/item/ItemStack;ZZ)Lnet/minecraft/world/entity/item/ItemEntity;", at = @At(value = "TAIL"))
    private void setChangedOnDrop(ItemStack stack, boolean randomizeMotion, boolean includeThrower, CallbackInfoReturnable<ItemEntity> cir) {
        inventory.setChanged();
    }

    @Unique
    public <T> void copyData(EntityDataAccessor<T> key, ServerPlayer other) {
        getEntityData().set(key, other.getEntityData().get(key));
    }

    @Unique
    private int inventoryTimesChanged = Integer.MIN_VALUE;

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(CallbackInfo ci) {
        if (tickCount % 10 == 0) {
            int timesChanged = inventory.getTimesChanged();
            if (inventoryTimesChanged != timesChanged) {
                inventoryTimesChanged = timesChanged;

                AttributeMap attributes = getAttributes();
                Object2ObjectOpenHashMap<Identifier, List<TrackedInventoryItemAttributeModifier.Entry>> modifierMap = ((ModAttributeMap) attributes).beecraft$activeInventoryModifiers();
                for (List<TrackedInventoryItemAttributeModifier.Entry> entries : modifierMap.values())
                    for (TrackedInventoryItemAttributeModifier.Entry entry : entries)
                        attributes.getInstance(entry.attribute()).removeModifier(entry.modifier().id());
                modifierMap.clear();

                item:
                for (ItemStack itemStack : inventory) {
                    InventoryItemAttributes itemAttributes = itemStack.get(ModComponents.INVENTORY_ITEM_ATTRIBUTES);
                    if (itemAttributes != null) {
                        Identifier identifier = itemAttributes.identifier();
                        if (!modifierMap.containsKey(identifier)) {
                            for (Identifier incompatible : itemAttributes.incompatible())
                                if (modifierMap.containsKey(incompatible)) continue item;
                            List<InventoryItemAttributes.Entry> modifiers = itemAttributes.modifiers();
                            ArrayList<TrackedInventoryItemAttributeModifier.Entry> entries = new ArrayList<>(modifiers.size());
                            RandomSource random = getRandom();
                            for (InventoryItemAttributes.Entry modifier : modifiers) {
                                Holder<Attribute> attribute = modifier.attribute();
                                AttributeInstance attributeInstance = attributes.getInstance(attribute);
                                AttributeModifier attributeModifier = new AttributeModifier(Beecraft.id(new UUID(random.nextLong(), random.nextLong()).toString()), modifier.amount(), modifier.operation());
                                attributeInstance.addOrUpdateTransientModifier(attributeModifier);
                                entries.add(new TrackedInventoryItemAttributeModifier.Entry(modifier.attribute(), attributeModifier));
                            }
                            modifierMap.put(identifier, entries);
                        }
                    }
                }
            }
        }
    }
}
