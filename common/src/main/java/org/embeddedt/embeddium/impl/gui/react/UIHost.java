package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.gui.framework.Interactable;
import org.embeddedt.embeddium.impl.gui.framework.InteractionContext;
import org.embeddedt.embeddium.impl.gui.framework.Renderable;
import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

public class UIHost implements Renderable, Interactable {
    private final Reconciler reconciler;
    private final FunctionalComponent rootComponent;
    private AbstractWidget rootWidget;
    private Size2i windowSize = Size2i.ZERO;

    public UIHost(FunctionalComponent rootComponent) {
        this.rootComponent = rootComponent;
        this.reconciler = new Reconciler();
    }

    public void setWindowSize(Size2i windowSize) {
        this.windowSize = windowSize;
    }

    @Override
    public void render(DrawContext drawContext, int mouseX, int mouseY, float partialTicks) {
        rootWidget = reconciler.render(rootComponent);

        Size2i measuredSize = rootWidget.measure(drawContext, windowSize);
        //Dim2i rootDimensions = new Dim2i(0, 0, measuredSize.width(), measuredSize.height());
        rootWidget.setDimensions(drawContext, windowSize.toDim(0, 0));

        rootWidget.render(drawContext, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean mouseClicked(InteractionContext context, double mouseX, double mouseY, int button) {
        if (rootWidget == null) {
            return false;
        }
        return rootWidget.mouseClicked(context, mouseX, mouseY, button);
    }

    @Override
    public boolean isMouseOver(double x, double y) {
        if (rootWidget == null) {
            return false;
        }
        return rootWidget.isMouseOver(x, y);
    }

    @Override
    public boolean mouseDragged(InteractionContext context, double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (rootWidget == null) {
            return false;
        }
        return rootWidget.mouseDragged(context, mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(InteractionContext context, double mouseX, double mouseY, int button) {
        if (rootWidget == null) {
            return false;
        }
        return rootWidget.mouseReleased(context, mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(InteractionContext context, double mouseX, double mouseY, double deltaX, double deltaY) {
        if (rootWidget == null) {
            return false;
        }
        return rootWidget.mouseScrolled(context, mouseX, mouseY, deltaX, deltaY);
    }
}
