package org.embeddedt.embeddium.impl.gui.framework;

import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

public interface Renderable {
    void render(DrawContext drawContext, int mouseX, int mouseY, float partialTicks);
}
