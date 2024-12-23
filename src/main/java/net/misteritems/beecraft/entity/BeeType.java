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
    //300 base ticks
    //200 speedier bees
    BASIC("basic", UniformInt.of(250, 350), 0.0F, SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.BASIC_BEE_ICON)),
    HANK("hank", UniformInt.of(150, 250), 1F, SimpleWeightedRandomList.single(TokenType.BOMB),
            () -> new ItemStack(ModItems.HANK_BEE_ICON)),
    SLIME("slime", UniformInt.of(250, 350), 0.35F, SimpleWeightedRandomList.single(TokenType.SLIME),
            () -> new ItemStack(ModItems.SLIME_BEE_ICON)),
    BOOST("boost", UniformInt.of(250, 350), 0.4F, SimpleWeightedRandomList.single(TokenType.BOOST),
            () -> new ItemStack(ModItems.BOOST_BEE_ICON)),
    SPEED("speed", UniformInt.of(150, 250), 0.5F, SimpleWeightedRandomList.single(TokenType.SPEED),
            () -> new ItemStack(ModItems.SPEED_BEE_ICON)),
    REDSTONE("redstone", UniformInt.of(250, 350), 0.75F, SimpleWeightedRandomList.single(TokenType.REDSTONE),
            () -> new ItemStack(ModItems.REDSTONE_BEE_ICON)),
    DEMO("demo", UniformInt.of(150, 250), 1.0F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 65).add(TokenType.GUNPOWDERFUL, 35).build(),
            () -> new ItemStack(ModItems.DEMO_BEE_ICON)),
    REPEATER("repeater", UniformInt.of(250, 350), 1.0F, SimpleWeightedRandomList.single(TokenType.REPEATER),
            () -> new ItemStack(ModItems.REPEATER_BEE_ICON)),
    FLOWER("flower", UniformInt.of(250, 350), 0.5F, SimpleWeightedRandomList.single(TokenType.LESSER_CONVERSION),
            () -> new ItemStack(ModItems.FLOWER_BEE_ICON)),
    COAGULATED("coagulated", UniformInt.of(250, 350), 0.35F, SimpleWeightedRandomList.single(TokenType.COAGULATED_SLIME),
            () -> new ItemStack(ModItems.COAGULATED_BEE_ICON)),
    KAMIKAZE("kamikaze", UniformInt.of(250, 350), 1.00F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB_BOOST, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.KAMIKAZE_BEE_ICON)),
    TURBO("turbo", UniformInt.of(150, 250), 0.8F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOOST, 50).add(TokenType.SPEED, 50).build(),
            () -> new ItemStack(ModItems.TURBO_BEE_ICON)),
    MANLY("manly", UniformInt.of(150, 250), 0.0F, SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.MANLY_BEE_ICON)),
    COMPARATOR("comparator", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.ELECTRIC, 50).add(TokenType.COMPARATOR, 50).build(),
            () -> new ItemStack(ModItems.COMPARATOR_BEE_ICON)),

    ATOMIC("atomic", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.ATOMIC_BEE_ICON)),
    METALLIC("metallic", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.METALLIC_BEE_ICON)),
    FORMIDI_BOMB("formidi_bomb", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.FORMIDI_BOMB_BEE_ICON)),
    SALSA("salsa", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.SALSA_BEE_ICON)),

    MONSOON("monsoon", UniformInt.of(250, 350), 1F, SimpleWeightedRandomList.single(TokenType.BOMB),
            () -> new ItemStack(ModItems.MONSOON_BEE_ICON)),
    CLOCKWORK("clockwork", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.CLOCKWORK_BEE_ICON)),
    MICROWAVED("microwaved", UniformInt.of(250, 350), 0.7F, SimpleWeightedRandomList.<TokenType>builder().add(TokenType.BOMB, 50).add(TokenType.BOMB, 50).build(),
            () -> new ItemStack(ModItems.MICROWAVED_BEE_ICON)),
    MISSING_TEXTURE("missing_Texture", UniformInt.of(250, 350), 0.5F, SimpleWeightedRandomList.<TokenType>builder()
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
            .build(),
            () -> new ItemStack(ModItems.MISSING_TEXTURE_BEE_ICON)),
    ;
    //SimpleWeightedRandomList.<Integer>builder().add(1, 10).add(2, 20).build())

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
            .add(MISSING_TEXTURE, 25)
            .add(FORMIDI_BOMB, 20)
            .add(SALSA, 20)
            .add(BASIC, 20)
            .add(ATOMIC, 15)
            .build();

    public static final SimpleWeightedRandomList<BeeType> eventJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(MONSOON, 20)
            .add(METALLIC, 20)
            .add(CLOCKWORK, 20)
            .add(MICROWAVED, 20)
            .build();

    BeeType(String name, IntProvider collectionInterval, float tokenChance, SimpleWeightedRandomList<TokenType> whatever, Supplier<ItemStack> icon) {
        this.name = name;
        this.collectionInterval = collectionInterval;
        this.tokenChance = tokenChance;
        this.whatever = whatever;
        this.icon = icon;
    }

    @NotNull
    @Override
    public String getSerializedName() {
        return name;
    }

}
