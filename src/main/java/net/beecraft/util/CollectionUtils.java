package net.beecraft.util;

import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;

import java.util.stream.Collector;

public class CollectionUtils {
    public static <T extends WeightHolder> Collector<T, WeightedList.Builder<T>, WeightedList<T>> toWeightedList() {
        return Collector.of(
                WeightedList::builder,
                (builder, element) -> builder.add(element, element.weight()),
                (b1, b2) -> {
                    for (Weighted<T> w : b2.build().unwrap()) b1.add(w.value(), w.weight());
                    return b1;
                },
                WeightedList.Builder::build
        );
    }
}
