package org.embeddedt.embeddium.impl.gui.frame;

import lombok.Setter;
import org.embeddedt.embeddium.impl.gui.framework.*;
import org.embeddedt.embeddium.impl.gui.layout.LayoutManager;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;
import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

public abstract class AbstractFrame extends AbstractWidget implements Layoutable, InteractableContainer {
    protected boolean renderOutline;
    @Setter
    protected LayoutManager layout;

    private boolean needLayoutUpdate = true;

    public AbstractFrame(boolean renderOutline) {
        this.renderOutline = renderOutline;
    }

    public <T extends LayoutManager> void setLayout(Supplier<T> layoutSupplier, Consumer<T> config) {
        var instance = layoutSupplier.get();
        config.accept(instance);
        this.setLayout(instance);
    }

    @Override
    public Size2i measure(DrawContext drawContext, Size2i available) {
        if (layout != null) {
            return layout.measure(this, drawContext, available);
        } else {
            return Size2i.ZERO;
        }
    }

    @Override
    public void setDimensions(DrawContext drawContext, Dim2i dim) {
        super.setDimensions(drawContext, dim);
        if (layout != null) {
            layout.arrange(this, drawContext, dim);
        }
    }

    public void markLayoutDirty() {
        this.needLayoutUpdate = true;
    }

    public void runLayout(DrawContext drawContext, Dim2i rootDimensions) {
        if (!needLayoutUpdate) {
            return;
        }

        measure(drawContext, rootDimensions.getSize());
        setDimensions(drawContext, rootDimensions);

        needLayoutUpdate = false;
    }

    @Override
    public void render(DrawContext drawContext, int mouseX, int mouseY, float delta) {
        if (this.renderOutline) {
            var dim = this.getDimensions();
            drawContext.drawBorder(dim.x(), dim.y(), dim.getLimitX(), dim.getLimitY(), 0xFFAAAAAA);
        }
        for (Renderable drawable : this.children()) {
            drawable.render(drawContext, mouseX, mouseY, delta);
        }
    }

    public abstract List<? extends AbstractWidget> children();

    @Override
    public Stream<? extends Interactable> interactableChildren() {
        return this.children().stream();
    }
}
