package net.irisshaders.iris;

import java.nio.file.Path;

import static org.embeddedt.embeddium.compat.mc.PlatformUtilService.PLATFORM_UTIL;

public class IrisCommon {
    private static Path shaderpacksDirectory;

    public static Path getShaderpacksDirectory() {
        if (shaderpacksDirectory == null) {
            shaderpacksDirectory = PLATFORM_UTIL.getGameDir().resolve("shaderpacks");
        }

        return shaderpacksDirectory;
    }
}
