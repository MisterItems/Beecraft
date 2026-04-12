package net.beecraft.item.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class TrueMixItem extends DescriptionItem {

    public TrueMixItem(Properties properties, List<String> description) {
        super(properties, description);
    }


    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (livingEntity instanceof Player) {
            Salmon salmon = new Salmon(EntityType.SALMON, level);
            salmon.setAirSupply(12000);
            salmon.setPos(livingEntity.position());
            level.addFreshEntity(salmon);
        }
        return super.finishUsingItem(stack, level, livingEntity);
    }
}
