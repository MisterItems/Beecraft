package net.beecraft.client.renderer.honeyconverter;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public class TokenRenderState extends BlockEntityRenderState {
    @Nullable
    public Component ownerDisplayName = null;
}
