package net.beecraft.client.mixin;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.beecraft.client.particle.type.ModParticleRenderTypes;
import net.beecraft.client.particle.type.group.*;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @WrapOperation(method = "<clinit>", at = @At(value = "INVOKE:FIRST", target = "Ljava/util/List;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;"))
    private static <E> List<ParticleRenderType> addGroupsToRenderOrder(E e1, E e2, E e3, Operation<List<ParticleRenderType>> original) {
        List<ParticleRenderType> list = original.call(e1, e2, e3);
        return ImmutableList.<ParticleRenderType>builder().addAll(list)
                .add(ModParticleRenderTypes.QUASAR)
                .add(ModParticleRenderTypes.REPEATER)
                .add(ModParticleRenderTypes.BOOM)
                .add(ModParticleRenderTypes.RING)
                .add(ModParticleRenderTypes.PISTON)
                .add(ModParticleRenderTypes.SLIME_SUCK)
                .build();
    }

    @Inject(method = "createParticleGroup", at = @At("HEAD"), cancellable = true)
    private void beecraftParticleGroups(ParticleRenderType renderType, CallbackInfoReturnable<ParticleGroup<?>> cir) {
        if (renderType == ModParticleRenderTypes.QUASAR)
            cir.setReturnValue(new QuasarParticleGroup((ParticleEngine) (Object) this));
        else if (renderType == ModParticleRenderTypes.REPEATER)
            cir.setReturnValue(new RepeaterParticleGroup((ParticleEngine) (Object) this));
        else if (renderType == ModParticleRenderTypes.BOOM)
            cir.setReturnValue(new BoomParticleGroup((ParticleEngine) (Object) this));
        else if (renderType == ModParticleRenderTypes.RING)
            cir.setReturnValue(new RingParticleGroup((ParticleEngine) (Object) this));
        else if (renderType == ModParticleRenderTypes.PISTON)
            cir.setReturnValue(new PistonParticleGroup((ParticleEngine) (Object) this));
        else if (renderType == ModParticleRenderTypes.SLIME_SUCK)
            cir.setReturnValue(new SlimeSuckParticleGroup((ParticleEngine) (Object) this));
    }
}
