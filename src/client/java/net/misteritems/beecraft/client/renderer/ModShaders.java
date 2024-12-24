package net.misteritems.beecraft.client.renderer;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.CoreShaders;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.resources.ResourceLocation;
import net.misteritems.beecraft.Beecraft;

public class ModShaders {
    public static final ShaderProgram SPROUT_BORDER = register("sprout_border", DefaultVertexFormat.POSITION_TEX);

    private static ShaderProgram register(String string, VertexFormat vertexFormat) {
        return register(string, vertexFormat, ShaderDefines.EMPTY);
    }

    private static ShaderProgram register(String string, VertexFormat vertexFormat, ShaderDefines shaderDefines) {
        ShaderProgram shaderProgram = new ShaderProgram(ResourceLocation.fromNamespaceAndPath(Beecraft.MOD_ID, "core/" + string), vertexFormat, shaderDefines);
        CoreShaders.PROGRAMS.add(shaderProgram);
        return shaderProgram;
    }

    public static void init() {
    }
}
