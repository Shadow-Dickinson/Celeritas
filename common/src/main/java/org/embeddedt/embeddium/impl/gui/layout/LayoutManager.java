package org.embeddedt.embeddium.impl.gui.layout;

import org.embeddedt.embeddium.impl.gui.frame.AbstractFrame;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

public interface LayoutManager {
    Size2i measure(AbstractFrame frame, DrawContext drawContext, Size2i availableSize);
    void arrange(AbstractFrame frame, DrawContext drawContext, Dim2i dimensions);
}
