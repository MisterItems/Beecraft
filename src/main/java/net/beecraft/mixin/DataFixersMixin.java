package net.beecraft.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;
import net.beecraft.datafix.WormholeContainerFix;
import net.minecraft.util.datafix.DataFixers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BiFunction;

@Mixin(DataFixers.class)
public abstract class DataFixersMixin {
    @Definition(id = "addSchema", method = "Lcom/mojang/datafixers/DataFixerBuilder;addSchema(ILjava/util/function/BiFunction;)Lcom/mojang/datafixers/schemas/Schema;")
    @Expression("?.addSchema(4290, ?)")
    @WrapOperation(method = "addFixers", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    private static Schema storeSchema4290(DataFixerBuilder instance, int version, BiFunction<Integer, Schema, Schema> factory, Operation<Schema> original, @Share("schema4290") LocalRef<Schema> schemaRef) {
        Schema schema = original.call(instance, version, factory);
        schemaRef.set(schema);
        return schema;
    }

    @Inject(method = "addFixers", at = @At(value = "INVOKE:FIRST", target = "Lnet/minecraft/util/datafix/fixes/UnflattenTextComponentFix;<init>(Lcom/mojang/datafixers/schemas/Schema;)V"))
    private static void addWormholeContainerFix(DataFixerBuilder builder, CallbackInfo ci, @Share("schema4290") LocalRef<Schema> schemaRef) {
        builder.addFixer(new WormholeContainerFix(schemaRef.get(), 4290));
    }
}
