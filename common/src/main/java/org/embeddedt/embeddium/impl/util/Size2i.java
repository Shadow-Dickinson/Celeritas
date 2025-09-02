package org.embeddedt.embeddium.impl.util;

import java.util.Map;

public record Size2i(int width, int height) {
    public static final Size2i ZERO = new Size2i(0, 0);

    public int getSize(Axis2D side) {
        return side == Axis2D.X ? width : height;
    }

    public Size2i(Map<Axis2D, Integer> sizes) {
        this(sizes.get(Axis2D.X), sizes.get(Axis2D.Y));
    }

    public Dim2i toDim(int x, int y) {
        return new Dim2i(x, y, width, height);
    }
}
