package org.embeddedt.embeddium.api.options.structure;

import org.embeddedt.embeddium.api.options.OptionIdentifier;
import org.embeddedt.embeddium.impl.Celeritas;
import net.minecraft.resources.ResourceLocation;

import static org.embeddedt.embeddium.compat.mc.MinecraftVersionShimService.MINECRAFT_SHIM;

public final class StandardOptions {
    public static class Group {
        public static final ResourceLocation RENDERING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "rendering");
        public static final ResourceLocation WINDOW = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "window");
        public static final ResourceLocation INDICATORS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "indicators");
        public static final ResourceLocation GRAPHICS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "graphics");
        public static final ResourceLocation MIPMAPS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "mipmaps");
        public static final ResourceLocation DETAILS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "details");
        public static final ResourceLocation CHUNK_UPDATES = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "chunk_updates");
        public static final ResourceLocation RENDERING_CULLING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "rendering_culling");
        public static final ResourceLocation CPU_SAVING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "cpu_saving");
        public static final ResourceLocation SORTING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "sorting");
        public static final ResourceLocation LIGHTING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "lighting");
    }

    public static class Pages {
        public static final OptionIdentifier<Void> GENERAL = OptionIdentifier.create(Celeritas.MODID, "general");
        public static final OptionIdentifier<Void> QUALITY = OptionIdentifier.create(Celeritas.MODID, "quality");
        public static final OptionIdentifier<Void> PERFORMANCE = OptionIdentifier.create(Celeritas.MODID, "performance");
        public static final OptionIdentifier<Void> ADVANCED = OptionIdentifier.create(Celeritas.MODID, "advanced");
        public static final OptionIdentifier<Void> SHADERS = OptionIdentifier.create(Celeritas.MODID, "shaders");
    }

    public static class Option {
        public static final ResourceLocation RENDER_DISTANCE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "render_distance");
        public static final ResourceLocation SIMULATION_DISTANCE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "simulation_distance");
        public static final ResourceLocation BRIGHTNESS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "brightness");
        public static final ResourceLocation GUI_SCALE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "gui_scale");
        public static final ResourceLocation FULLSCREEN = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "fullscreen");
        public static final ResourceLocation FULLSCREEN_RESOLUTION = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "fullscreen_resolution");
        public static final ResourceLocation VSYNC = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "vsync");
        public static final ResourceLocation MAX_FRAMERATE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "max_frame_rate");
        public static final ResourceLocation VIEW_BOBBING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "view_bobbing");
        public static final ResourceLocation INACTIVITY_FPS_LIMIT = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "inactivity_fps_limit");
        public static final ResourceLocation ATTACK_INDICATOR = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "attack_indicator");
        public static final ResourceLocation AUTOSAVE_INDICATOR = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "autosave_indicator");
        public static final ResourceLocation GRAPHICS_MODE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "graphics_mode");
        public static final ResourceLocation CLOUDS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "clouds");
        public static final ResourceLocation WEATHER = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "weather");
        public static final ResourceLocation LEAVES = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "leaves");
        public static final ResourceLocation PARTICLES = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "particles");
        public static final ResourceLocation SMOOTH_LIGHT = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "smooth_lighting");
        public static final ResourceLocation BIOME_BLEND = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "biome_blend");
        public static final ResourceLocation ENTITY_DISTANCE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "entity_distance");
        public static final ResourceLocation ENTITY_SHADOWS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "entity_shadows");
        public static final ResourceLocation VIGNETTE = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "vignette");
        public static final ResourceLocation MIPMAP_LEVEL = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation("minecraft", "mipmap_levels");
        public static final ResourceLocation CHUNK_UPDATE_THREADS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "chunk_update_threads");
        public static final ResourceLocation DEFFER_CHUNK_UPDATES = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "defer_chunk_updates");
        public static final ResourceLocation BLOCK_FACE_CULLING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "block_face_culling");
        public static final ResourceLocation COMPACT_VERTEX_FORMAT = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "compact_vertex_format");
        public static final ResourceLocation FOG_OCCLUSION = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "fog_occlusion");
        public static final ResourceLocation ENTITY_CULLING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "entity_culling");
        public static final ResourceLocation ANIMATE_VISIBLE_TEXTURES = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "animate_only_visible_textures");
        public static final ResourceLocation NO_ERROR_CONTEXT = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "no_error_context");
        public static final ResourceLocation PERSISTENT_MAPPING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "persistent_mapping");
        public static final ResourceLocation CPU_FRAMES_AHEAD = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "cpu_render_ahead_limit");
        public static final ResourceLocation TRANSLUCENT_FACE_SORTING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "translucent_face_sorting");
        public static final ResourceLocation USE_QUAD_NORMALS_FOR_LIGHTING = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "use_quad_normals_for_lighting");
        public static final ResourceLocation RENDER_PASS_OPTIMIZATION = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "render_pass_optimization");
        public static final ResourceLocation RENDER_PASS_CONSOLIDATION = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "render_pass_consolidation");
        public static final ResourceLocation USE_FASTER_CLOUDS = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "use_faster_clouds");
        public static final ResourceLocation ASYNC_GRAPH_SEARCH = (ResourceLocation)MINECRAFT_SHIM.makeResourceLocation(Celeritas.MODID, "async_graph_search");
    }
}
