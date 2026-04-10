#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <minecraft:dynamictransforms.glsl>
#moj_import <minecraft:globals.glsl>

in float sphericalVertexDistance;
in float cylindricalVertexDistance;

in vec4 vertexPerFaceColorBack;
in vec4 vertexPerFaceColorFront;

in vec4 lightMapColor;
in vec4 overlayColor;

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

in vec2 texCoord0;
in vec3 objPos;
in vec3 normal;

out vec4 fragColor;

const float TEXTURE_SCALE = 0.25;

const int LAYER_COUNT = 8;
const float LAYER_DEPTH_STEP = 0.1;

const vec3[] COLORS = vec3[](
vec3(0.895, 0.543, 0.920),
vec3(0.543, 0.782, 0.920),
vec3(0.819, 0.543, 0.920),
vec3(0.543, 0.574, 0.920),
vec3(0.920, 0.543, 0.769),
vec3(0.599, 0.543, 0.920),
vec3(0.543, 0.920, 0.876),
vec3(0.725, 0.543, 0.920),
vec3(0.562, 0.543, 0.920)
);

vec2 parallax(float depth) {
    vec3 N = normalize(normal);

    vec3 dp1 = dFdx(objPos);
    vec3 dp2 = dFdy(objPos);
    vec2 duv1 = dFdx(texCoord0);
    vec2 duv2 = dFdy(texCoord0);

    float det = duv1.x * duv2.y - duv1.y * duv2.x;

    vec3 T = normalize((dp1 * duv2.y - dp2 * duv1.y) / det);
    vec3 B = normalize((-dp1 * duv2.x + dp2 * duv1.x) / det);

    vec3 I = normalize(-objPos);

    vec3 Its = vec3(
    dot(I, T),
    dot(I, B),
    dot(I, N)
    );

    float z = max(Its.z, 0.01);

    vec2 offset = -(Its.xy / z) * depth;

    return texCoord0 + offset;
}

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
    vec4 color = texture(Sampler1, texCoord0);
    if (color.a < 0.1) discard;
    if (color.r >= 1.0 && color.g >= 1.0 && color.b <= 0.0 && color.a >= 1.0) {
        color = texture(Sampler0, parallax((LAYER_COUNT + 1) * LAYER_DEPTH_STEP) * TEXTURE_SCALE) * 0.0625;
        for (int i = 1; i <= LAYER_COUNT; i++) {
            float layerIndex = float(i);
            vec2 randomOffset = (hash21(layerIndex) - 0.5) * 2.0;
            vec2 uv = parallax(layerIndex * layerIndex * LAYER_DEPTH_STEP) * TEXTURE_SCALE + randomOffset;
            uv += normalize(randomOffset) * (GameTime * 0.5 / (layerIndex * LAYER_DEPTH_STEP));
            color += texture(Sampler0, uv) * vec4(COLORS[i] / (layerIndex * 0.5 + 1), 1.0);
        }
    } else {
        color *= (gl_FrontFacing ? vertexPerFaceColorFront : vertexPerFaceColorBack) * ColorModulator;
    }
    fragColor = apply_fog(color, sphericalVertexDistance, cylindricalVertexDistance, FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}