package org.embeddedt.embeddium.impl;

import net.minecraft.util.FastColor;
import org.embeddedt.embeddium.compat.mc.ABGR32Service;

public class ABGR32Impl implements ABGR32Service {
    @Override
    public int alpha(int packedColor) {
        return FastColor.ABGR32.alpha(packedColor);
    }

    @Override
    public int red(int packedColor) {
        return FastColor.ABGR32.red(packedColor);
    }

    @Override
    public int green(int packedColor) {
        return FastColor.ABGR32.green(packedColor);
    }

    @Override
    public int blue(int packedColor) {
        return FastColor.ABGR32.blue(packedColor);
    }

    @Override
    public int transparent(int packedColor) {
        return FastColor.ABGR32.transparent(packedColor);
    }

    @Override
    public int opaque(int packedColor) {
        return FastColor.ABGR32.opaque(packedColor);
    }

    @Override
    public int color(int alpha, int red, int green, int blue) {
        return FastColor.ABGR32.color(alpha, red, green, blue);
    }

    @Override
    public int color(int alpha, int packedColor) {
        return FastColor.ABGR32.color(alpha, packedColor);
    }
}
