package net.beecraft.item.custom;

import java.util.List;

public class RuneItem extends DescriptionItem {
    public final String type;
    public final int tier;

    public RuneItem(Properties properties, List<String> description, String type, int tier) {
        super(properties, description);
        this.type = type;
        this.tier = tier;
    }
}
