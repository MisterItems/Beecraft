package net.misteritems.beecraft.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.block.TokenType;
import net.misteritems.beecraft.item.ModItems;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public enum BeeType implements StringRepresentable {
    //300 default bees
    //200 speedier bees
    //125 superfast bees
    BASIC("basic", UniformInt.of(250, 350), 0.0F, SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.BASIC_BEE_ICON), false),
    HANK("hank", UniformInt.of(150, 250), 1F, SimpleWeightedRandomList.single(TokenType.BOMB),
            () -> new ItemStack(ModItems.HANK_BEE_ICON), false),
    SLIME("slime", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.single(TokenType.SLIME),
            () -> new ItemStack(ModItems.SLIME_BEE_ICON), false),
    BOOST("boost", UniformInt.of(250, 350), 0.55F, SimpleWeightedRandomList.single(TokenType.BOOST),
            () -> new ItemStack(ModItems.BOOST_BEE_ICON), false),
    SPEED("speed", UniformInt.of(150, 250), 0.5F, SimpleWeightedRandomList.single(TokenType.SPEED),
            () -> new ItemStack(ModItems.SPEED_BEE_ICON), false),
    REDSTONE("redstone", UniformInt.of(150, 250), 1F, SimpleWeightedRandomList.single(TokenType.REDSTONE),
            () -> new ItemStack(ModItems.REDSTONE_BEE_ICON), false),
    DEMO("demo", UniformInt.of(150, 250), 1.0F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 65).add(TokenType.GUNPOWDERFUL, 35).build(),
            () -> new ItemStack(ModItems.DEMO_BEE_ICON), false),
    REPEATER("repeater", UniformInt.of(250, 350), 1.0F, SimpleWeightedRandomList.single(TokenType.REPEATER),
            () -> new ItemStack(ModItems.REPEATER_BEE_ICON), false),
    FLOWER("flower", UniformInt.of(250, 350), 0.5F, SimpleWeightedRandomList.single(TokenType.LESSER_CONVERSION),
            () -> new ItemStack(ModItems.FLOWER_BEE_ICON), false),
    COAGULATED("coagulated", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.single(TokenType.COAGULATED_SLIME),
            () -> new ItemStack(ModItems.COAGULATED_BEE_ICON), false),
    KAMIKAZE("kamikaze", UniformInt.of(250, 350), 1.00F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB_BOOST, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.KAMIKAZE_BEE_ICON), false),
    TURBO("turbo", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOOST, 65).add(TokenType.SPEED, 35).build(),
            () -> new ItemStack(ModItems.TURBO_BEE_ICON), false),
    MANLY("manly", UniformInt.of(150, 250), 0.0F, SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.MANLY_BEE_ICON), false),
    COMPARATOR("comparator", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.ELECTRIC, 35).add(TokenType.COMPARATOR, 65).build(),
            () -> new ItemStack(ModItems.COMPARATOR_BEE_ICON), false),

    ATOMIC("atomic", UniformInt.of(250, 350), 0.8F, SimpleWeightedRandomList.single(TokenType.ATOMIC),
            () -> new ItemStack(ModItems.ATOMIC_BEE_ICON), false),
    NOTE_BLOCK("note_block", UniformInt.of(250, 350), 0.6F, SimpleWeightedRandomList.single(TokenType.CRIT_CHANCE),
            () -> new ItemStack(ModItems.NOTE_BLOCK_BEE_ICON), false),
    FORMIDI_BOMB("formidi_bomb", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB_CHAIN, 50).build(),
            () -> new ItemStack(ModItems.FORMIDI_BOMB_BEE_ICON), false),
    CRYSTAL("crystal", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.CRYSTAL, 50).add(TokenType.ELECTRIC, 50).build(),
            () -> new ItemStack(ModItems.CRYSTAL_BEE_ICON), false),
    OOZED("oozed", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.SLIME, 35).add(TokenType.OOZED, 65).build(),
            () -> new ItemStack(ModItems.OOZED_BEE_ICON), false),

    MONSOON("monsoon", UniformInt.of(100, 150), 0F, SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.MONSOON_BEE_ICON), true),
    CLOCKWORK("clockwork", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.HASTE, 35).add(TokenType.SPEED, 65).build(),
            () -> new ItemStack(ModItems.CLOCKWORK_BEE_ICON), true),
    MICROWAVED("microwaved", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOOST, 85).add(TokenType.SPEED, 15).build(),
            () -> new ItemStack(ModItems.MICROWAVED_BEE_ICON), true),
    MISSING_TEXTURE("missing_texture", UniformInt.of(100, 150), 1.0F, SimpleWeightedRandomList.<TokenType>builder()
            .add(TokenType.BOMB, 10)
            .add(TokenType.BOOST, 10)
            .add(TokenType.SLIME, 10)
            .add(TokenType.REDSTONE, 10)
            .add(TokenType.SPEED, 10)
            .add(TokenType.LESSER_CONVERSION, 10)
            .add(TokenType.BOMB_BOOST, 10)
            .add(TokenType.COAGULATED_SLIME, 10)
            .add(TokenType.MEGA_BOMB, 10)
            .add(TokenType.ELECTRIC, 10)
            .add(TokenType.REPEATER, 10)
            .build(),
            () -> new ItemStack(ModItems.MISSING_TEXTURE_BEE_ICON), true),

    SCULK("sculk", UniformInt.of(250, 350), 1.0F, SimpleWeightedRandomList.single(TokenType.SCULK),
            () -> new ItemStack(ModItems.SCULK_BEE_ICON), false),
    BOTE_BLOOST("bote_bloost", UniformInt.of(150, 250), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOOST, 50).add(TokenType.CRIT_CHANCE, 50).build(),
            () -> new ItemStack(ModItems.BOTE_BLOOST_BEE_ICON), false),
    POWER_ROD("power_rod", UniformInt.of(150, 250), 1F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.ELECTRIC, 50).add(TokenType.ATOMIC, 50).build(),
            () -> new ItemStack(ModItems.POWER_ROD_BEE_ICON), false),
    QUASAR("quasar", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.single(TokenType.MEGA_BOMB),
            () -> new ItemStack(ModItems.QUASAR_BEE_ICON), false);

    public static final StreamCodec<ByteBuf, BeeType> STREAM_CODEC = new StreamCodec<>() {
        @NotNull
        @Override
        public BeeType decode(ByteBuf buf) {
            return values()[buf.readInt()];
        }

        @Override
        public void encode(ByteBuf buf, BeeType dop) {
            buf.writeInt(dop.ordinal());
        }
    };
    public final String name;
    public final IntProvider collectionInterval;
    public final float tokenChance;
    public final SimpleWeightedRandomList<TokenType> whatever;
    public final Supplier<ItemStack> icon;
    public static final Map<Item, BeeType> BY_ICON = Arrays.stream(values())
            .collect(Collectors.toMap(visibility -> visibility.icon.get().getItem(), visibility -> visibility));


    public static final SimpleWeightedRandomList<BeeType> royalJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(BASIC, 40)
            .add(SPEED, 15)
            .add(HANK, 15)
            .add(BOOST, 15)
            .add(REDSTONE, 15)
            .build();

    public static final SimpleWeightedRandomList<BeeType> majesticJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(SLIME, 30)
            .add(DEMO, 20)
            .add(REPEATER, 20)
            .add(FLOWER, 20)
            .build();

    public static final SimpleWeightedRandomList<BeeType> sacriligiousJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(COAGULATED, 20)
            .add(MANLY, 20)
            .add(TURBO, 20)
            .add(KAMIKAZE, 20)
            .add(COMPARATOR, 20)
            .build();

    public static final SimpleWeightedRandomList<BeeType> blasphemousJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(NOTE_BLOCK, 25)
            .add(ATOMIC, 25)
            .add(OOZED, 20)
            .add(FORMIDI_BOMB, 15)
            .add(CRYSTAL, 15)
            .build();

    public static final SimpleWeightedRandomList<BeeType> eventJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(MONSOON, 25)
            .add(MISSING_TEXTURE, 25)
            .add(CLOCKWORK, 25)
            .add(MICROWAVED, 25)
            .build();

    public static final SimpleWeightedRandomList<BeeType> evolvedJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(SCULK, 25)
            .add(BOTE_BLOOST, 25)
            .add(POWER_ROD, 25)
            .add(QUASAR, 25)
            .build();

    public final boolean ignoreCount;

    BeeType(String name, IntProvider collectionInterval, float tokenChance, SimpleWeightedRandomList<TokenType> whatever, Supplier<ItemStack> icon, boolean ignoreCount) {
        this.name = name;
        this.collectionInterval = collectionInterval;
        this.tokenChance = tokenChance;
        this.whatever = whatever;
        this.icon = icon;
        this.ignoreCount = ignoreCount;
    }

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }
}
