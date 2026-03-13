package net.beecraft.block.entity.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.beecraft.block.ModBlocks;
import net.beecraft.block.custom.PollenBlock;
import net.beecraft.block.entity.ModBlockEntities;
import net.beecraft.mixingainsboro.ModPlayer;
import net.beecraft.util.ModCodecs;
import net.beecraft.util.MoleType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class HoneyConverterBlockEntity extends BlockEntity {
    public static final Codec<List<Map.Entry<EntityReference<Player>, RunningMoleConversion>>> PROCESSING_MOLES_CODEC = ModCodecs.entryCodec(EntityReference.<Player>codec(), RunningMoleConversion.CODEC).listOf();
    public static final Codec<List<Map.Entry<EntityReference<Player>, MoleType>>> STORED_MOLES_CODEC = ModCodecs.entryCodec(EntityReference.<Player>codec(), MoleType.CODEC).listOf();
    private final HashMap<EntityReference<Player>, HoneyConversionState> processing = new HashMap<>();
    private final HashMap<EntityReference<Player>, List<Integer>> stored = new HashMap<>();
    private final Map<EntityReference<Player>, RunningMoleConversion> processingMoles = new Object2ObjectOpenHashMap<>();
    private final Map<EntityReference<Player>, MoleType> storedMoles = new Object2ObjectOpenHashMap<>();
    private boolean animating = false;
    public int animateTicks = 0;

    public static class HoneyConversionState {
        public static final Codec<HoneyConversionState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        HoneyConversion.CODEC.listOf().fieldOf("left").forGetter(o -> o.left.stream().toList()),
                        ExtraCodecs.optionalEmptyMap(RunningHoneyConversion.CODEC).fieldOf("current").forGetter(o -> Optional.ofNullable(o.current))
                )
                .apply(instance, (left, current) -> new HoneyConversionState(new ArrayDeque<>(left), current.orElse(null))));

        public Deque<HoneyConversion> left;
        @Nullable
        public RunningHoneyConversion current;

        public HoneyConversionState(Deque<HoneyConversion> conversions, @Nullable RunningHoneyConversion current) {
            left = conversions;
            this.current = current;
        }

        public HoneyConversionState(Deque<HoneyConversion> conversions) {
            this(conversions, null);
        }
    }

    public record HoneyConversion(int duration, int amount) {
        public static final Codec<HoneyConversion> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        Codec.INT.fieldOf("duration").forGetter(HoneyConversion::duration),
                        Codec.INT.fieldOf("amount").forGetter(HoneyConversion::amount)
                )
                .apply(instance, HoneyConversion::new));
    }

    public record RunningHoneyConversion(long finishTime, int amount) {
        public static final Codec<RunningHoneyConversion> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        Codec.LONG.fieldOf("finish_time").forGetter(RunningHoneyConversion::finishTime),
                        Codec.INT.fieldOf("amount").forGetter(RunningHoneyConversion::amount)
                )
                .apply(instance, RunningHoneyConversion::new));
    }

    public record RunningMoleConversion(long finishTime, MoleType moleType) {
        public static final Codec<RunningMoleConversion> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        Codec.LONG.fieldOf("finish_time").forGetter(RunningMoleConversion::finishTime),
                        MoleType.CODEC.fieldOf("mole_type").forGetter(RunningMoleConversion::moleType)
                )
                .apply(instance, RunningMoleConversion::new));
    }

    public HoneyConverterBlockEntity(BlockPos pos, BlockState blockState) {
        this(ModBlockEntities.HONEY_CONVERTER, pos, blockState);
    }

    public HoneyConverterBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (!level.isClientSide()) {
            long gameTime = level.getGameTime();
            boolean changed = false;

            for (Iterator<Map.Entry<EntityReference<Player>, HoneyConversionState>> mapIter = processing.entrySet().iterator(); mapIter.hasNext(); ) {
                Map.Entry<EntityReference<Player>, HoneyConversionState> entry = mapIter.next();
                EntityReference<Player> playerReference = entry.getKey();
                HoneyConversionState playerConversions = entry.getValue();

                if (playerConversions.current == null) {
                    if (playerConversions.left.isEmpty()) {
                        mapIter.remove();
                        continue;
                    }
                    HoneyConversion top = playerConversions.left.pop();
                    playerConversions.current = new RunningHoneyConversion(gameTime + top.duration, top.amount);
                    changed = true;
                }

                RunningHoneyConversion conversion = playerConversions.current;
                if (conversion.finishTime <= gameTime) {
                    Player player = playerReference.getEntity(level, Player.class);
                    if (player != null) {
                        ((ModPlayer) player).beecraft$setHoney(((ModPlayer) player).beecraft$getHoney() + conversion.amount);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BEEHIVE_EXIT), SoundSource.BLOCKS, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 0.5F, 1.0F, level.random.nextLong());
                        ((ServerPlayer) player).connection.send(soundPacket);
                        ((ServerLevel) level).sendParticles(((ServerPlayer) player), new BlockParticleOption(ParticleTypes.BLOCK, Blocks.HONEY_BLOCK.defaultBlockState()), true, true, pos.getX() + 0.5F, pos.getY() + 1.1F, pos.getZ() + 0.5F, 10, 0.1, 0.1, 0.1, 0.05);

                    } else storeHoney(playerReference, conversion.amount);

                    playerConversions.current = null;
                    changed = true;
                }
            }
            if (changed) setChanged();
            if (animating && (processing.isEmpty() && processingMoles.isEmpty())) {
                animating = false;
                level.blockEvent(pos, ModBlocks.HONEY_CONVERTER, 1, 0);
                setChanged();
            } else if (!animating && (!processing.isEmpty() || !processingMoles.isEmpty())) {
                animating = true;
                level.blockEvent(pos, ModBlocks.HONEY_CONVERTER, 1, 1);
                setChanged();
            }

            for (Iterator<Map.Entry<EntityReference<Player>, RunningMoleConversion>> iterator = processingMoles.entrySet().iterator(); iterator.hasNext(); ) {
                Map.Entry<EntityReference<Player>, RunningMoleConversion> entry = iterator.next();
                EntityReference<Player> playerReference = entry.getKey();
                RunningMoleConversion moleConversion = entry.getValue();

                if (moleConversion.finishTime <= gameTime) {
                    Player player = playerReference.getEntity(level, Player.class);
                    MoleType moleType = moleConversion.moleType;
                    if (player != null) {
                        ItemStack residueItem = moleType.createResidueItem();
                        PollenBlock.popPlayerboundResource(level, pos.relative(Direction.UP), residueItem, player);

                        ClientboundSoundPacket soundPacket = new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BEEHIVE_EXIT), SoundSource.BLOCKS, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 0.5F, 1.0F, level.random.nextLong());
                        ((ServerPlayer) player).connection.send(soundPacket);
                        ((ServerLevel) level).sendParticles(((ServerPlayer) player), new ItemParticleOption(ParticleTypes.ITEM, residueItem), true, true, pos.getX() + 0.5F, pos.getY() + 1.1F, pos.getZ() + 0.5F, 10, 0.1, 0.1, 0.1, 0.05);
                    } else storeMole(playerReference, moleType);
                    iterator.remove();
                }
            }
        } else {
            animateTicks++;
        }
    }

    public void processPollen(EntityReference<Player> player, int duration, int amount) {
        processPollen(player, new HoneyConversion(duration, amount));
    }

    public void processPollen(EntityReference<Player> player, HoneyConversion conversion) {
        HoneyConversionState list = processing.getOrDefault(player, new HoneyConversionState(new ArrayDeque<>()));
        list.left.add(conversion);
        processing.put(player, list);
        setChanged();
    }

    public boolean tryProcessMole(EntityReference<Player> player, int duration, MoleType moleType) {
        if (!storedMoles.containsKey(player) && !processingMoles.containsKey(player)) {
            processingMoles.put(player, new RunningMoleConversion(level.getGameTime() + duration, moleType));
            setChanged();
            return true;
        }
        return false;
    }

    public void storeHoney(EntityReference<Player> player, int amount) {
        List<Integer> list = stored.getOrDefault(player, new ArrayList<>());
        list.add(amount);
        stored.put(player, list);
        setChanged();
    }

    public void storeMole(EntityReference<Player> player, MoleType moleType) {
        if (!storedMoles.containsKey(player)) {
            storedMoles.put(player, moleType);
            setChanged();
        }
    }

    @Nullable
    public List<Integer> getStoredHoney(EntityReference<Player> player) {
        return stored.get(player);
    }

    @Nullable
    public MoleType getStoredMole(EntityReference<Player> player) {
        return storedMoles.get(player);
    }

    public void clearStoredHoney(EntityReference<Player> player) {
        stored.remove(player);
    }

    public void clearStoredMole(EntityReference<Player> player) {
        storedMoles.remove(player);
    }

    public boolean getAnimating() {
        return animating;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("processing", ModCodecs.HONEY_CONVERSION_LIST_CODEC, processing);
        output.store("stored", ModCodecs.STORED_HONEY_CONVERSION_LIST_CODEC, stored);

        output.store("processing_moles", PROCESSING_MOLES_CODEC, processingMoles.entrySet().stream().toList());
        output.store("stored_moles", STORED_MOLES_CODEC, storedMoles.entrySet().stream().toList());

        output.putBoolean("animating", animating);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.read("processing", ModCodecs.HONEY_CONVERSION_LIST_CODEC).ifPresent(value -> {
            processing.clear();
            processing.putAll(value);
        });
        input.read("stored", ModCodecs.STORED_HONEY_CONVERSION_LIST_CODEC).ifPresent(value -> {
            stored.clear();
            stored.putAll(value);
        });

        input.read("processing_moles", PROCESSING_MOLES_CODEC).ifPresent(value -> {
            processingMoles.clear();
            for (Map.Entry<EntityReference<Player>, RunningMoleConversion> entry : value) processingMoles.put(entry.getKey(), entry.getValue());
        });
        input.read("stored_moles", STORED_MOLES_CODEC).ifPresent(value -> {
            storedMoles.clear();
            for (Map.Entry<EntityReference<Player>, MoleType> entry : value) storedMoles.put(entry.getKey(), entry.getValue());
        });

        animating = input.getBooleanOr("animating", false);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        tag.putBoolean("animating", animating);
        return tag;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public boolean triggerEvent(int id, int type) {
        if (id == 1) {
            animating = type != 0;
            return true;
        } else {
            return super.triggerEvent(id, type);
        }
    }
}
