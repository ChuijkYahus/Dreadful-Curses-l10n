#version 150

uniform sampler2D DiffuseSampler;
uniform float Progress;

in vec2 texCoord;
out vec4 fragColor;

void main() {
	vec4 original = texture(DiffuseSampler, texCoord);
	vec3 gray = vec3((original.r + original.g + original.b) / 3.0);
	fragColor = vec4(mix(original.rgb, gray, Progress), 1.0);
}