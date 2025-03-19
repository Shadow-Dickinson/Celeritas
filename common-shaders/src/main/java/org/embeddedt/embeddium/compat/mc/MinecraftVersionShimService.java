package org.embeddedt.embeddium.compat.mc;

import java.util.ServiceLoader;

/**
 * Service for providing version-specific Minecraft functionality.
 */
public interface MinecraftVersionShimService {
    MinecraftVersionShimService MINECRAFT_SHIM = ServiceLoader.load(MinecraftVersionShimService.class).findFirst().orElseThrow();

    default boolean getSmartCull() {
        return false;
    }

    default void setSmartCull(boolean smartCull) {
        // Do nothing
    }

    default long getCurrentTick() {
        return 0L;
    }

    int getMipmapLevels();

    boolean isModLoaded(String modId);
}
