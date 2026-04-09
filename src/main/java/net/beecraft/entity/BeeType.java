package net.beecraft.entity;

import io.netty.buffer.ByteBuf;
import net.beecraft.block.TokenType;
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
            () -> new ItemStack(ModItems.BASIC_BEE_ICON), false),
    HANK("hank", UniformInt.of(150, 250), 1F, WeightedList.of(TokenType.BOMB),
            () -> new ItemStack(ModItems.HANK_BEE_ICON), false),
    SLIME("slime", UniformInt.of(250, 350), 1F, WeightedList.of(TokenType.SLIME),
            () -> new ItemStack(ModItems.SLIME_BEE_ICON), false),
    BOOST("boost", UniformInt.of(250, 350), 0.55F, WeightedList.of(TokenType.BOOST),
            () -> new ItemStack(ModItems.BOOST_BEE_ICON), false),
    SPEED("speed", UniformInt.of(150, 250), 0.5F, WeightedList.of(TokenType.SPEED),
            () -> new ItemStack(ModItems.SPEED_BEE_ICON), false),
    REDSTONE("redstone", UniformInt.of(150, 250), 1F, WeightedList.of(TokenType.REDSTONE),
            () -> new ItemStack(ModItems.REDSTONE_BEE_ICON), false),
    DEMO("demo", UniformInt.of(150, 250), 1.0F, WeightedList.<TokenType>builder().add(TokenType.BOMB, 65).add(TokenType.GUNPOWDERFUL, 35).build(),
            () -> new ItemStack(ModItems.DEMO_BEE_ICON), false),
    REPEATER("repeater", UniformInt.of(250, 350), 1.0F, WeightedList.of(TokenType.REPEATER),
            () -> new ItemStack(ModItems.REPEATER_BEE_ICON), false),
    FLOWER("flower", UniformInt.of(250, 350), 0.5F, WeightedList.of(TokenType.LESSER_CONVERSION),
            () -> new ItemStack(ModItems.FLOWER_BEE_ICON), false),
    COAGULATED("coagulated", UniformInt.of(250, 350), 1F, WeightedList.of(TokenType.COAGULATED_SLIME),
            () -> new ItemStack(ModItems.COAGULATED_BEE_ICON), false),
    KAMIKAZE("kamikaze", UniformInt.of(250, 350), 1.00F, WeightedList.<TokenType>builder().add(TokenType.BOMB_BOOST, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.KAMIKAZE_BEE_ICON), false),
    TURBO("turbo", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.BOOST, 65).add(TokenType.SPEED, 35).build(),
            () -> new ItemStack(ModItems.TURBO_BEE_ICON), false),
    MANLY("manly", UniformInt.of(150, 250), 0.0F, WeightedList.of(),
            () -> new ItemStack(ModItems.MANLY_BEE_ICON), false),
    COMPARATOR("comparator", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.ELECTRIC, 35).add(TokenType.COMPARATOR, 65).build(),
            () -> new ItemStack(ModItems.COMPARATOR_BEE_ICON), false),

    ATOMIC("atomic", UniformInt.of(250, 350), 0.8F, WeightedList.of(TokenType.ATOMIC),
            () -> new ItemStack(ModItems.ATOMIC_BEE_ICON), false),
    NOTE_BLOCK("note_block", UniformInt.of(250, 350), 0.6F, WeightedList.of(TokenType.CRIT_CHANCE),
            () -> new ItemStack(ModItems.NOTE_BLOCK_BEE_ICON), false),
    FORMIDI_BOMB("formidi_bomb", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB_CHAIN, 50).build(),
            () -> new ItemStack(ModItems.FORMIDI_BOMB_BEE_ICON), false),
    CRYSTAL("crystal", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.CRYSTAL, 50).add(TokenType.ELECTRIC, 50).build(),
            () -> new ItemStack(ModItems.CRYSTAL_BEE_ICON), false),
    OOZED("oozed", UniformInt.of(250, 350), 1F, WeightedList.<TokenType>builder().add(TokenType.SLIME, 35).add(TokenType.OOZED, 65).build(),
            () -> new ItemStack(ModItems.OOZED_BEE_ICON), false),

    MONSOON("monsoon", UniformInt.of(100, 150), 0F, WeightedList.of(),
            () -> new ItemStack(ModItems.MONSOON_BEE_ICON), true),
    CLOCKWORK("clockwork", UniformInt.of(350, 450), 1.0F, WeightedList.<TokenType>builder().add(TokenType.HASTE, 35).add(TokenType.SPEED, 65).build(),
            () -> new ItemStack(ModItems.CLOCKWORK_BEE_ICON), true),
    MICROWAVED("microwaved", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.BOOST, 85).add(TokenType.SPEED, 15).build(),
            () -> new ItemStack(ModItems.MICROWAVED_BEE_ICON), true),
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
            () -> new ItemStack(ModItems.MISSING_TEXTURE_BEE_ICON), true),

    BOTE_BLOOST("bote_bloost", UniformInt.of(150, 250), 1F, WeightedList.<TokenType>builder().add(TokenType.BOOST, 50).add(TokenType.CRIT_CHANCE, 50).build(),
            () -> new ItemStack(ModItems.BOTE_BLOOST_BEE_ICON), false),
    POWER_ROD("power_rod", UniformInt.of(150, 250), 1F, WeightedList.<TokenType>builder().add(TokenType.ELECTRIC, 85).add(TokenType.ATOMIC, 15).build(),
            () -> new ItemStack(ModItems.POWER_ROD_BEE_ICON), false),
    QUASAR("quasar", UniformInt.of(150, 250), 1F, WeightedList.of(TokenType.QUASAR),
            () -> new ItemStack(ModItems.QUASAR_BEE_ICON), false),
    SLUDGE("sludge", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.SLIME, 50).add(TokenType.SLUDGE, 50).build(),
            () -> new ItemStack(ModItems.SLUDGE_BEE_ICON), false),

    // spawn gunpowder tokens and combustible tokens, combustible tokens convert your
    // gunpowderful seconds to combustible seconds, which is a more powerful version of gunpowderful
    DETONATOR("detonator", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.GUNPOWDERFUL, 35).add(TokenType.COMBUSTIBLE, 15).build(),
            () -> new ItemStack(ModItems.DETONATOR_BEE_ICON), false),

    // better repeater, token that does repeater shit but jumps +1 extra block and can break up to 32 blocks,
    // when jumping to a different redstone type, creates a purple spark that destroys
    // random pollen in a radius, ignoring the redstone layer above and applying a raw 10x multiplier
    IONIZED("ionized", UniformInt.of(250, 350), 1.0F, WeightedList.of(TokenType.IONIZER),
            () -> new ItemStack(ModItems.IONIZED_BEE_ICON), false),

    // creates sculk catalyst that increases radius of sculkified layers whenever
    // a certain amount of slime or dense slime is broken around it
    // also grows slime that it spreads to
    SCULK("sculk", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.SLIME, 50).add(TokenType.SCULK, 50).build(),
            () -> new ItemStack(ModItems.SCULK_BEE_ICON), false),

    // applies an effect that averages all of your stats based on level (maybe 2% -> 10%)
    UNIFORM("uniform", UniformInt.of(250, 350), 1.0F, WeightedList.of(TokenType.UNIFORM),
            () -> new ItemStack(ModItems.UNIFORM_BEE_ICON), false),


    // the roaring knight cross cut
    SPLITBLAST("splitblast", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().add(TokenType.BOMB, 1).add(TokenType.GUNPOWDERFUL, 1).add(TokenType.SPLITBLAST, 1).build(),
            () -> new ItemStack(ModItems.SPLITBLAST_BEE_ICON), false),

    // creates a ball of lightning that rolls over the field, bouncing off the edges
    // breaks a plus shape on every block it rolls over and leaves a lasting
    // effect on the broken pollen that gives it a 2x multiplier for a few extra seconds
    ELECTROMETEOR("electrometeor", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.ELECTROMETEOR_BEE_ICON), false),

    // makes slime layers in a small radius magmatic, spreading the magma over time and then hardening after a few seconds
    // hardened layers drop 3x honey, but non-hardened magma layers drop 0x
    MAGMATIC("magmatic", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.MAGMATIC_BEE_ICON), false),

    // greatly boosts the regrowth of pollen in a 3x3 cube (square really) for some time
    // perhaps adds a small bonus as well maybe perchance it depends
    // maybe allow these to overlap
    CUBIC("cubic", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.CUBIC_BEE_ICON), false),


    // builds up seconds like gunpowderful, over time the effect increases in level until 10
    // when it runs out, make a big boom in a cross shape, thicker depending on level
    MAGNITUDE("magnitude", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.MAGNITUDE_BEE_ICON), false),

    // converts redstone/electric layers to plasma layers using a snake path
    // plasma layers grant a 7.5x bonus and 9x when crystallized and have +1 jump distance above electric
    // every repeater that crosses over them activates another 4 block repeater ability (this cannot trigger itself)
    PLASMAFUSE("plasmafuse", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.PLASMAFUSE_BEE_ICON), false),

    // freezes slime layers around it and applies a 5x bonus, but those layers can no longer be instamined
    // if frozen layers are melted by magma, or magma is frozen solid, it multiplies
    // the 3x and 5x bonuses together and instantly breaks all affected layers
    CRYOSTASIS("cryostasis", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.CRYOSTASIS_BEE_ICON), false),

    // creates a bubbling black liquid layer on top of random pollen in a radius
    // this temporarily randomizes the type, petals and fruit of the pollen
    // it also multiplies the pollen yield by 4x
    ABSTRACT("abstract", UniformInt.of(250, 350), 1.0F, WeightedList.<TokenType>builder().build(),
            () -> new ItemStack(ModItems.ABSTRACT_BEE_ICON), false),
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

    public static final WeightedList<BeeType> transmogrifiedJellyRNG = WeightedList.<BeeType>builder()

            .build();

    public static final WeightedList<BeeType> abstractJellyRNG = WeightedList.<BeeType>builder()

            .build();

    public final boolean ignoreCount;

    BeeType(String name, IntProvider collectionInterval, float tokenChance, WeightedList<TokenType> whatever, Supplier<ItemStack> icon, boolean ignoreCount) {
        this.name = name;
        this.collectionInterval = collectionInterval;
        this.tokenChance = tokenChance;
        this.whatever = whatever;
        this.icon = icon;
        this.ignoreCount = ignoreCount;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
