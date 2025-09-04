package org.embeddedt.embeddium.impl.gui.options;

import org.embeddedt.embeddium.impl.gui.frame.BasicFrame;
import org.embeddedt.embeddium.impl.gui.framework.TextComponent;
import org.embeddedt.embeddium.impl.gui.layout.FillLayoutManager;
import org.embeddedt.embeddium.impl.gui.layout.SingleAxisLayoutManager;
import org.embeddedt.embeddium.impl.gui.layout.flex.FlexLayoutManager;
import org.embeddedt.embeddium.impl.gui.react.FunctionalComponent;
import org.embeddedt.embeddium.impl.gui.react.Reconcilable;
import org.embeddedt.embeddium.impl.gui.react.RenderContext;
import org.embeddedt.embeddium.impl.gui.widgets.FlatButtonWidget;
import org.embeddedt.embeddium.impl.util.Axis2D;
import org.taumc.celeritas.api.options.structure.Option;
import org.taumc.celeritas.api.options.structure.OptionFlag;
import org.taumc.celeritas.api.options.structure.OptionPage;
import org.taumc.celeritas.api.options.structure.OptionStorage;

import java.util.*;
import java.util.function.Consumer;

public record OptionsScreenComponent(List<OptionPage> optionPages, Consumer<Set<OptionFlag>> onOptionsChanged) implements FunctionalComponent {
    static Set<OptionFlag> applyChanges(List<Option<?>> options) {
        final HashSet<OptionStorage<?>> dirtyStorages = new HashSet<>();
        final EnumSet<OptionFlag> flags = EnumSet.noneOf(OptionFlag.class);

        options.forEach((option -> {
            if (!option.hasChanged()) {
                return;
            }

            option.applyChanges();

            flags.addAll(option.getFlags());
            dirtyStorages.add(option.getStorage());
        }));

        for (OptionStorage<?> storage : dirtyStorages) {
            storage.save(flags);
        }

        return Collections.unmodifiableSet(flags);
    }

    @Override
    public Reconcilable render(RenderContext ctx) {
        var allOptions = ctx.useMemo(() -> optionPages.stream().flatMap(o -> o.getGroups().stream())
                .flatMap(o -> o.getOptions().stream()).toList(), optionPages);
        var areChangesUnsaved = allOptions.stream().anyMatch(Option::hasChanged);
        var currentlySelectedPage = ctx.<OptionPage>useState(null);
        var renderTrigger = ctx.useTriggerRender();
        var root = new BasicFrame(false);
        root.setLayout(FlexLayoutManager::new, l -> {
            l.setAxis(Axis2D.Y);
            l.setSpacing(0);
        });
        var mainContent = new BasicFrame(false);
        mainContent.setLayout(FlexLayoutManager::new, l -> {
            l.setAxis(Axis2D.X);
            l.setSpacing(10);
        });
        var sidebar = new BasicFrame(false);
        var sidebarLayout = new SingleAxisLayoutManager();
        sidebarLayout.setAxis(Axis2D.Y);
        sidebarLayout.setSpacing(0);
        sidebar.setLayout(sidebarLayout);
        var optionPageContainer = new BasicFrame(false);
        optionPageContainer.setLayout(FillLayoutManager.INSTANCE);
        for (var page : optionPages) {
            sidebar.children().add(new FlatButtonWidget(page.getName(), () -> currentlySelectedPage.set(page)));
        }
        if (currentlySelectedPage.get() != null) {
            optionPageContainer.children().add(ctx.render(new OptionPageComponent(currentlySelectedPage.get()), "page"));
        }
        sidebar.getFlex().setFlexGrow(1);
        optionPageContainer.getFlex().setFlexGrow(6);
        mainContent.children().add(sidebar);
        mainContent.children().add(optionPageContainer);

        root.children().add(mainContent);
        var buttonBar = new BasicFrame(false);
        buttonBar.setLayout(SingleAxisLayoutManager::new, l -> {
            l.setAlignToStart(false);
            l.setAxis(Axis2D.X);
        });
        var applyButton = new FlatButtonWidget(TextComponent.translatable("sodium.options.buttons.apply"), () -> {
            var flags = applyChanges(allOptions);
            onOptionsChanged.accept(flags);
        });
        applyButton.setEnabled(areChangesUnsaved);
        var undoButton = new FlatButtonWidget(TextComponent.translatable("sodium.options.buttons.undo"), () -> {
            allOptions.forEach(Option::reset);
        });
        undoButton.setEnabled(areChangesUnsaved);
        buttonBar.children().addAll(List.of(applyButton, undoButton));
        root.children().add(buttonBar);
        return root;
    }
}
