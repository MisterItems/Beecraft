package net.misteritems.beecraft.client.mixin;

import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
//    @WrapOperation(method = "createNormalMenuOptions", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/TitleScreen;addRenderableWidget(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;", ordinal = 0))
//    private GuiEventListener boing(TitleScreen instance, GuiEventListener guiEventListener, Operation<GuiEventListener> original) {
//        //if (FabricLoader.getInstance().isDevelopmentEnvironment())
//        //return original.call(instance, guiEventListener);
//        return guiEventListener;
//    }
}