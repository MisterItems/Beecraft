package net.beecraft.entity.custom;

import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.beecraft.entity.BeeType;
import net.beecraft.entity.ModEntities;
import net.beecraft.entity.ModEntityDataSerializers;
import net.beecraft.entity.SproutRarity;
import net.beecraft.item.ModItems;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.MathUtils;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.Vec3;

import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Sprout extends Entity {
    public static final EntityDataAccessor<Integer> HEALTH = SynchedEntityData.defineId(Sprout.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> MAX_HEALTH = SynchedEntityData.defineId(Sprout.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Long> END = SynchedEntityData.defineId(Sprout.class, EntityDataSerializers.LONG);
    public static final EntityDataAccessor<SproutRarity> RARITY = SynchedEntityData.defineId(Sprout.class, ModEntityDataSerializers.SPROUT_RARITY);
    public static final WeightedList<SproutRarity> RARITIES = WeightedList.<SproutRarity>builder()
            .add(SproutRarity.BASIC, 75)
            .add(SproutRarity.RARE, 25)
            .add(SproutRarity.EPIC, 12)
            .add(SproutRarity.LEGENDARY, 6)
            .add(SproutRarity.SUPREME, 3)
            .build();
    public int time = 0;
    public Set<EntityReference<Player>> contributors = new ObjectOpenHashSet<>();

    public Sprout(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    public Sprout(Level level) {
        this(ModEntities.SPROUT, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide()) {
            if (getRarity() == SproutRarity.UNSET)
                setRarity(RARITIES.getRandom(level().random).orElse(SproutRarity.BASIC));
            if (getHealth() > getMaxHealth()) {
                setYRot(level().random.nextFloat() * 360.0F);
                float healthScale = getRarity().healthScale;
                int theDog = (int) (getMaxHealth() * healthScale);
                setMaxHealth(theDog);
                setHealth(theDog);
            }
            long gameTime = level().getGameTime();
            if (getEnd() == Long.MIN_VALUE) setEnd(gameTime + time);
            long end = getEnd();
            if (gameTime >= end) discard();
            else if (getHealth() <= 0) pop();
        }
    }

    public void pop() {
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.playSound(null, blockPosition(), SoundEvents.FIREWORK_ROCKET_BLAST, SoundSource.PLAYERS, 1.0F, 1.0F);
            discard();
            Vec3 pos = position();
            if (getRarity() == SproutRarity.ZENITH) {
                for (EntityReference<Player> entityRef : contributors) {
                    Player player = entityRef.getEntity(serverLevel, Player.class);
                    if (player != null) {
                        int beeCount = 0;
                        for (ItemStack item : ((ModPlayer) player).beecraft$getBees().items) {
                            BeeType type = BeeType.BY_ICON.get(item.getItem());
                            if (type != null && !type.ignoreCount) beeCount++;
                        }
                        //TODO: YOUR BEE COUNT DOES NOT GO UP TO 20 SO JUST DONT DO THIS EXACTLY IDK DO SOME MAGIC
                        Pair<Item, Item> fruitItemPair = getFruitItems(serverLevel.random.nextInt(beeCount + 1));
                        float fruits = 0.0F;
                        float matter = 0.0F;
                        float rareFruits = 0.0F;
                        float wads = 0.0F;
                        popResource(serverLevel, pos.add(0, 1, 0), itemEntity -> {
                            itemEntity.setTarget(entityRef.getUUID());
                        }, new ItemStack(fruitItemPair.getFirst(), MathUtils.collapseChance(fruits, serverLevel.random)));
                        popResource(serverLevel, pos.add(0, 1, 0), itemEntity -> {
                            itemEntity.setTarget(entityRef.getUUID());
                        }, new ItemStack(fruitItemPair.getSecond(), MathUtils.collapseChance(rareFruits, serverLevel.random)));
                        popResource(serverLevel, pos.add(0, 1, 0), itemEntity -> {
                            itemEntity.setTarget(entityRef.getUUID());
                        }, new ItemStack(ModItems.SPROUT_MATTER, MathUtils.collapseChance(matter, serverLevel.random)));
                        popResource(serverLevel, pos.add(0, 1, 0), itemEntity -> {
                            itemEntity.setTarget(entityRef.getUUID());
                        }, new ItemStack(ModItems.SLIME_WAD, MathUtils.collapseChance(wads, serverLevel.random)));
                    }
                }
            } else {
                LootParams lootParams = new LootParams.Builder(serverLevel).create(LootContextParamSets.EMPTY);
                for (String tag : getTags()) {
                    ResourceKey<LootTable> resourceKey = getRarity().lootTables.get(tag);
                    if (resourceKey != null) {
                        LootTable lootTable = serverLevel.getServer().reloadableRegistries().getLootTable(resourceKey);
                        for (ItemStack itemStack : lootTable.getRandomItems(lootParams))
                            popResource(serverLevel, pos.add(0, 1, 0), itemEntity -> {
                            }, itemStack);
                    }
                }
            }
            serverLevel.sendParticles(ParticleTypes.END_ROD, true, true, pos.x, pos.y + 1, pos.z, 250, 0.5, 0.5, 0.5, 1.0);
        }
    }

    private Pair<Item, Item> getFruitItems(int field) {
        return switch (field) {
            case 2 -> Pair.of(ModItems.APRICOT, ModItems.POMEGRANATE);
            case 3 -> Pair.of(ModItems.ELDERBERRIES, ModItems.POMEGRANATE);
            case 4 -> Pair.of(ModItems.GRAPES, ModItems.PAPAYA);
            case 5 -> Pair.of(ModItems.OLIVE, ModItems.PAPAYA);
            case 6 -> Pair.of(ModItems.FIG, ModItems.PAPAYA);
            case 7 -> Pair.of(ModItems.BANANA, ModItems.DRAGONFRUIT);
            case 8 -> Pair.of(ModItems.CHERRIES, ModItems.DRAGONFRUIT);
            case 9 -> Pair.of(ModItems.AVOCADO, ModItems.DRAGONFRUIT);
            case 10 -> Pair.of(ModItems.RAISINS, ModItems.STARFRUIT);
            case 11 -> Pair.of(ModItems.SQUASH, ModItems.STARFRUIT);
            case 12 -> Pair.of(ModItems.GUAVA, ModItems.STARFRUIT);
            case 13 -> Pair.of(ModItems.MULTI_HYPHAE, ModItems.STARFRUIT);
            case 14 -> Pair.of(ModItems.PEAR, ModItems.DURIAN);
            case 15 -> Pair.of(ModItems.PLUM, ModItems.RAMBUTAN);
            case 16 -> Pair.of(ModItems.BEANS, ModItems.RAMBUTAN);
            case 17 -> Pair.of(ModItems.PICKLE, ModItems.RAMBUTAN);
            case 18 -> Pair.of(ModItems.AUBERGINE, ModItems.RAMBUTAN);
            case 19 -> Pair.of(ModItems.CAYENNE_PEPPER, ModItems.DURIAN);
            case 20 -> Pair.of(ModItems.HABANERO_PEPPER, ModItems.DURIAN);
            default -> Pair.of(ModItems.OAK_APPLE, ModItems.POMEGRANATE);
        };
    }

    public static void popResource(Level level, Vec3 pos, Consumer<ItemEntity> itemEntityConsumer, ItemStack stack) {
        double x = pos.x + Mth.nextDouble(level.random, -0.25, 0.25);
        double y = pos.y + Mth.nextDouble(level.random, -0.25, 0.25);
        double z = pos.z + Mth.nextDouble(level.random, -0.25, 0.25);
        popResource(level, () -> {
            ItemEntity itemEntity = new ItemEntity(level, x, y, z, stack, level.random.nextDouble() * 0.5 - 0.25, 0.5, level.random.nextDouble() * 0.5 - 0.25);
            itemEntityConsumer.accept(itemEntity);
            return itemEntity;
        }, stack);
    }

    public static void popResource(Level level, Supplier<ItemEntity> itemEntitySupplier, ItemStack stack) {
        if (level instanceof ServerLevel && !stack.isEmpty()) {
            ItemEntity itemEntity = itemEntitySupplier.get();
            itemEntity.setDefaultPickUpDelay();
            level.addFreshEntity(itemEntity);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(HEALTH, Integer.MAX_VALUE);
        builder.define(MAX_HEALTH, 0);
        builder.define(END, Long.MIN_VALUE);
        builder.define(RARITY, SproutRarity.UNSET);
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float f) {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput valueInput) {
        valueInput.getInt("health").ifPresent(this::setHealth);
        valueInput.getInt("max_health").ifPresent(this::setMaxHealth);
        valueInput.getLong("end").ifPresent(this::setEnd);
        valueInput.getInt("time").ifPresent(time -> this.time = time);
        valueInput.getInt("rarity").ifPresent(rarity -> setRarity(SproutRarity.values()[rarity]));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput valueOutput) {
        valueOutput.putInt("health", getHealth());
        valueOutput.putInt("max_health", getMaxHealth());
        valueOutput.putLong("end", getEnd());
        valueOutput.putInt("time", time);
        valueOutput.putInt("rarity", getRarity().ordinal());
    }

    public int getHealth() {
        return entityData.get(HEALTH);
    }

    public void setHealth(int health) {
        entityData.set(HEALTH, health);
    }

    public int getMaxHealth() {
        return entityData.get(MAX_HEALTH);
    }

    public void setMaxHealth(int maxHealth) {
        entityData.set(MAX_HEALTH, maxHealth);
    }

    public long getEnd() {
        return entityData.get(END);
    }

    public void setEnd(long end) {
        entityData.set(END, end);
    }

    public SproutRarity getRarity() {
        return entityData.get(RARITY);
    }

    public void setRarity(SproutRarity rarity) {
        entityData.set(RARITY, rarity);
    }
}
