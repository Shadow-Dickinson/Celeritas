package org.embeddedt.embeddium.impl.gui.layout;

import lombok.Setter;
import org.embeddedt.embeddium.impl.gui.frame.AbstractFrame;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;
import org.embeddedt.embeddium.impl.util.Axis2D;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

import java.util.Map;

public class SingleAxisLayoutManager implements LayoutManager {
    @Setter
    private int spacing = 0;
    @Setter
    private Axis2D axis = Axis2D.X;

    public SingleAxisLayoutManager() {
    }

    @Override
    public Size2i measure(AbstractFrame container, DrawContext drawContext, Size2i availableSize) {
        if (container.children().isEmpty()) {
            return Size2i.ZERO;
        } else if (container.children().size() == 1) {
            return container.children().get(0).measure(drawContext, availableSize);
        }

        int preferredLayoutAxisSize = 0;
        int preferredSecondAxisSize = 0;

        Axis2D secondAxis = axis.getPerpendicularAxis();

        for (AbstractWidget child : container.children()) {
            Size2i childSize = child.measure(drawContext, availableSize);
            preferredSecondAxisSize = Math.max(preferredSecondAxisSize, childSize.getSize(secondAxis));
            preferredLayoutAxisSize += childSize.getSize(axis) + spacing;
        }

        if (!container.children().isEmpty()) {
            preferredLayoutAxisSize -= spacing; // remove last spacing
        }

        return new Size2i(Map.of(axis, preferredLayoutAxisSize, secondAxis, preferredSecondAxisSize));
    }

    @Override
    public void arrange(AbstractFrame container, DrawContext drawContext, Dim2i dimensions) {
        int currentLayoutAxis = dimensions.getPosition(axis);
        var size = dimensions.getSize();
        var secondAxis = axis.getPerpendicularAxis();
        var secondAxisLen = size.getSize(secondAxis);
        for (AbstractWidget child : container.children()) {
            Size2i childPref = child.measure(drawContext, size);
            int desiredLength = childPref.getSize(axis);
            child.setDimensions(drawContext, dimensions.withPosition(axis, currentLayoutAxis).withSize(axis, desiredLength).withSize(secondAxis, secondAxisLen));
            currentLayoutAxis += desiredLength + spacing;
        }
    }
}
