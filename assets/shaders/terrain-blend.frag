#version 450

in vec4 color;
in vec2 uv;

uniform sampler2D u_texture;
uniform bool u_invert;

layout (location = 0) out vec4 out_color;

void main() {
    vec4 texColor = texture(u_texture, uv);

    if (u_invert) {
        texColor.rgb = 1.0 - texColor.rgb;
    }

    out_color = color * texColor;
}