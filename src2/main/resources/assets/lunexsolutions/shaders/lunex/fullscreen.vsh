#version 330
in vec3 Position;
out vec3 skyDirection;
layout(std140) uniform SkyPalette {
    vec4 LunexTimeResolution;
    vec4 LunexColorAlpha;
    vec4 LunexMotion;
    vec4 LunexCamera;
    vec4 LunexUnused0; vec4 LunexUnused1; vec4 LunexUnused2;
    vec4 LunexUnused3; vec4 LunexUnused4; vec4 LunexUnused5;
};
mat3 lunexRotateX(float angle) {
    float c = cos(angle), s = sin(angle);
    return mat3(1.0, 0.0, 0.0, 0.0, c, s, 0.0, -s, c);
}
mat3 lunexRotateY(float angle) {
    float c = cos(angle), s = sin(angle);
    return mat3(c, 0.0, s, 0.0, 1.0, 0.0, -s, 0.0, c);
}
void main() {
    // A single oversized triangle covers every pixel once. Native world projection cannot clip it.
    gl_Position = vec4(Position.xy, 0.0, 1.0);
    float tanV = tan(radians(LunexCamera.z) * 0.5);
    float aspect = LunexTimeResolution.y / max(1.0, LunexTimeResolution.z);
    vec3 ray = vec3(-Position.x * tanV * aspect, Position.y * tanV, 1.0);
    // Native camera screen-right points toward -X at yaw zero, while forward points toward +Z.
    // Core and post effects use the same unnormalized world ray; fragment stages normalize it.
    skyDirection = lunexRotateY(LunexCamera.x) * lunexRotateX(LunexCamera.y) * ray;
}
