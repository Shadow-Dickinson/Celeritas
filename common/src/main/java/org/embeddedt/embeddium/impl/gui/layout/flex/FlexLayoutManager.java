package org.embeddedt.embeddium.impl.gui.layout.flex;

import lombok.Setter;
import org.embeddedt.embeddium.impl.gui.frame.AbstractFrame;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.gui.layout.LayoutManager;
import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;
import org.embeddedt.embeddium.impl.util.Axis2D;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.util.Size2i;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FlexLayoutManager implements LayoutManager {
    @Setter
    private int spacing = 0;

    @Setter
    private Axis2D axis = Axis2D.X; // main axis

    public FlexLayoutManager() { }

    @Override
    public Size2i measure(AbstractFrame container, DrawContext drawContext, Size2i availableSize) {
        int mainAxisPreferred = 0;
        int crossAxisPreferred = 0;

        Axis2D crossAxis = axis.getPerpendicularAxis();

        for (AbstractWidget child : container.children()) {
            Size2i childSize = child.measure(drawContext, availableSize);
            crossAxisPreferred = Math.max(crossAxisPreferred, childSize.getSize(crossAxis));
            mainAxisPreferred += childSize.getSize(axis) + spacing;
        }

        if (!container.children().isEmpty()) {
            mainAxisPreferred -= spacing; // remove last spacing
        }

        return new Size2i(Map.of(axis, mainAxisPreferred, crossAxis, crossAxisPreferred));
    }

    @Override
    public void arrange(AbstractFrame container, DrawContext drawContext, Dim2i dimensions) {
        Axis2D mainAxis = axis;
        Axis2D crossAxis = axis.getPerpendicularAxis();

        int mainAxisPos = dimensions.getPosition(mainAxis);
        int crossAxisPos = dimensions.getPosition(crossAxis);

        int mainAxisAvailable = dimensions.getSize().getSize(mainAxis);
        int crossAxisAvailable = dimensions.getSize().getSize(crossAxis);

        List<? extends AbstractWidget> children = container.children();
        int childCount = children.size();

        // Step 1: Measure all children once
        List<Size2i> prefSizes = new ArrayList<>(childCount);
        float totalFlexGrow = 0f;
        float totalFlexShrink = 0f;
        int totalFixed = 0;

        for (AbstractWidget child : children) {
            Size2i pref = child.measure(drawContext, dimensions.getSize());
            prefSizes.add(pref);

            FlexConstraints flex = child.getFlex();
            if (flex != null) {
                if (flex.getFlexGrow() > 0f) totalFlexGrow += flex.getFlexGrow();
                if (flex.getFlexShrink() > 0f) totalFlexShrink += flex.getFlexShrink();
            }

            if (flex == null || flex.getFlexGrow() <= 0f) {
                totalFixed += pref.getSize(mainAxis);
            }
        }

        // Step 2: Compute space
        int totalSpacing = spacing * Math.max(0, childCount - 1);
        int totalPrefSize = totalFixed;
        for (int i = 0; i < childCount; i++) {
            AbstractWidget child = children.get(i);
            FlexConstraints flex = child.getFlex();
            if (flex != null && flex.getFlexGrow() > 0f) {
                totalPrefSize += prefSizes.get(i).getSize(mainAxis);
            }
        }

        int overflow = totalPrefSize + totalSpacing - mainAxisAvailable;

        // Step 3: Compute child sizes with grow/shrink
        List<Integer> childMainSizes = new ArrayList<>(childCount);
        for (int i = 0; i < childCount; i++) {
            AbstractWidget child = children.get(i);
            Size2i pref = prefSizes.get(i);
            int size = pref.getSize(mainAxis);

            FlexConstraints flex = child.getFlex();
            if (overflow > 0 && flex != null && flex.getFlexShrink() > 0f && totalFlexShrink > 0f) {
                // shrink proportional
                size -= Math.round((flex.getFlexShrink() / totalFlexShrink) * overflow);
                size = Math.max(0, size); // clamp
            } else if (overflow < 0 && flex != null && flex.getFlexGrow() > 0f && totalFlexGrow > 0f) {
                // grow proportional
                size += Math.round((flex.getFlexGrow() / totalFlexGrow) * (-overflow));
            }

            childMainSizes.add(size);
        }

        // Step 4: Arrange children
        for (int i = 0; i < childCount; i++) {
            AbstractWidget child = children.get(i);
            int childMainSize = childMainSizes.get(i);

            Size2i childSize = new Size2i(Map.of(
                    mainAxis, childMainSize,
                    crossAxis, crossAxisAvailable
            ));

            Dim2i childDim = dimensions
                    .withPosition(mainAxis, mainAxisPos)
                    .withPosition(crossAxis, crossAxisPos)
                    .withSize(childSize);

            child.setDimensions(drawContext, childDim);

            // advance position, spacing only between children
            if (i < childCount - 1) {
                mainAxisPos += childMainSize + spacing;
            } else {
                mainAxisPos += childMainSize;
            }
        }
    }
}
