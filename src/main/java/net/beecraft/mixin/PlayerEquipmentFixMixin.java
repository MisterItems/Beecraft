package net.beecraft.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.serialization.Dynamic;
import net.minecraft.util.datafix.fixes.PlayerEquipmentFix;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(PlayerEquipmentFix.class)
public abstract class PlayerEquipmentFixMixin {
    @Unique
    private static final Map<Integer, String> SLOT_TRANSLATIONS = Map.of(-96, "belt", -95, "gloves");

    @Inject(method = "method_67507", remap = false, at = @At("HEAD"))
    private static void fixParaphernalia(Dynamic<?> d, CallbackInfoReturnable<Dynamic<?>> cir, @Local(ordinal = 0, argsOnly = true) LocalRef<Dynamic<?>> dynamicRef) {
        Map<Dynamic<?>, Dynamic<?>> map = new HashMap<>();
        Dynamic<?> dynamic = dynamicRef.get();
        dynamic = dynamic.update("Inventory", dynamicx -> dynamicx.createList(dynamicx.asStream().filter(dynamic2 -> {
            int i = dynamic2.get("Slot").asInt(-1);
            String string = SLOT_TRANSLATIONS.get(i);
            if (string != null) map.put(dynamicx.createString(string), dynamic2.remove("Slot"));
            return string == null;
        })));
        dynamicRef.set(dynamic.set("paraphernalia", dynamic.createMap(map)));
    }
}
