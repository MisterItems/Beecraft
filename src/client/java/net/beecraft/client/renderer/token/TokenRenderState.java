package net.beecraft.client.renderer.token;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class TokenRenderState extends BlockEntityRenderState {
    @Nullable
    public Component ownerDisplayName = null;
    @Nullable
    public UUID ownerUUID = null;
}
