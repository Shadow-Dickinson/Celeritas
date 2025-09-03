package org.embeddedt.embeddium.impl.gui.options;

import org.embeddedt.embeddium.impl.gui.frame.BasicFrame;
import org.embeddedt.embeddium.impl.gui.layout.SingleAxisLayoutManager;
import org.embeddedt.embeddium.impl.gui.react.FunctionalComponent;
import org.embeddedt.embeddium.impl.gui.react.Reconcilable;
import org.embeddedt.embeddium.impl.gui.react.RenderContext;
import org.embeddedt.embeddium.impl.util.Axis2D;
import org.taumc.celeritas.api.options.structure.OptionPage;

public record OptionPageComponent(OptionPage page) implements FunctionalComponent {
    @Override
    public Reconcilable render(RenderContext ctx) {
        var container = new BasicFrame(false);
        container.setLayout(SingleAxisLayoutManager::new, l -> {
            l.setAxis(Axis2D.Y);
            l.setSpacing(4);
        });
        for (var group : page.getGroups()) {
            container.children().add(ctx.render(new OptionGroupComponent(group), group.getId().toString()));
        }
        return container;
    }
}
