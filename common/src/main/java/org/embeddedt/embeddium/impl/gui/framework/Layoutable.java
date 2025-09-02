package org.embeddedt.embeddium.impl.gui.framework;

import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

public interface Layoutable {
    Size2i measure(DrawContext drawContext, Size2i available);
    Dim2i getDimensions();
    void setDimensions(DrawContext drawContext, Dim2i dim);
}
