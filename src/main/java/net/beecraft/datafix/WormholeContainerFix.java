package net.beecraft.datafix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.SharedConstants;
import net.minecraft.util.datafix.DataFixers;
import net.minecraft.util.datafix.fixes.References;

import java.util.List;
import java.util.stream.IntStream;

public class WormholeContainerFix extends DataFix {
    private final int dataVersion;

    public WormholeContainerFix(Schema outputSchema, int dataVersion) {
        super(outputSchema, true);
        this.dataVersion = dataVersion;
    }

    @Override
    protected TypeRewriteRule makeRule() {
        Type<?> type = getInputSchema().getType(References.DATA_COMPONENTS);
        Type<?> type2 = getOutputSchema().getType(References.DATA_COMPONENTS);
        return fixTypeEverywhereTyped("BeecraftContainerFix", type, type2, typed -> typed.update(
                DSL.remainderFinder(),
                this::fixComponents
        ));
    }

    private <T> Dynamic<T> fixComponents(Dynamic<T> components) {
        return components.get("beecraft:container").result()
                .map(containerData -> {
                    List<Dynamic<T>> oldItems = containerData.asStream().toList();
                    List<Dynamic<T>> newItems = IntStream.range(0, oldItems.size())
                            .filter(slot -> oldItems.get(slot).get("id").asString().result().isPresent())
                            .mapToObj(slot -> {
                                Dynamic<T> fixedItem = DataFixers.getDataFixer().update(
                                        References.ITEM_STACK,
                                        oldItems.get(slot),
                                        dataVersion - 1,
                                        DataFixUtils.makeKey(SharedConstants.getCurrentVersion().dataVersion().version())
                                );
                                return fixedItem.emptyMap()
                                        .set("item", fixedItem)
                                        .set("slot", fixedItem.createInt(slot));
                            })
                            .toList();
                    return components
                            .remove("beecraft:container")
                            .set("minecraft:container", containerData.createList(newItems.stream()));
                })
                .orElse(components);
    }
}
