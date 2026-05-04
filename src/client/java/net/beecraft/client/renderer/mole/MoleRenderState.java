package net.beecraft.client.renderer.mole;

import net.beecraft.util.MoleType;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class MoleRenderState extends LivingEntityRenderState {
    @Nullable
    public MoleType moleType;

    public float temperature;
    public float digTime;
}
