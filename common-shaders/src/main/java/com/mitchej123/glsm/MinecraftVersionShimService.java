package com.mitchej123.glsm;

import java.util.ServiceLoader;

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
