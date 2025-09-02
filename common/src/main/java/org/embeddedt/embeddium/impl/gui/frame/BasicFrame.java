package org.embeddedt.embeddium.impl.gui.frame;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.ArrayList;
import java.util.List;

public class BasicFrame extends AbstractFrame {
    private final List<AbstractWidget> children = new ArrayList<>();

    public BasicFrame(boolean renderOutline) {
        super(renderOutline);
    }

    @Override
    public List<AbstractWidget> children() {
        return children;
    }
}
