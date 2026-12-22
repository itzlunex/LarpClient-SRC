// Wet Ground and Snow Ground for Sodium 0.8 chunk terrain. SodiumTerrain resolves its lunex
// imports, inserts this ahead of Sodium's own fragment main(), renamed lunex_sodium_main(), and
// routes Sodium's unfogged color through lunex_terrain(). It is never compiled on its own.
layout(std140) uniform LunexMaterial {
    vec4 WindTime;
    vec4 Water;
    vec4 WaterFlags;
    vec4 Wet;
    vec4 Modes;
    vec4 Sun;
    vec4 Sky;
    vec4 Camera;
    vec4 Snow;
    mat4 ViewProjection;
    mat4 InverseViewProjection;
    vec4 SnowTrailInfo;
    vec4 SnowTrailBounds;
    vec4 SnowTracks[48];
    vec4 CameraWorld;
};

#moj_import <lunexsolutions:snow.glsl>
#moj_import <lunexsolutions:wet_ground.glsl>

in vec3 lunex_position;
in vec3 lunex_base;
in float lunex_sky;
in vec3 lunex_light;
in float lunex_snow_cap;
in float lunex_snow_eligible;
float lunex_mirror = 0.0;

vec4 lunex_terrain(vec4 color) {
    vec3 world = lunex_position + CameraWorld.xyz;
    // Sodium's cylindrical fog distance, rebuilt here because v_FragDistance is written only with fog.
    float cylindrical = max(length(lunex_position.xz), abs(lunex_position.y));
    lunex_mirror = wetSurface(color, lunex_position, world, lunex_sky, v_Color,
        u_FogColor.rgb, u_RenderFog, cylindrical);
    // Snow covers the wet mirror mask, as in the vanilla terrain material.
    vec3 face = normalize(cross(dFdx(lunex_position), dFdy(lunex_position)));
    if (dot(face, lunex_position) > 0.0) face = -face;
    float footprint = max(length(dFdx(lunex_position.xz)), length(dFdy(lunex_position.xz)));
    lunex_mirror *= 1.0 - snowSurface(color, lunex_position, lunex_base, world, lunex_sky,
        lunex_snow_cap, lunex_snow_eligible, lunex_light, face, footprint);
    return color;
}

void lunex_sodium_main();

void main() {
    lunex_sodium_main();
    if (Modes.y > .5 && lunex_mirror > .02) fragColor.a = .25 + .2 * (1.0 - clamp(lunex_mirror, 0.0, 1.0));
}
