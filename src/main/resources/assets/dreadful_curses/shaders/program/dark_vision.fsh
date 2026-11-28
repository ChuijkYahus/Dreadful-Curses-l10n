#version 150

uniform sampler2D DiffuseSampler;
uniform float Progress;

in vec2 texCoord;
out vec4 fragColor;

vec3 grayscale(vec3 color)
{
    float gray = 0.2126 * color.r + 0.7152 * color.g + 0.0722 * color.b;
    return vec3(gray);
}

void main()
{
	vec4 original = texture(DiffuseSampler, texCoord);
	vec3 gray = grayscale(original.rgb);
	fragColor = vec4(mix(original.rgb, gray, Progress), 1.0);
}