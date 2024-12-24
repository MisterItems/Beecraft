#version 150

uniform sampler2D Sampler0;

uniform vec4 ColorModulator;

uniform float GameTime;

in vec2 texCoord0;

out vec4 fragColor;

float lerp(float delta, float start, float end) {
    return start + delta * (end - start);
}

void main() {
    vec4 color = texture(Sampler0, texCoord0) * ColorModulator;
    if (color.a == 0.0) discard;
    color *= vec4(1.0, 1.0, 1.0, texCoord0.y);
    fragColor = color;
}
