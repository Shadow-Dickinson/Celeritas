package org.embeddedt.embeddium.compat.mc;

import java.util.ServiceLoader;

public interface ABGR32Service {
    ABGR32Service ABGR32 = ServiceLoader.load(ABGR32Service.class).findFirst().orElseThrow();

    int alpha(int packedColor);
    int red(int packedColor);
    int green(int packedColor);
    int blue(int packedColor);
    int transparent(int packedColor);
    int opaque(int packedColor);
    int color(int alpha, int red, int green, int blue);
    int color(int alpha, int packedColor);

}
