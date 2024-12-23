package net.misteritems.beecraft.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.misteritems.beecraft.item.ModItems;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public enum BeeType implements StringRepresentable {
    //300 base ticks
    //200 speedier bees
    BASIC("basic", UniformInt.of(250, 350), 0.0F, net.minecraft.util.random.SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.BASIC_BEE_ICON)),
    HANK("hank", UniformInt.of(150, 250), 1F, net.minecraft.util.random.SimpleWeightedRandomList.single(1),
            () -> new ItemStack(ModItems.HANK_BEE_ICON)),
    SLIME("slime", UniformInt.of(250, 350), 0.35F, net.minecraft.util.random.SimpleWeightedRandomList.single(3),
            () -> new ItemStack(ModItems.SLIME_BEE_ICON)),
    BOOST("boost", UniformInt.of(250, 350), 0.4F, net.minecraft.util.random.SimpleWeightedRandomList.single(2),
            () -> new ItemStack(ModItems.BOOST_BEE_ICON)),
    SPEED("speed", UniformInt.of(150, 250), 0.5F, net.minecraft.util.random.SimpleWeightedRandomList.single(5),
            () -> new ItemStack(ModItems.SPEED_BEE_ICON)),
    REDSTONE("redstone", UniformInt.of(250, 350), 0.75F, net.minecraft.util.random.SimpleWeightedRandomList.single(4),
            () -> new ItemStack(ModItems.REDSTONE_BEE_ICON)),
    DEMO("demo", UniformInt.of(150, 250), 1.0F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 65).add(14, 35).build(),
            () -> new ItemStack(ModItems.DEMO_BEE_ICON)),
    REPEATER("repeater", UniformInt.of(250, 350), 1.0F, net.minecraft.util.random.SimpleWeightedRandomList.single(7),
            () -> new ItemStack(ModItems.REPEATER_BEE_ICON)),
    FLOWER("flower", UniformInt.of(250, 350), 0.5F, net.minecraft.util.random.SimpleWeightedRandomList.single(6),
            () -> new ItemStack(ModItems.FLOWER_BEE_ICON)),
    COAGULATED("coagulated", UniformInt.of(250, 350), 0.35F, net.minecraft.util.random.SimpleWeightedRandomList.single(9),
            () -> new ItemStack(ModItems.COAGULATED_BEE_ICON)),
    KAMIKAZE("kamikaze", UniformInt.of(250, 350), 1.00F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(8, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.KAMIKAZE_BEE_ICON)),
    TURBO("turbo", UniformInt.of(150, 250), 0.8F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(2, 50).add(5, 50).build(),
            () -> new ItemStack(ModItems.TURBO_BEE_ICON)),
    MANLY("manly", UniformInt.of(150, 250), 0.0F, net.minecraft.util.random.SimpleWeightedRandomList.empty(),
            () -> new ItemStack(ModItems.MANLY_BEE_ICON)),
    COMPARATOR("comparator", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(11, 50).add(12, 50).build(),
            () -> new ItemStack(ModItems.COMPARATOR_BEE_ICON)),

    ATOMIC("atomic", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.ATOMIC_BEE_ICON)),
    METALLIC("metallic", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.METALLIC_BEE_ICON)),
    FORMIDI_BOMB("formidi_bomb", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.FORMIDI_BOMB_BEE_ICON)),
    SALSA("salsa", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.SALSA_BEE_ICON)),

    MONSOON("monsoon", UniformInt.of(250, 350), 1F, net.minecraft.util.random.SimpleWeightedRandomList.single(7),
            () -> new ItemStack(ModItems.MONSOON_BEE_ICON)),
    CLOCKWORK("clockwork", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.CLOCKWORK_BEE_ICON)),
    MICROWAVED("microwaved", UniformInt.of(250, 350), 0.7F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder().add(1, 50).add(1, 50).build(),
            () -> new ItemStack(ModItems.MICROWAVED_BEE_ICON)),
    MISSING_TEXTURE("missing_Texture", UniformInt.of(250, 350), 0.5F, net.minecraft.util.random.SimpleWeightedRandomList.<Integer>builder()
            .add(1, 10)
            .add(2, 10)
            .add(3, 10)
            .add(4, 10)
            .add(5, 10)
            .add(6, 10)
            .add(8, 10)
            .add(9, 10)
            .add(10, 10)
            .add(11, 10)
            .build(),
            () -> new ItemStack(ModItems.MISSING_TEXTURE_BEE_ICON)),
    ;
    //SimpleWeightedRandomList.<Integer>builder().add(1, 10).add(2, 20).build())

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
    public final SimpleWeightedRandomList<Integer> whatever;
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
            .add(METALLIC, 25)
            .add(FORMIDI_BOMB, 20)
            .add(SALSA, 20)
            .add(BASIC, 20)
            .add(ATOMIC, 15)
            .build();

    public static final SimpleWeightedRandomList<BeeType> eventJellyRNG = SimpleWeightedRandomList.<BeeType>builder()
            .add(MONSOON, 20)
            .add(MISSING_TEXTURE, 20)
            .add(CLOCKWORK, 20)
            .add(MICROWAVED, 20)
            .build();

    BeeType(String name, IntProvider collectionInterval, float tokenChance, SimpleWeightedRandomList<Integer> whatever, Supplier<ItemStack> icon) {
        this.name = name;
        this.collectionInterval = collectionInterval;
        this.tokenChance = tokenChance;
        this.whatever = whatever;
        this.icon = icon;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

}
