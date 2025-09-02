package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.HashMap;
import java.util.Map;

public class Reconciler {
    private final Map<String, ComponentInstance> componentInstances = new HashMap<>();
    private final RenderContext context;

    public Reconciler() {
        context = new RenderContext(this);
    }

    public AbstractWidget render(FunctionalComponent rootComponent) {
        return renderComponent(rootComponent, "root");
    }

    AbstractWidget renderComponent(FunctionalComponent component, String key) {
        ComponentInstance instance = componentInstances.computeIfAbsent(key, k -> new ComponentInstance(component));

        if (!instance.dirty && instance.cachedWidget != null) {
            return instance.cachedWidget; // unchanged
        }

        context.setCurrentComponent(instance);
        Reconcilable rendered = component.render(context, key);
        AbstractWidget widgetTree = resolveRenderable(rendered, key);
        instance.cachedWidget = widgetTree;
        instance.dirty = false;

        return widgetTree;
    }

    private AbstractWidget resolveRenderable(Reconcilable r, String key) {
        if (r instanceof AbstractWidget w) {
            return w;
        } else if (r instanceof FunctionalComponent c) {
            return renderComponent(c, key);
        } else {
            throw new IllegalArgumentException("Unknown renderable type: " + r);
        }
    }
}