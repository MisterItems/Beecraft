#version 330

//#moj_import <minecraft:dynamictransforms.glsl>
layout (std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

//#moj_import <minecraft:projection.glsl>
layout (std140) uniform Projection {
    mat4 ProjMat;
};

//#moj_import <minecraft:globals.glsl>
layout (std140) uniform Globals {
    ivec3 CameraBlockPos;
    vec3 CameraOffset;
    vec2 ScreenSize;
    float GlintAlpha;
    float GameTime;
    int MenuBlurRadius;
    int UseRgss;
};

in vec3 Position;
in vec2 UV0;
in vec3 Normal;

out vec2 texCoord0;
out vec3 objPos;
out vec3 normal;

const float TEXTURE_SCALE = 0.125;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    texCoord0 = UV0 * TEXTURE_SCALE;
    objPos = Position;
    normal = Normal;
}