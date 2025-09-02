package org.embeddedt.embeddium.impl.util;

public enum Axis2D {
    X,
    Y;

    public Axis2D getPerpendicularAxis() {
        return this == X ? Y : X;
    }
}
