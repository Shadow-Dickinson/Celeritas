package org.embeddedt.embeddium.impl.gui.options;

import org.embeddedt.embeddium.impl.gui.frame.BasicFrame;
import org.embeddedt.embeddium.impl.gui.layout.SingleAxisLayoutManager;
import org.embeddedt.embeddium.impl.gui.layout.flex.FlexLayoutManager;
import org.embeddedt.embeddium.impl.gui.react.FunctionalComponent;
import org.embeddedt.embeddium.impl.gui.react.Reconcilable;
import org.embeddedt.embeddium.impl.gui.react.RenderContext;
import org.embeddedt.embeddium.impl.gui.widgets.FlatButtonWidget;
import org.embeddedt.embeddium.impl.util.Axis2D;
import org.taumc.celeritas.api.options.structure.OptionPage;

import java.util.List;

public record OptionsScreenComponent(List<OptionPage> optionPages) implements FunctionalComponent {
    @Override
    public Reconcilable render(RenderContext ctx, String key) {
        var currentlySelectedPage = ctx.<OptionPage>useState(null);

        var root = new BasicFrame(false);
        var rootLayout = new FlexLayoutManager();
        rootLayout.setAxis(Axis2D.X);
        rootLayout.setSpacing(10);
        root.setLayout(rootLayout);
        var sidebar = new BasicFrame(false);
        var sidebarLayout = new SingleAxisLayoutManager();
        sidebarLayout.setAxis(Axis2D.Y);
        sidebarLayout.setSpacing(0);
        sidebar.setLayout(sidebarLayout);
        var optionPageContainer = new BasicFrame(false);
        optionPageContainer.setLayout(SingleAxisLayoutManager::new, l -> {
            l.setAxis(Axis2D.Y);
            l.setSpacing(4);
        });
        for (var page : optionPages) {
            sidebar.children().add(new FlatButtonWidget(page.getName(), () -> currentlySelectedPage.set(page)));
        }
        if (currentlySelectedPage.get() != null) {
            var page = currentlySelectedPage.get();
            for (var group : page.getGroups()) {
                var groupFrame = new BasicFrame(false);
                groupFrame.setLayout(SingleAxisLayoutManager::new, l -> {
                    l.setAxis(Axis2D.Y);
                    l.setSpacing(0);
                });
                for (var option : group.getOptions()) {
                    groupFrame.children().add(option.getControl().createElement());
                }
                optionPageContainer.children().add(groupFrame);
            }
        }
        sidebar.getFlex().setFlexGrow(1);
        optionPageContainer.getFlex().setFlexGrow(6);
        root.children().add(sidebar);
        root.children().add(optionPageContainer);
        return root;
    }
}
