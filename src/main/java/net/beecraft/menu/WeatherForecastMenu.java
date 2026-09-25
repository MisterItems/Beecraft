package net.beecraft.menu;

import net.beecraft.block.ModBlocks;
import net.beecraft.item.ModItems;
import net.beecraft.item.component.ModComponents;
import net.beecraft.mixingainsboro.ModLevelData;
import net.beecraft.weather.WeatherAttributeModifier;
import net.beecraft.weather.WeatherInstance;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.NonInteractiveResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.function.Consumer;

public class WeatherForecastMenu extends AbstractContainerMenu {
    public final Container container = new SimpleContainer(4);
    public final ContainerLevelAccess access;

    public WeatherForecastMenu(int containerId, ContainerLevelAccess access) {
        super(ModMenuType.WEATHER_FORECAST, containerId);
        this.access = access;
        for (int i = 0; i < 3; i++)
            addSlot(new NonInteractiveResultSlot(container, i, 26 + i * 54, 18));
        addSlot(new NonInteractiveResultSlot(container, 3, 80, 72));

        access.execute((level, pos) -> {
            ModLevelData modLevelData = (ModLevelData) level.getLevelData();
            WeatherInstance currentWeather = modLevelData.beecraft$currentWeather();
            Deque<WeatherInstance> nextWeathers = modLevelData.beecraft$nextWeathers();
            Iterator<WeatherInstance> iterator = nextWeathers.iterator();
            for (int i = 0; i < 3 && iterator.hasNext(); i++) {
                WeatherInstance nextWeather = iterator.next();
                container.setItem(i, fromWeather(nextWeather));
            }
            container.setItem(3, fromWeather(currentWeather));
        });
    }

    public static ItemStack fromWeather(@Nullable WeatherInstance weatherInstance) {
        ItemStack itemStack = new ItemStack(ModItems.WEATHER_INFO);
        itemStack.set(DataComponents.ITEM_NAME, weatherInstance == null ? Component.literal("No weather") : Component.translatable("beecraft.weather." + weatherInstance.weather().getSerializedName()));
        itemStack.set(ModComponents.WEATHER, weatherInstance == null ? null : weatherInstance.weather());
        if (weatherInstance != null) {
            ArrayList<Component> lore = new ArrayList<>();
            Consumer<MutableComponent> addLore = component -> {
                Style style = component.getStyle();
                lore.add(component.withStyle(style.withItalic(false)));
            };
            for (WeatherAttributeModifier entry : weatherInstance.modifiers()) {
                Holder<Attribute> attribute = entry.attribute();
                for (AttributeModifier modifier : entry.modifiers()) {
                    double d = modifier.amount();
                    double e;
                    if (modifier.operation() == AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            || modifier.operation() == AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                        e = d * 100.0;
                    else e = d;

                    if (d > 0.0) {
                        addLore.accept(
                                Component.translatable(
                                                "attribute.modifier.plus." + modifier.operation().id(),
                                                ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(e),
                                                Component.translatable(attribute.value().getDescriptionId())
                                        )
                                        .withStyle(attribute.value().getStyle(true))
                        );
                    } else if (d < 0.0) {
                        addLore.accept(
                                Component.translatable(
                                                "attribute.modifier.take." + modifier.operation().id(),
                                                ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(-e),
                                                Component.translatable(attribute.value().getDescriptionId())
                                        )
                                        .withStyle(attribute.value().getStyle(false))
                        );
                    }
                }
            }
            itemStack.set(DataComponents.LORE, new ItemLore(lore, lore));
        }
        return itemStack;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.WEATHER_FORECAST);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }
}
