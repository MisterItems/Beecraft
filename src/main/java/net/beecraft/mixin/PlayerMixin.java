package net.beecraft.mixin;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Pair;
import net.beecraft.ability.BeecraftAbilities;
import net.beecraft.ability.BeecraftAbility;
import net.beecraft.ability.BeecraftAbilityType;
import net.beecraft.attribute.ModAttributes;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.PollenModifier;
import net.beecraft.block.TokenType;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.command.TradeCommand;
import net.beecraft.effect.ModMobEffects;
import net.beecraft.entity.BeeType;
import net.beecraft.entity.EntityParaphernalia;
import net.beecraft.entity.ModEntities;
import net.beecraft.entity.ModEntityDataSerializers;
import net.beecraft.entity.custom.BeecraftBee;
import net.beecraft.entity.custom.CelestialRift;
import net.beecraft.entity.equipment.ParaphernaliaSlot;
import net.beecraft.item.EffectBonus;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.item.custom.TalismanItem;
import net.beecraft.menu.TradeData;
import net.beecraft.mixingainsboro.ModItemStack;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.mixingainsboro.ModServerLevel;
import net.beecraft.networking.payload.SetParaphernaliaPayload;
import net.beecraft.tag.ModBlockTags;
import net.beecraft.util.ModCodecs;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.*;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity implements ModPlayer {
    @Shadow
    @Final
    Inventory inventory;

    @Shadow
    public abstract void tick();

    @Shadow
    public abstract Inventory getInventory();

    @Shadow
    public abstract void displayClientMessage(Component chatComponent, boolean actionBar);

    @Shadow
    @Final
    private ItemCooldowns cooldowns;
    @Unique
    private static final EntityDataAccessor<SimpleContainer> DATA_BEES = SynchedEntityData.defineId(Player.class, ModEntityDataSerializers.SIMPLE_CONTAINER);
    @Unique
    private static final EntityDataAccessor<boolean[]> DATA_SLOTS = SynchedEntityData.defineId(Player.class, ModEntityDataSerializers.BOOLEAN_ARRAY);
    @Unique
    private static final EntityDataAccessor<Long> DATA_HONEY = SynchedEntityData.defineId(Player.class, EntityDataSerializers.LONG);
    @Unique
    private final TreeMap<BeeType, Set<BeecraftBee>> bees = new TreeMap<>();
    @Unique
    private final EntityParaphernalia paraphernalia = new EntityParaphernalia();
    @Unique
    private final Map<ParaphernaliaSlot, ItemStack> lastParaphernaliaItems = Util.makeEnumMap(ParaphernaliaSlot.class, slot -> ItemStack.EMPTY);
    @Unique
    @Nullable
    private TradeCommand.PendingTrade sentTrade = null;
    @Unique
    @Nullable
    private TradeData tickingTradeData = null;
    @Unique
    private long lastMove = Long.MAX_VALUE;
    @Unique
    @Nullable
    private BlockPos oBlockPos = null;
    @Unique
    private int gunpowderfulCounter = 0;
    @Unique
    private int repeaterCounter = 0;
    @Unique
    private int coagulatedCounter = 0;
    @Unique
    private int pollenRemainder = 0;
    @Unique
    private float distanceWalkedInPollen = 0;
    @Unique
    @Nullable
    private Vec3 oWalkPos = null;
    @Unique
    private ItemStack myMix = ItemStack.EMPTY;
    @Unique
    private long nextMix = Long.MIN_VALUE;

    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(CallbackInfo ci) {
        Level level = level();
        if (!level.isClientSide()) {
            long gameTime = level.getGameTime();
            if (!blockPosition().equals(oBlockPos)) {
                oBlockPos = blockPosition();
                lastMove = gameTime;
            } else if (gameTime - lastMove >= 6000) {
                ServerPlayer serverPlayer = (ServerPlayer) (Object) this;
                MinecraftServer server = ((ServerLevel) level).getServer();
                if (!server.isSingleplayerOwner(serverPlayer.nameAndId()) && !server.getPlayerList().isOp(serverPlayer.nameAndId()))
                    serverPlayer.connection.disconnect(Component.literal("Kicked to reserve server bandwidth and reduce lag."));
            }

            Map<ParaphernaliaSlot, ItemStack> map = null;

            for (ParaphernaliaSlot slot : ParaphernaliaSlot.values()) {
                ItemStack itemStack = lastParaphernaliaItems.get(slot);
                ItemStack itemStack2 = paraphernalia.get(slot);
                if (equipmentHasChanged(itemStack, itemStack2)) {
                    if (map == null) map = Maps.newEnumMap(ParaphernaliaSlot.class);

                    map.put(slot, itemStack2);
                    AttributeMap attributeMap = getAttributes();
                    if (!itemStack.isEmpty()) {
//                        stopLocationBasedEffects(itemStack, slot, attributeMap);
                        ((ModItemStack) (Object) itemStack).beecraft$forEachParaphernaliaModifier(slot, (holder, attributeModifier) -> {
                            AttributeInstance attributeInstance = attributeMap.getInstance(holder);
                            if (attributeInstance != null) attributeInstance.removeModifier(attributeModifier);
                        });
//                        EnchantmentHelper.stopLocationBasedEffects(itemStack, this, slot);
                    }
                }
            }

            if (map != null) {
                List<Pair<ParaphernaliaSlot, ItemStack>> list = Lists.newArrayListWithCapacity(map.size());
                for (Map.Entry<ParaphernaliaSlot, ItemStack> entry : map.entrySet()) {
                    ParaphernaliaSlot slot = entry.getKey();
                    ItemStack itemStack = entry.getValue().copy();
                    list.add(Pair.of(slot, itemStack));
                    lastParaphernaliaItems.put(slot, itemStack);
                }
                ((ServerLevel) level).getChunkSource().sendToTrackingPlayers(this, new ClientboundCustomPayloadPacket(new SetParaphernaliaPayload(getId(), list)));
            }

            if (map != null) {
                for (Map.Entry<ParaphernaliaSlot, ItemStack> entry : map.entrySet()) {
                    ParaphernaliaSlot slot = entry.getKey();
                    ItemStack itemStack2 = entry.getValue();
                    if (!itemStack2.isEmpty() && !itemStack2.isBroken()) {
                        ((ModItemStack) (Object) itemStack2).beecraft$forEachParaphernaliaModifier(slot, (holder, attributeModifier) -> {
                            AttributeInstance attributeInstance = getAttributes().getInstance(holder);
                            if (attributeInstance != null) {
                                attributeInstance.removeModifier(attributeModifier.id());
                                attributeInstance.addTransientModifier(attributeModifier);
                            }
                        });
//                        if (this.level() instanceof ServerLevel serverLevel) {
//                            EnchantmentHelper.runLocationChangedEffects(serverLevel, itemStack2, this, slot);
//                        }
                    }
                }
            }
        }
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void serverAiStep(CallbackInfo ci) {
        Level level = level();
        if (!level.isClientSide()) {
            if (tickingTradeData != null) {
                if (tickingTradeData.getSelfConfirm() && tickingTradeData.getOtherConfirm()) {
                    tickingTradeData.setTradeTime(tickingTradeData.getTradeTime() - 1);
                    if (tickingTradeData.getTradeTime() <= 0) {
                        tickingTradeData.trade();
                        tickingTradeData = null;
                    }
                } else tickingTradeData.setTradeTime(tickingTradeData.getMaxTradeTime());
            }
            if (sentTrade != null) {
                if (sentTrade.expireTime-- <= 0) {
                    ServerPlayer receiver = (ServerPlayer) level().getPlayerByUUID(sentTrade.receiver);
                    ServerPlayer sender = (ServerPlayer) level().getPlayerByUUID(sentTrade.sender);
                    if (sender != null && receiver != null) {
                        displayClientMessage(Component.literal("Your trade with ").append((sentTrade.sender.equals(getUUID()) ? receiver : sender).getDisplayName()).append(" has expired!").withStyle(ChatFormatting.RED), false);
                        ((ModPlayer) sender).beecraft$setSentTrade(null);
                        ((ModPlayer) receiver).beecraft$setSentTrade(null);
                    }
                    sentTrade = null;
                }
            }
            if (!bees.isEmpty()) {
                int i = 0;
                int count = 0;
                for (Set<BeecraftBee> beeb : bees.values())
                    count += beeb.size();
                for (Set<BeecraftBee> beeb : bees.values()) {
                    for (BeecraftBee bee : beeb) {
                        Matrix4f matt = new Matrix4f().rotate(tickCount * 0.1F + i * (Mth.PI * 2.0F / count), 0, -1, 0);
                        Vector3f vector = new Vector3f(0, 1, 1);
                        vector.mulPosition(matt);
                        Vec3 pos = getEyePosition();
                        bee.from = new Vec3(pos.x + vector.x, pos.y + vector.y, pos.z + vector.z);
                        if (bee.to == null) {
                            bee.setPos(bee.from);
                            bee.setYRot(getYRot());
                            i++;
                        }
                    }
                }
            }
            if (tickCount % 3 == 0) {
                boolean talisman = false;
                boolean compressor = false;
                boolean superCompressor = false;
                boolean multiPurposeCompressor = false;
                boolean allPurposeCompressor = false;
                boolean totalPurposeCompressor = false;
                boolean fruitJammer = false;
                boolean honeyCondenser = false;
                NonNullList<ItemStack> inventoryItems = inventory.getNonEquipmentItems();
                for (ItemStack item : inventoryItems) {
                    if (item.is(ModItems.STRENGTH_TALISMAN) || item.is(ModItems.ULTIMATE_TALISMAN_MKINF) || item.is(ModItems.ULTIMATE_TALISMAN_MKINFSQUARED))
                        addEffect(new MobEffectInstance(MobEffects.STRENGTH, 60, 0, false, false, true));
                    else if (!talisman && item.getItem() instanceof TalismanItem) {
                        talisman = true;
                        List<EffectBonus> eve = item.get(ModComponents.EFFECT_BONUSES);
                        for (EffectBonus bonus : eve)
                            addEffect(new MobEffectInstance(bonus.effect(), 60, bonus.level(), false, false, true));
                    } else if (!compressor && item.is(ModItems.POLLEN_COMPRESSOR))
                        compressor = true;
                    else if (!superCompressor && item.is(ModItems.SUPER_POLLEN_COMPRESSOR))
                        superCompressor = true;
                    else if (!multiPurposeCompressor && item.is(ModItems.MULTI_PURPOSE_COMPRESSOR))
                        multiPurposeCompressor = true;
                    else if (!allPurposeCompressor && item.is(ModItems.ALL_PURPOSE_COMPRESSOR))
                        allPurposeCompressor = true;
                    else if (!totalPurposeCompressor && item.is(ModItems.TOTAL_PURPOSE_COMPRESSOR))
                        totalPurposeCompressor = true;
                    else if (!fruitJammer && item.is(ModItems.FRUIT_JAMMER))
                        fruitJammer = true;
                    else if (!honeyCondenser && item.is(ModItems.HONEY_CONDENSER))
                        honeyCondenser = true;
                }
                if (compressor || superCompressor || multiPurposeCompressor || allPurposeCompressor || fruitJammer || honeyCondenser || totalPurposeCompressor) {
                    for (ItemStack itemStack : inventoryItems) {
                        if ((compressor || multiPurposeCompressor || allPurposeCompressor || totalPurposeCompressor) && itemStack.is(ModItems.POLLEN))
                            convert(itemStack, ModItems.POLLEN, ModItems.COMPRESSED_POLLEN, 16, 1);
                        else if ((superCompressor || multiPurposeCompressor || allPurposeCompressor || totalPurposeCompressor) && itemStack.is(ModItems.COMPRESSED_POLLEN))
                            convert(itemStack, ModItems.COMPRESSED_POLLEN, ModItems.SUPER_COMPRESSED_POLLEN, 16, 1);
                        else if ((multiPurposeCompressor || allPurposeCompressor || totalPurposeCompressor) && itemStack.is(ModItems.SUPER_COMPRESSED_POLLEN))
                            convert(itemStack, ModItems.SUPER_COMPRESSED_POLLEN, ModItems.SUPER_DUPER_COMPRESSED_POLLEN, 16, 1);
                        else if ((allPurposeCompressor || totalPurposeCompressor) && itemStack.is(ModItems.SUPER_DUPER_COMPRESSED_POLLEN))
                            convert(itemStack, ModItems.SUPER_DUPER_COMPRESSED_POLLEN, ModItems.GOD_POLLEN, 16, 1);
                        else if (totalPurposeCompressor && itemStack.is(ModItems.GOD_POLLEN))
                            convert(itemStack, ModItems.GOD_POLLEN, ModItems.PLATINUM_GOD_POLLEN, 16, 1);


                        if (fruitJammer || multiPurposeCompressor || allPurposeCompressor || totalPurposeCompressor) {
                            turnToJam(itemStack, ModItems.OAK_APPLE, ModItems.OAK_APPLE_JAM);
                            turnToJam(itemStack, ModItems.APRICOT, ModItems.APRICOT_JAM);
                            turnToJam(itemStack, ModItems.ELDERBERRIES, ModItems.ELDERBERRY_JAM);
                            turnToJam(itemStack, ModItems.GRAPES, ModItems.GRAPE_JAM);
                            turnToJam(itemStack, ModItems.OLIVE, ModItems.OLIVE_JAM);
                            turnToJam(itemStack, ModItems.BANANA, ModItems.BANANA_JAM);
                            turnToJam(itemStack, ModItems.FIG, ModItems.FIG_JAM);
                            turnToJam(itemStack, ModItems.CHERRIES, ModItems.CHERRIES_JAM);
                            turnToJam(itemStack, ModItems.AVOCADO, ModItems.AVOCADO_JAM);
                            turnToJam(itemStack, ModItems.RAISINS, ModItems.RAISIN_JAM);
                            turnToJam(itemStack, ModItems.SQUASH, ModItems.SQUASH_JAM);
                            turnToJam(itemStack, ModItems.GUAVA, ModItems.GUAVA_JAM);
                            turnToJam(itemStack, ModItems.MULTI_HYPHAE, ModItems.MULTI_HYPHAE_JAM);
                            turnToJam(itemStack, ModItems.PEAR, ModItems.PEAR_JAM);
                            turnToJam(itemStack, ModItems.PLUM, ModItems.PLUM_JAM);
                            turnToJam(itemStack, ModItems.BEANS, ModItems.BEANS_JAM);
                            turnToJam(itemStack, ModItems.PICKLE, ModItems.PICKLE_JAM);
                            turnToJam(itemStack, ModItems.AUBERGINE, ModItems.AUBERGINE_JAM);
                            turnToJam(itemStack, ModItems.CAYENNE_PEPPER, ModItems.CAYENNE_PEPPER_JAM);
                            turnToJam(itemStack, ModItems.HABANERO_PEPPER, ModItems.HABANERO_PEPPER_JAM);
                            turnToJam(itemStack, ModItems.TANGERINE, ModItems.TANGERINE_JAM);

                            turnToJam(itemStack, ModItems.POMEGRANATE, ModItems.POMEGRANATE_JAM);
                            turnToJam(itemStack, ModItems.PAPAYA, ModItems.PAPAYA_JAM);
                            turnToJam(itemStack, ModItems.DRAGONFRUIT, ModItems.DRAGONFRUIT_JAM);
                            turnToJam(itemStack, ModItems.STARFRUIT, ModItems.STARFRUIT_JAM);
                            turnToJam(itemStack, ModItems.RAMBUTAN, ModItems.RAMBUTAN_JAM);
                            turnToJam(itemStack, ModItems.DURIAN, ModItems.DURIAN_JAM);
                            turnToJam(itemStack, ModItems.PASSIONFRUIT, ModItems.PASSIONFRUIT_JAM);

                            turnToJam(itemStack, ModItems.SLIME_WAD, ModItems.UNUSUALLY_LARGE_SLIME_CHUNK);
                        }
//                        if (honeyCondenser || multiPurposeCompressor || allPurposeCompressor)
//                            convert(itemStack, ModItems.HONEY, ModItems.HONEY_JAR, 64, 1);
//                        if (allPurposeCompressor)
//                            convert(itemStack, ModItems.HONEY_JAR, ModItems.HONEY_CANISTER, 64, 1);
                    }
                }
            }

            if (tickCount % 5 == 0) {
                if ((Object) this instanceof ServerPlayer serverPlayer) {
                    BlockPos blockPos = blockPosition();
                    if (serverPlayer.hasEffect(ModMobEffects.SCULK)) {
                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.SCULK_BLOCK_BREAK), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1.0F, 2.0F, level().random.nextLong());
                        serverPlayer.connection.send(soundPacket);
                        TokenType.slimeLayersSpawn(serverPlayer.level(), blockPos, 1, false, true, true, 1);
                    }

                    int bombMultiplier = 0;
                    if (serverPlayer.hasEffect(ModMobEffects.BOMB_BOOST)) {
                        if (level().getRandom().nextFloat() <= (0.1F * (serverPlayer.getEffect(ModMobEffects.BOMB_BOOST).getAmplifier() + 1)))
                            bombMultiplier = 0;
                        else
                            bombMultiplier = 1;
                    }
                    int i2 = 1;
                    while (i2 <= (1 + bombMultiplier)) {
                        if (serverPlayer.hasEffect(ModMobEffects.EXPLOSIVE)) {
                            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.2F, 1.4F, level().random.nextLong());
                            serverPlayer.connection.send(soundPacket);
                            BlockPos boomPos = TokenType.findFirstPollenBelow(level, blockPos, 4);
                            if (boomPos == null) boomPos = blockPos;
                            TokenType.basicBombBreakPollen(level(), serverPlayer, boomPos);
                        }
                        if (serverPlayer.hasEffect(ModMobEffects.COMBUSTIBLE)) {
                            ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.WIND_CHARGE_BURST, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.55F, 0.6F, level().random.nextLong());
                            serverPlayer.connection.send(soundPacket);
                            BlockPos boomPos = TokenType.findFirstPollenBelow(level, blockPos, 4);
                            if (boomPos == null) boomPos = blockPos;
                            TokenType.oneBlockBreakPollen(level, serverPlayer, boomPos);
                            TokenType.oneBlockBreakPollen(level, serverPlayer, boomPos);
                            TokenType.oneBlockBreakPollen(level, serverPlayer, boomPos);
                            TokenType.oneBlockBreakPollen(level, serverPlayer, boomPos);
                            TokenType.spawnBombParticle(serverPlayer.level(), boomPos.above());
                        } else if (serverPlayer.hasEffect(ModMobEffects.GUNPOWDERFUL)) {
                            if (!serverPlayer.hasEffect(ModMobEffects.COMBUSTIBLE)) {
                                ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(SoundEvents.WIND_CHARGE_BURST, SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.35F, 1.75F, level().random.nextLong());
                                serverPlayer.connection.send(soundPacket);
                            }
                            BlockPos boomPos = TokenType.findFirstPollenBelow(level, blockPos, 4);
                            if (boomPos == null) boomPos = blockPos;
                            TokenType.oneBlockBreakPollen(level, serverPlayer, boomPos);
                            TokenType.oneBlockBreakPollen(level, serverPlayer, boomPos);
                            TokenType.spawnBombParticle(serverPlayer.level(), boomPos.above());
                        }
                        i2++;
                    }
                }
            }

            if (tickCount % 5 == 0) {
                Vec3 position = position();
                if (oWalkPos != null) {
                    BlockPos firstPollen = TokenType.findFirst(level, blockPosition(), 2, Direction.DOWN, ModBlockTags.POLLEN_BLOCK);
                    if (firstPollen != null)
                        distanceWalkedInPollen += (float) position.distanceTo(oWalkPos);
                }
                oWalkPos = position;
            }

            if (distanceWalkedInPollen >= 350.0F) {
                distanceWalkedInPollen = 0.0F;
                ItemStack belt = beecraft$getParaphernalia(ParaphernaliaSlot.BELT);
                if (belt.is(ModItems.INCENDIARY_BOMBSHELL_BELT) || belt.is(ModItems.VOLTAIC_ELECTRIBELT) || belt.is(ModItems.SLIMEGROWTH_SLUDGEBELT)) {
                    ArrayList<BlockPos> possibilities = new ArrayList<>(125);
                    BlockPos blockPos = blockPosition();
                    for (BlockPos cursor : BlockPos.betweenClosed(blockPos.offset(-3, -2, -3), blockPos.offset(3, 2, 3))) {
                        BlockState curState = level.getBlockState(cursor);
                        if (curState.getBlock() instanceof PollenBlock && curState.getValue(PollenBlock.MODIFIER) == PollenModifier.NONE)
                            possibilities.add(cursor.immutable());
                    }
                    if (!possibilities.isEmpty()) {
                        BlockPos ranPos = possibilities.get(random.nextInt(possibilities.size()));
                        BlockState ranState = level.getBlockState(ranPos);
                        level.setBlock(ranPos, ranState.setValue(PollenBlock.MODIFIER, PollenModifier.BLOSSOMING), 2);
                    }
                }
            }

            int celestialTier = (int) getAttributeValue(ModAttributes.CELESTIAL_TIER);

            if (celestialTier > 0) {
                if (tickCount % (1200 - (100 * celestialTier)) == 0) {
                    ArrayList<BlockPos> possibilities = new ArrayList<>();
                    BlockPos blockPos = blockPosition();
                    for (BlockPos cursor : BlockPos.betweenClosed(blockPos.offset(-1, -4, -1), blockPos.offset(1, 2, 1))) {
                        BlockState curState = level.getBlockState(cursor);
                        if (curState.getBlock() instanceof PollenBlock)
                            possibilities.add(cursor.immutable());
                    }
                    if (!possibilities.isEmpty()) {
                        BlockPos startPos = possibilities.get(random.nextInt(possibilities.size()));
                        possibilities.clear();
                        ArrayDeque<BlockPos> flood = new ArrayDeque<>();
                        flood.addFirst(startPos);

                        while (true) {
                            BlockPos cursor = flood.pollLast();
                            if (cursor == null) break;
                            for (Direction direction : Direction.Plane.HORIZONTAL) {
                                BlockPos relPos = cursor.relative(direction);
                                BlockState relState = level.getBlockState(relPos);
                                if (relState.getBlock() instanceof PollenBlock && !possibilities.contains(relPos)) {
                                    possibilities.add(relPos);
                                    flood.addFirst(relPos);
                                }
                            }
                        }
                    }
                    if (!possibilities.isEmpty()) {
                        BlockPos ranPos = possibilities.get(random.nextInt(possibilities.size()));
                        int duration = 400 + 150 * celestialTier;
                        CelestialRift rift = new CelestialRift(level);
                        rift.setPos(Vec3.atCenterOf(ranPos).add(0, 1.5, 0));
                        rift.setYRot(random.nextFloat() * Mth.TWO_PI);
                        rift.setDuration(duration);
                        level.addFreshEntity(rift);

                        ClientboundSoundEntityPacket soundPacket = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.END_PORTAL_FRAME_FILL), SoundSource.PLAYERS, (ServerPlayer) (Object) this, 1.0F, 1.0F, level.random.nextLong());
                        ((ServerPlayer) (Object) this).connection.send(soundPacket);
                    }
                }
                if (tickCount % 5 == 0) {
                    double inflation = 2 + celestialTier * 0.25;
                    List<CelestialRift> rifts = level.getEntitiesOfClass(CelestialRift.class, getBoundingBox().inflate(inflation));
                    for (int i = 0; i < rifts.size(); i++) {
                        TokenType.durationIncreasingEffect((Player) (Object) this, ModMobEffects.RIFT_PHASING, 10, 15);
                        ClientboundSoundEntityPacket soundPacket = new ClientboundSoundEntityPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.EVOKER_PREPARE_SUMMON), SoundSource.PLAYERS, (ServerPlayer) (Object) this, 0.15F, 1.0F, level.random.nextLong());
                        ((ServerPlayer) (Object) this).connection.send(soundPacket);
                    }
                }
            }
        }
    }

    @Unique
    private void turnToJam(ItemStack item, Item fruit, Item jam) {
        convert(item, fruit, jam, 64, 1);
    }

    @Unique
    private void convert(ItemStack item, Item fruit, Item jam, int fruitmount, int jammount) {
        int count = item.getCount();
        int jams = Mth.floorDiv(count, fruitmount);
        if (item.is(fruit) && jams > 0) {
            item.setCount(count - fruitmount * jams);
            inventory.add(new ItemStack(jam, jammount * jams));
        }
    }

    @Override
    public void onItemPickup(ItemEntity itemEntity) {
        super.onItemPickup(itemEntity);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(DATA_BEES, new SimpleContainer(13));
        builder.define(DATA_SLOTS, new boolean[13]);
        builder.define(DATA_HONEY, 0L);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void addAdditional(ValueOutput valueOutput, CallbackInfo ci) {
        ContainerHelper.saveAllItems(valueOutput.child("honey_pack"), beecraft$getBees().items);
        valueOutput.store("paraphernalia", EntityParaphernalia.CODEC, paraphernalia);
        valueOutput.store("cooldowns", ModCodecs.COOLDOWN_ENTRY_CODEC.listOf(), List.copyOf(cooldowns.cooldowns.entrySet()));
        valueOutput.putLong("honey", beecraft$getHoney());
        boolean[] slots = beecraft$getSlots();
        byte[] byteSlots = new byte[slots.length];
        for (int i = 0; i < slots.length; i++) byteSlots[i] = slots[i] ? (byte) 1 : (byte) 0;
        valueOutput.putByteArray("slots", byteSlots);
        valueOutput.putInt("gunpowderful_counter", gunpowderfulCounter);
        valueOutput.putInt("repeater_counter", repeaterCounter);
        valueOutput.putInt("coagulated_counter", coagulatedCounter);
        valueOutput.putInt("pollen_remainder", pollenRemainder);
        valueOutput.putFloat("distance_walked_in_pollen", distanceWalkedInPollen);
        valueOutput.store("my_mix", ItemStack.OPTIONAL_CODEC, myMix);
        valueOutput.putLong("next_mix", nextMix);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readAdditional(ValueInput valueInput, CallbackInfo ci) {
        SimpleContainer beesContainer = beecraft$getBees();
        ContainerHelper.loadAllItems(valueInput.childOrEmpty("honey_pack"), beesContainer.items);
        beecraft$setBees(beesContainer);
        valueInput.read("paraphernalia", EntityParaphernalia.CODEC).ifPresent(paraphernalia::setAll);
        valueInput.read("cooldowns", ModCodecs.COOLDOWN_ENTRY_CODEC.listOf()).ifPresent(entries -> {
            for (Map.Entry<Identifier, ItemCooldowns.CooldownInstance> entry : entries) {
                ItemCooldowns.CooldownInstance instance = entry.getValue();
                int duration = instance.endTime() - instance.startTime();
                cooldowns.cooldowns.put(entry.getKey(), new ItemCooldowns.CooldownInstance(cooldowns.tickCount, cooldowns.tickCount + duration));
            }
        });
        valueInput.getLong("honey").ifPresent(this::beecraft$setHoney);
        valueInput.getOptionalByteArray("slots").ifPresent(byteSlots -> {
            boolean[] slots = new boolean[13];
            for (int i = 0; i < byteSlots.length; i++) slots[i] = byteSlots[i] != 0;
            beecraft$setSlots(slots);
            beecraft$respawnBees();
        });
        valueInput.getInt("gunpowderful_counter").ifPresent(value -> gunpowderfulCounter = value);
        valueInput.getInt("repeater_counter").ifPresent(value -> repeaterCounter = value);
        valueInput.getInt("coagulated_counter").ifPresent(value -> coagulatedCounter = value);
        valueInput.getInt("pollen_remainder").ifPresent(value -> pollenRemainder = value);
        distanceWalkedInPollen = valueInput.getFloatOr("distance_walked_in_pollen", 0.0F);
        valueInput.read("my_mix", ItemStack.OPTIONAL_CODEC).ifPresent(value -> myMix = value);
        valueInput.getLong("next_mix").ifPresent(value -> nextMix = value);
    }

    @ModifyReturnValue(method = "createAttributes", at = @At("RETURN"))
    private static AttributeSupplier.Builder modifyAttributes(AttributeSupplier.Builder original) {
        return original
                .add(ModAttributes.POLLEN)
                .add(ModAttributes.DOUBLE_POLLEN_CHANCE)
                .add(ModAttributes.WHITE_POLLEN)
                .add(ModAttributes.YELLOW_POLLEN)
                .add(ModAttributes.GREEN_POLLEN)
                .add(ModAttributes.PINK_POLLEN)
                .add(ModAttributes.PURPLE_POLLEN)
                .add(ModAttributes.BLUE_POLLEN)
                .add(ModAttributes.RED_POLLEN)
                .add(ModAttributes.ORANGE_POLLEN)

                .add(ModAttributes.INSTANT_CONVERT_CHANCE)
                .add(ModAttributes.HONEY_FROM_SLIME)
                .add(ModAttributes.FRUIT_CHANCE)
                .add(ModAttributes.RARE_FRUIT_CHANCE)
                .add(ModAttributes.SEEDLING_CHANCE)
                .add(ModAttributes.SEEDLING_BONUS)
                .add(ModAttributes.SEEDLING_DUPE)

                .add(ModAttributes.MULTI_TOKEN_ACTIVATE)
                .add(ModAttributes.REDSTONE_MULTI_TOKEN_ACTIVATE)
                .add(ModAttributes.MULTI_TOOL_ACTIVATE)

                .add(ModAttributes.REPEATER_ABILITY_BONUS)
                .add(ModAttributes.REDSTONE_LAYER_EFFECTIVE_BONUS)
                .add(ModAttributes.BOMB_ABILITY_BONUS)

                .add(ModAttributes.CELESTIAL_TIER)
                ;
    }

    @Override
    public SimpleContainer beecraft$getBees() {
        return entityData.get(DATA_BEES);
    }

    @Override
    public void beecraft$setBees(SimpleContainer bees) {
        entityData.set(DATA_BEES, bees, true);
    }

    @Override
    public boolean[] beecraft$getSlots() {
        return entityData.get(DATA_SLOTS);
    }

    @Override
    public void beecraft$setSlots(boolean[] slots) {
        entityData.set(DATA_SLOTS, slots, true);
    }

    @Override
    public long beecraft$getHoney() {
        return entityData.get(DATA_HONEY);
    }

    @Override
    public void beecraft$setHoney(long slots) {
        entityData.set(DATA_HONEY, slots);
    }

    @Override
    public void beecraft$respawnBees() {
        beecraft$removeBees();
        bees.clear();

        for (ItemStack item : beecraft$getBees().items) {
            BeeType type = BeeType.BY_ICON.get(item.getItem());

            if (type == null) continue;
            BeecraftBee bee = new BeecraftBee(ModEntities.BEE, level());
            bee.setPos(position());
            bee.setBeeType(type);
            bee.setOwner((Player) (Object) this);
            Set<BeecraftBee> hasher = bees.getOrDefault(type, new HashSet<>());
            hasher.add(bee);
            bees.put(type, hasher);
            level().addFreshEntity(bee);
        }
    }

    @Override
    public void beecraft$removeBees() {
        for (Set<BeecraftBee> set : bees.values())
            for (BeecraftBee bee : set)
                bee.discard();
    }

    @Override
    public List<EntityDataAccessor<?>> beecraft$getPersistentEntityData() {
        return List.of(
                DATA_BEES,
                DATA_SLOTS,
                DATA_HONEY
        );
    }

    @Override
    public EntityParaphernalia beecraft$getParaphernalia() {
        return paraphernalia;
    }

    @Override
    public ItemStack beecraft$getParaphernalia(ParaphernaliaSlot slot) {
        return paraphernalia.get(slot);
    }

    @Override
    public void beecraft$setParaphernalia(ParaphernaliaSlot slot, ItemStack itemStack) {
        paraphernalia.set(slot, itemStack);
    }

    @Override
    public void beecraft$setTickingTradeData(@Nullable TradeData tradeData) {
        tickingTradeData = tradeData;
    }

    @Nullable
    @Override
    public TradeCommand.PendingTrade beecraft$getSentTrade() {
        return sentTrade;
    }

    @Override
    public void beecraft$setSentTrade(@Nullable TradeCommand.PendingTrade sentTrade) {
        this.sentTrade = sentTrade;
    }

    @Override
    public void beecraft$addToGunpowderfulCounter(int ticks) {
        if (getOffhandItem().is(ModItems.STEELCASEMENT_CORE)) {
            gunpowderfulCounter += ticks;
            if (gunpowderfulCounter >= 2400) {
                gunpowderfulCounter = 0;
                beecraft$useAbility(BeecraftAbilities.STEELCASEMENT_CORE);
            }
        }
    }

    @Override
    public void beecraft$addToRepeaterCounter() {
        if (getOffhandItem().is(ModItems.JIYGAS_INTELLECTUAL)) {
            repeaterCounter++;
            if (repeaterCounter >= 64) {
                repeaterCounter = 0;
                beecraft$useAbility(BeecraftAbilities.JIYGAS_INTELLECTUAL);
            }
        }
    }

    @Override
    public void beecraft$addToCoagulatedCounter() {
        if (getOffhandItem().is(ModItems.BIOFILM_NUCLEOTIDE)) {
            coagulatedCounter++;
            if (coagulatedCounter >= 48) {
                coagulatedCounter = 0;
                beecraft$useAbility(BeecraftAbilities.BIOFILM_NUCLEOTIDE);
            }
        }
    }

    @Override
    public void beecraft$useAbility(BeecraftAbilityType<?> abilityType) {
        if ((Object) this instanceof ServerPlayer serverPlayer) {
            BeecraftAbility ability = abilityType.create().apply(serverPlayer);
            ((ModServerLevel) level()).beecraft$addInitTickingAbility(ability);
        }
    }

    @ModifyReturnValue(method = "blockActionRestricted", at = @At(value = "RETURN:LAST"))
    private boolean youCanBreakMolehills(boolean original, @Local(ordinal = 0, argsOnly = true) Level level, @Local(ordinal = 0, argsOnly = true) BlockPos pos) {
        if (!original) return false;
        BlockState state = level.getBlockState(pos);
        return !state.is(ModBlocks.MOLEHILL);
    }

    @Override
    public int beecraft$getPollenRemainder() {
        return pollenRemainder;
    }

    @Override
    public void beecraft$setPollenRemainder(int remainder) {
        pollenRemainder = remainder;
    }

    @Override
    public ItemStack beecraft$getMix() {
        return myMix;
    }

    @Override
    public void beecraft$setMix(ItemStack mix) {
        myMix = mix;
    }

    @Override
    public long beecraft$getNextMixTime() {
        return nextMix;
    }

    @Override
    public void beecraft$setNextMixTime(long timestamp) {
        nextMix = timestamp;
    }
}
