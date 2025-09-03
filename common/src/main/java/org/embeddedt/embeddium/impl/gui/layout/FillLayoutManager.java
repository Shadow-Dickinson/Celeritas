package org.embeddedt.embeddium.impl.gui.layout;

import org.embeddedt.embeddium.impl.gui.frame.AbstractFrame;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

public enum FillLayoutManager implements LayoutManager {
    INSTANCE;

    @Override
    public Size2i measure(AbstractFrame frame, DrawContext drawContext, Size2i availableSize) {
        if (frame.children().isEmpty()) {
            return Size2i.ZERO;
        } else {
            return frame.children().get(0).measure(drawContext, availableSize);
        }
    }

    @Override
    public void arrange(AbstractFrame frame, DrawContext drawContext, Dim2i dimensions) {
        for (var child : frame.children()) {
            child.setDimensions(drawContext, dimensions);
        }
    }
}
