package org.embeddedt.embeddium.impl.gui.widgets;

import lombok.Getter;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.gui.framework.Interactable;
import org.embeddedt.embeddium.impl.gui.framework.Layoutable;
import org.embeddedt.embeddium.impl.gui.framework.Renderable;
import org.embeddedt.embeddium.impl.gui.layout.flex.FlexConstraints;
import org.embeddedt.embeddium.impl.gui.react.Reconcilable;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.jetbrains.annotations.MustBeInvokedByOverriders;

public abstract class AbstractWidget implements Renderable, Layoutable, Interactable, Reconcilable {
    private Dim2i dim;
    @Getter
    private final FlexConstraints flex = new FlexConstraints();

    protected AbstractWidget() {

    }

    @Override
    public final Dim2i getDimensions() {
        return this.dim;
    }

    @Override
    @MustBeInvokedByOverriders
    public void setDimensions(DrawContext drawContext, Dim2i dim) {
        this.dim = dim;
    }

    @Override
    public boolean isMouseOver(double x, double y) {
        return this.dim.containsCursor(x, y);
    }
}
