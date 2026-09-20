package net.beecraft.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.beecraft.client.renderer.fog.*;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
    @WrapOperation(method = "<clinit>", at = @At(value = "INVOKE:FIRST", target = "Lcom/google/common/collect/Lists;newArrayList([Ljava/lang/Object;)Ljava/util/ArrayList;"))
    private static ArrayList<FogEnvironment> addForEnvironments(Object[] elements, Operation<ArrayList<FogEnvironment>> original) {
        ArrayList<FogEnvironment> list = original.call(new Object[]{elements});
        list.addFirst(new BlossomingFogEnvironment());
        list.addFirst(new PollenCloudFogEnvironment());
        list.addFirst(new SlimeSmogFogEnvironment());
        list.addFirst(new TornadoTwisterFogEnvironment());
        list.addFirst(new MonsoonFogEnvironment());
        list.addFirst(new HeatwaveFogEnvironment());
        list.addFirst(new ChargedCurrentsFogEnvironment());
        list.addFirst(new BreezeFogEnvironment());
        return list;
    }
}
