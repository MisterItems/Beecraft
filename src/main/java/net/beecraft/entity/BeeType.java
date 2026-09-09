package net.beecraft.entity;

import io.netty.buffer.ByteBuf;
import net.beecraft.block.TokenType;
import net.beecraft.item.JellyBias;
import net.beecraft.item.ModItems;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public enum BeeType implements StringRepresentable {
    //400 slow bees
    //300 default bees
    //200 speedier bees
    //125 superfast bees
    BASIC("basic", UniformInt.of(250, 350), 0.0F, WeightedList.of(),
            () -> new ItemStack(ModItems.BASIC_BEE_ICON), JellyBias.NONE, false),
    HANK("hank", UniformInt.of(150, 250), 1F, WeightedList.of(TokenType.BOMB),
            () -> new ItemStack(ModItems.HANK_BEE_ICON), JellyBias.BOMB, false),
    SLIME("slime", UniformInt.of(250, 350), 1F, WeightedList.of(TokenType.SLIME),
            () -> new ItemStack(ModItems.SLIME_BEE_ICON), JellyBias.SLIME, false),
    BOOST("boost", UniformInt.of(250, 350), 0.55F, WeightedList.of(TokenType.BOOST),
            () -> new ItemStack(ModItems.BOOST_BEE_ICON), JellyBias.BOOST, false),
    SPEED("speed", UniformInt.of(150, 250), 0.5F, WeightedList.of(TokenType.SPEED),
            () -> new ItemStack(ModItems.SPEED_BEE_ICON), JellyBias.BOOST, false),
    REDSTONE("redstone", UniformInt.of(150, 250), 1F, WeightedList.of(TokenType.REDSTONE),
            () -> new ItemStack(ModItems.REDSTONE_BEE_ICON), JellyBias.REDSTONE, false),
    DEMO("demo", UniformInt.of(150, 250), 1.0F, WeightedList.<TokenType>builder().add(TokenType.BOMB, 65).add(TokenType.GUNPOWDERFUL, 35).build(),
            () -> new ItemStack(ModItems.DEMO_BEE_ICON), JellyBias.BOMB, false),
    REPEATER("repeater", UniformInt.of(250, 350), 1.0F, WeightedList.of(TokenType.REPEATER),
            () -> new ItemStack(ModItems.REPEATER_BEE_ICON), JellyBias.REDSTONE, false),
    FLOWER("flower", UniformInt.of(250, 350), 0.5F, WeightedList.of(TokenType.LESSER_CONVERSION),
            () -> new ItemStack(ModItems.FLOWER_BEE_ICON), JellyBias.BOOST, false),
    COAGULATED("coagulated", UniformInt.of(250, 350), 1F, WeightedList.of(TokenType.COAGULATED_SLIME),
            () -> new ItemStack(ModItems.COAGULATED_BEE_ICON), JellyBias.SLIME, false),
    KAMIKAZE("kamikaze", UniformInt.of(250, 350), 1.00F, WeightedList.<TokenType>builder().add(TokenType.BOMB_BOOST, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.KAMIKAZE_BEE_ICON), JellyBias.BOMB, false),
    TURBO("turbo", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.BOOST, 65).add(TokenType.SPEED, 35).build(),
            () -> new ItemStack(ModItems.TURBO_BEE_ICON), JellyBias.BOOST, false),
    MANLY("manly", UniformInt.of(150, 250), 0.0F, WeightedList.of(),
            () -> new ItemStack(ModItems.MANLY_BEE_ICON), JellyBias.BOOST, false),
    COMPARATOR("comparator", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.ELECTRIC, 35).add(TokenType.COMPARATOR, 65).build(),
            () -> new ItemStack(ModItems.COMPARATOR_BEE_ICON), JellyBias.REDSTONE, false),

    ATOMIC("atomic", UniformInt.of(250, 350), 0.8F, WeightedList.of(TokenType.ATOMIC),
            () -> new ItemStack(ModItems.ATOMIC_BEE_ICON), JellyBias.BOOST, false),
    NOTE_BLOCK("note_block", UniformInt.of(250, 350), 0.6F, WeightedList.of(TokenType.CRIT_CHANCE),
            () -> new ItemStack(ModItems.NOTE_BLOCK_BEE_ICON), JellyBias.BOOST, false),
    FORMIDI_BOMB("formidi_bomb", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB_CHAIN, 50).build(),
            () -> new ItemStack(ModItems.FORMIDI_BOMB_BEE_ICON), JellyBias.BOMB, false),
    CRYSTAL("crystal", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.CRYSTAL, 50).add(TokenType.ELECTRIC, 50).build(),
            () -> new ItemStack(ModItems.CRYSTAL_BEE_ICON), JellyBias.REDSTONE, false),
    OOZED("oozed", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.SLIME, 35).add(TokenType.OOZED, 65).build(),
            () -> new ItemStack(ModItems.OOZED_BEE_ICON), JellyBias.SLIME, false),

    MONSOON("monsoon", UniformInt.of(120, 180), 0F, WeightedList.of(),
            () -> new ItemStack(ModItems.MONSOON_BEE_ICON), JellyBias.NONE, true),
    CLOCKWORK("clockwork", UniformInt.of(350, 450), 1.0F, WeightedList.<TokenType>builder().add(TokenType.HASTE, 35).add(TokenType.SPEED, 65).build(),
            () -> new ItemStack(ModItems.CLOCKWORK_BEE_ICON), JellyBias.NONE, true),
    MICROWAVED("microwaved", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.BOOST, 70).add(TokenType.SPEED, 15).add(TokenType.CRIT_CHANCE, 15).build(),
            () -> new ItemStack(ModItems.MICROWAVED_BEE_ICON), JellyBias.NONE, true),
    MISSING_TEXTURE("missing_texture", UniformInt.of(100, 150), 1.0F, WeightedList.<TokenType>builder()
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
            () -> new ItemStack(ModItems.MISSING_TEXTURE_BEE_ICON), JellyBias.NONE, true),
    BLOSSOM("blossom", UniformInt.of(140, 180), 1.0F, WeightedList.of(TokenType.BLOSSOMING),
            () -> new ItemStack(ModItems.BLOSSOM_BEE_ICON), JellyBias.NONE, true),
    EXHAUSTED("exhausted", UniformInt.of(280, 320), 1.0F, WeightedList.of(TokenType.FATIGUE),
            () -> new ItemStack(ModItems.EXHAUSTED_BEE_ICON), JellyBias.NONE, true),
    COINFLIP("coinflip", UniformInt.of(350, 450), 1.0F, WeightedList.of(TokenType.COINFLIP),
            () -> new ItemStack(ModItems.COINFLIP_BEE_ICON), JellyBias.NONE, true),


    BOTE_BLOOST("bote_bloost", UniformInt.of(150, 250), 1F, WeightedList.<TokenType>builder().add(TokenType.BOOST, 50).add(TokenType.CRIT_CHANCE, 50).build(),
            () -> new ItemStack(ModItems.BOTE_BLOOST_BEE_ICON), JellyBias.BOOST, false),
    POWER_ROD("power_rod", UniformInt.of(150, 250), 1F, WeightedList.<TokenType>builder().add(TokenType.ELECTRIC, 85).add(TokenType.ATOMIC, 15).build(),
            () -> new ItemStack(ModItems.POWER_ROD_BEE_ICON), JellyBias.REDSTONE, false),
    QUASAR("quasar", UniformInt.of(150, 250), 1F, WeightedList.of(TokenType.QUASAR),
            () -> new ItemStack(ModItems.QUASAR_BEE_ICON), JellyBias.BOMB, false),
    SLUDGE("sludge", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.SLIME, 50).add(TokenType.SLUDGE, 50).build(),
            () -> new ItemStack(ModItems.SLUDGE_BEE_ICON), JellyBias.SLIME, false),

    // spawn gunpowder tokens and combustible tokens, combustible tokens convert your
    // gunpowderful seconds to combustible seconds, which is a more powerful version of gunpowderful
    DETONATOR("detonator", UniformInt.of(150, 250), 1.0F, WeightedList.<TokenType>builder().add(TokenType.GUNPOWDERFUL, 65).add(TokenType.COMBUSTIBLE, 35).build(),
            () -> new ItemStack(ModItems.DETONATOR_BEE_ICON), JellyBias.BOMB, false),

    // better repeater, token that does repeater shit but jumps +1 extra block and can break up to 32 blocks,
    // when jumping to a different redstone type, creates a purple spark that destroys
    // random pollen in a radius, ignoring the redstone layer above and applying a raw 10x multiplier
    IONIZED("ionized", UniformInt.of(250, 350), 1.0F, WeightedList.of(TokenType.IONIZER),
            () -> new ItemStack(ModItems.IONIZED_BEE_ICON), JellyBias.REDSTONE, false),

    // creates sculk catalyst that increases radius of sculkified layers whenever
    // a certain amount of slime or dense slime is broken around it
    // also grows slime that it spreads to
    SCULK("sculk", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.SLIME, 50).add(TokenType.SCULK, 50).build(),
            () -> new ItemStack(ModItems.SCULK_BEE_ICON), JellyBias.SLIME, false),

    // applies an effect that averages all of your stats based on level (maybe 2% -> 10%)
    UNIFORM("uniform", UniformInt.of(250, 350), 1.0F, WeightedList.of(TokenType.UNIFORM),
            () -> new ItemStack(ModItems.UNIFORM_BEE_ICON), JellyBias.BOOST, false),
    ;

    public static final StreamCodec<ByteBuf, BeeType> STREAM_CODEC = new StreamCodec<>() {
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
    public final WeightedList<TokenType> whatever;
    public final Supplier<ItemStack> icon;
    public final JellyBias beeClass;
    public static final Map<Item, BeeType> BY_ICON = Arrays.stream(values())
            .collect(Collectors.toMap(visibility -> visibility.icon.get().getItem(), visibility -> visibility));

    public static final WeightedList<BeeType> royalJellyRNG = WeightedList.<BeeType>builder()
            .add(BASIC, 40)
            .add(SPEED, 15)
            .add(HANK, 15)
            .add(BOOST, 15)
            .add(REDSTONE, 15)
            .build();

    public static final WeightedList<BeeType> majesticJellyRNG = WeightedList.<BeeType>builder()
            .add(SLIME, 30)
            .add(DEMO, 20)
            .add(REPEATER, 20)
            .add(FLOWER, 20)
            .build();

    public static final WeightedList<BeeType> sacriligiousJellyRNG = WeightedList.<BeeType>builder()
            .add(COAGULATED, 20)
            .add(MANLY, 20)
            .add(TURBO, 20)
            .add(KAMIKAZE, 20)
            .add(COMPARATOR, 20)
            .build();

    public static final WeightedList<BeeType> blasphemousJellyRNG = WeightedList.<BeeType>builder()
            .add(NOTE_BLOCK, 25)
            .add(ATOMIC, 25)
            .add(OOZED, 20)
            .add(FORMIDI_BOMB, 15)
            .add(CRYSTAL, 15)
            .build();

    public static final WeightedList<BeeType> eventJellyRNG = WeightedList.<BeeType>builder()
            .add(MONSOON, 25)
            .add(MISSING_TEXTURE, 25)
            .add(CLOCKWORK, 25)
            .add(MICROWAVED, 25)
            .add(BLOSSOM, 25)
            .add(EXHAUSTED, 25)
            .add(COINFLIP, 25)
            .build();

    public static final WeightedList<BeeType> evolvedJellyRNG = WeightedList.<BeeType>builder()
            .add(SLUDGE, 25)
            .add(BOTE_BLOOST, 25)
            .add(POWER_ROD, 25)
            .add(QUASAR, 25)
            .build();

    public static final WeightedList<BeeType> mutatedJellyRNG = WeightedList.<BeeType>builder()
            .add(DETONATOR, 25)
            .add(IONIZED, 25)
            .add(SCULK, 25)
            .add(UNIFORM, 25)
            .build();

    public final boolean ignoreCount;

    BeeType(String name, IntProvider collectionInterval, float tokenChance, WeightedList<TokenType> whatever, Supplier<ItemStack> icon, JellyBias beeClass, boolean ignoreCount) {
        this.name = name;
        this.collectionInterval = collectionInterval;
        this.tokenChance = tokenChance;
        this.whatever = whatever;
        this.icon = icon;
        this.beeClass = beeClass;
        this.ignoreCount = ignoreCount;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
