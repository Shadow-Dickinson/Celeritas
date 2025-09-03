package org.embeddedt.embeddium.impl.gui.options;

import org.embeddedt.embeddium.impl.gui.frame.BasicFrame;
import org.embeddedt.embeddium.impl.gui.layout.SingleAxisLayoutManager;
import org.embeddedt.embeddium.impl.gui.react.FunctionalComponent;
import org.embeddedt.embeddium.impl.gui.react.Reconcilable;
import org.embeddedt.embeddium.impl.gui.react.RenderContext;
import org.embeddedt.embeddium.impl.util.Axis2D;
import org.taumc.celeritas.api.options.structure.OptionGroup;

public record OptionGroupComponent(OptionGroup group) implements FunctionalComponent {
    @Override
    public Reconcilable render(RenderContext ctx) {
        var groupFrame = new BasicFrame(false);
        groupFrame.setLayout(SingleAxisLayoutManager::new, l -> {
            l.setAxis(Axis2D.Y);
            l.setSpacing(0);
        });
        for (var option : group.getOptions()) {
            groupFrame.children().add(option.getControl().createElement());
        }
        return groupFrame;
    }
}
