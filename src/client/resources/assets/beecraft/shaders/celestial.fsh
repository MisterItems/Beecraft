#version 330

//#moj_import <minecraft:dynamictransforms.glsl>
layout (std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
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

const float TEXTURE_SCALE = 0.125;

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;
uniform sampler2D Sampler2;

in vec2 texCoord0;
in vec3 objPos;
in vec3 normal;

out vec4 fragColor;

vec2 parallax(float depth) {
    vec3 N = normal;

    vec3 dp1 = dFdx(objPos);
    vec3 dp2 = dFdy(objPos);
    vec2 duv1 = dFdx(texCoord0 * TEXTURE_SCALE);
    vec2 duv2 = dFdy(texCoord0 * TEXTURE_SCALE);

    vec3 T = normalize(dp1 * duv2.y - dp2 * duv1.y);
    T = normalize(T - N * dot(N, T));
    vec3 B = normalize(cross(N, T));

    vec3 cameraPos = vec3(CameraBlockPos) + CameraOffset;
    vec3 scenePos = objPos + cameraPos;

    vec3 I = normalize(cameraPos - scenePos);

    vec3 Its = vec3(
    dot(I, T),
    dot(I, B),
    dot(I, N)
    );

    float z = max(Its.z, 0.01);

    vec2 baseUV = texCoord0 * TEXTURE_SCALE;

    vec2 offset = -(Its.xy / z) * depth;

    vec2 finalUV = baseUV + offset;

    return finalUV;
}

const int LAYER_COUNT = 8;
const float LAYER_DEPTH_STEP = 0.1;

vec3 p3(float p) {
    vec3 p3 = fract(vec3(p) * vec3(0.1031, 0.1030, 0.0973));
    p3 += dot(p3, p3.yzx + 33.33);
    return p3;
}

vec2 hash21(float p) {
    vec3 p3 = p3(p);
    return fract((p3.xx + p3.yz) * p3.zy);
}

vec3 hash31(float p) {
    vec3 p3 = p3(p);
    return fract((p3.xxy + p3.yzz) * p3.zyx);
}

void main() {
    vec4 color = texture(Sampler2, texCoord0);
    if (color.r >= 1.0 && color.g >= 1.0 && color.b <= 0.0 && color.a >= 1.0) {
        color = texture(Sampler0, parallax((LAYER_COUNT + 1) * LAYER_DEPTH_STEP)) * 0.0625;
        for (int i = 1; i <= LAYER_COUNT; i++) {
            float layerIndex = float(i);
            vec2 randomOffset = (hash21(layerIndex) - 0.5) * 2.0;
            vec2 uv = parallax(layerIndex * LAYER_DEPTH_STEP) + randomOffset;
            color += texture(Sampler1, uv) * vec4(0.25, 0.25, 0.25, 1.0);
        }
    }
    if (color.a < 0.1) {
        discard;
    }
    fragColor = color * ColorModulator;
}