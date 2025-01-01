package net.misteritems.beecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.gameevent.GameEvent;
import net.misteritems.beecraft.entity.equipment.ParaphernaliaSlot;
import net.misteritems.beecraft.item.component.ModComponents;
import net.misteritems.beecraft.mixingainsboro.ModPlayer;

import java.util.Optional;

public record Paraphernalia(
        ParaphernaliaSlot slot,
        Holder<SoundEvent> equipSound,
        Optional<ResourceKey<EquipmentAsset>> assetId,
        Optional<ResourceLocation> cameraOverlay,
        Optional<HolderSet<EntityType<?>>> allowedEntities,
        boolean dispensable,
        boolean swappable,
        boolean damageOnHurt
) {
    public static final Codec<Paraphernalia> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ParaphernaliaSlot.CODEC.fieldOf("slot").forGetter(Paraphernalia::slot),
                            SoundEvent.CODEC.optionalFieldOf("equip_sound", SoundEvents.ARMOR_EQUIP_GENERIC).forGetter(Paraphernalia::equipSound),
                            ResourceKey.codec(EquipmentAssets.ROOT_ID).optionalFieldOf("asset_id").forGetter(Paraphernalia::assetId),
                            ResourceLocation.CODEC.optionalFieldOf("camera_overlay").forGetter(Paraphernalia::cameraOverlay),
                            RegistryCodecs.homogeneousList(Registries.ENTITY_TYPE).optionalFieldOf("allowed_entities").forGetter(Paraphernalia::allowedEntities),
                            Codec.BOOL.optionalFieldOf("dispensable", Boolean.valueOf(true)).forGetter(Paraphernalia::dispensable),
                            Codec.BOOL.optionalFieldOf("swappable", Boolean.valueOf(true)).forGetter(Paraphernalia::swappable),
                            Codec.BOOL.optionalFieldOf("damage_on_hurt", Boolean.valueOf(true)).forGetter(Paraphernalia::damageOnHurt)
                    )
                    .apply(instance, Paraphernalia::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, Paraphernalia> STREAM_CODEC = StreamCodec.composite(
            ParaphernaliaSlot.STREAM_CODEC,
            Paraphernalia::slot,
            SoundEvent.STREAM_CODEC,
            Paraphernalia::equipSound,
            ResourceKey.streamCodec(EquipmentAssets.ROOT_ID).apply(ByteBufCodecs::optional),
            Paraphernalia::assetId,
            ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs::optional),
            Paraphernalia::cameraOverlay,
            ByteBufCodecs.holderSet(Registries.ENTITY_TYPE).apply(ByteBufCodecs::optional),
            Paraphernalia::allowedEntities,
            ByteBufCodecs.BOOL,
            Paraphernalia::dispensable,
            ByteBufCodecs.BOOL,
            Paraphernalia::swappable,
            ByteBufCodecs.BOOL,
            Paraphernalia::damageOnHurt,
            Paraphernalia::new
    );

    public static Builder builder(ParaphernaliaSlot slot) {
        return new Builder(slot);
    }

    public static void onEquipItem(LivingEntity livingEntity, ParaphernaliaSlot slot, ItemStack oldItem, ItemStack newItem) {
        if (!livingEntity.level().isClientSide() && !livingEntity.isSpectator()) {
            boolean bl = newItem.isEmpty() && oldItem.isEmpty();
            if (!bl && !ItemStack.isSameItemSameComponents(oldItem, newItem) && !livingEntity.firstTick) {
                Paraphernalia paraphernalia = newItem.get(ModComponents.PARAPHERNALIA);
                if (!livingEntity.isSilent() && paraphernalia != null && slot == paraphernalia.slot())
                    livingEntity.level().playSeededSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), paraphernalia.equipSound(), livingEntity.getSoundSource(), 1.0F, 1.0F, livingEntity.getRandom().nextLong());
                livingEntity.gameEvent(paraphernalia != null ? GameEvent.EQUIP : GameEvent.UNEQUIP);
            }
        }
    }

    public InteractionResult swapWithEquipmentSlot(ItemStack itemStack, Player player) {
        ModPlayer modPlayer = (ModPlayer) player;
        Container paraphernalia = modPlayer.beecraft$getParaphernalia();
        ItemStack itemStack2 = paraphernalia.getItem(slot.ordinal());
        if ((!EnchantmentHelper.has(itemStack2, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE) || player.isCreative()) && !ItemStack.isSameItemSameComponents(itemStack, itemStack2)) {
            if (!player.level().isClientSide()) player.awardStat(Stats.ITEM_USED.get(itemStack.getItem()));
            if (itemStack.getCount() <= 1) {
                ItemStack itemStack3 = itemStack2.isEmpty() ? itemStack : itemStack2.copyAndClear();
                ItemStack itemStack4 = player.isCreative() ? itemStack.copy() : itemStack.copyAndClear();
                onEquipItem(player, slot, paraphernalia.getItem(slot.ordinal()), itemStack4);
                paraphernalia.setItem(slot.ordinal(), itemStack4);
                return InteractionResult.SUCCESS.heldItemTransformedTo(itemStack3);
            } else {
                ItemStack itemStack3 = itemStack2.copyAndClear();
                ItemStack itemStack4 = itemStack.consumeAndReturn(1, player);
                onEquipItem(player, slot, paraphernalia.getItem(slot.ordinal()), itemStack4);
                paraphernalia.setItem(slot.ordinal(), itemStack4);
                if (!player.getInventory().add(itemStack3)) player.drop(itemStack3, false);
                return InteractionResult.SUCCESS.heldItemTransformedTo(itemStack);
            }
        } else return InteractionResult.FAIL;
    }

    public boolean canBeEquippedBy(EntityType<?> entityType) {
        return allowedEntities.isEmpty() || allowedEntities.get().contains(entityType.builtInRegistryHolder());
    }

    public static class Builder {
        private final ParaphernaliaSlot slot;
        private Holder<SoundEvent> equipSound = SoundEvents.ARMOR_EQUIP_GENERIC;
        private Optional<ResourceKey<EquipmentAsset>> assetId = Optional.empty();
        private Optional<ResourceLocation> cameraOverlay = Optional.empty();
        private Optional<HolderSet<EntityType<?>>> allowedEntities = Optional.empty();
        private boolean dispensable = true;
        private boolean swappable = true;
        private boolean damageOnHurt = true;

        Builder(ParaphernaliaSlot slot) {
            this.slot = slot;
        }

        public Builder setEquipSound(Holder<SoundEvent> holder) {
            this.equipSound = holder;
            return this;
        }

        public Builder setAsset(ResourceKey<EquipmentAsset> resourceKey) {
            this.assetId = Optional.of(resourceKey);
            return this;
        }

        public Builder setCameraOverlay(ResourceLocation resourceLocation) {
            this.cameraOverlay = Optional.of(resourceLocation);
            return this;
        }

        public Builder setAllowedEntities(EntityType<?>... entityTypes) {
            return this.setAllowedEntities(HolderSet.direct(EntityType::builtInRegistryHolder, entityTypes));
        }

        public Builder setAllowedEntities(HolderSet<EntityType<?>> holderSet) {
            this.allowedEntities = Optional.of(holderSet);
            return this;
        }

        public Builder setDispensable(boolean dispensable) {
            this.dispensable = dispensable;
            return this;
        }

        public Builder setSwappable(boolean swappable) {
            this.swappable = swappable;
            return this;
        }

        public Builder setDamageOnHurt(boolean damageOnHurt) {
            this.damageOnHurt = damageOnHurt;
            return this;
        }

        public Paraphernalia build() {
            return new Paraphernalia(slot, equipSound, assetId, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt);
        }
    }
}