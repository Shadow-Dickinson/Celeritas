package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.*;

public class Reconciler {
    private final Map<List<String>, ComponentInstance> componentInstances = new HashMap<>();
    private final RenderContext context;
    private final Deque<String> keyStack = new ArrayDeque<>();

    public Reconciler() {
        context = new RenderContext(this);
    }

    public AbstractWidget render(FunctionalComponent rootComponent) {
        return renderComponent(rootComponent);
    }

    void pushKey(String key) {
        keyStack.push(key);
    }

    void popKey() {
        keyStack.pop();
    }

    AbstractWidget renderComponent(FunctionalComponent component) {
        ComponentInstance instance = componentInstances.compute(List.copyOf(keyStack), (k, i) -> {
            if (i == null || i.component.getClass() != component.getClass()) {
                // Replace holder entirely so that hook values are not preserved
                return new ComponentInstance(component);
            }
            if (!i.component.equals(component)) {
                // Update props by changing FunctionalComponent instance but preserve hook values
                i.component = component;
                i.dirty = true;
            }
            return i;
        });

        if (!instance.dirty && instance.cachedWidget != null) {
            return instance.cachedWidget; // unchanged
        }

        var old = context.setCurrentComponent(instance);
        AbstractWidget widgetTree;
        try {
            Reconcilable rendered = component.render(context);
            widgetTree = resolveRenderable(rendered);
        } finally {
            context.setCurrentComponent(old);
        }

        instance.cachedWidget = widgetTree;
        instance.dirty = false;

        return widgetTree;
    }

    private AbstractWidget resolveRenderable(Reconcilable r) {
        if (r instanceof AbstractWidget w) {
            return w;
        } else if (r instanceof FunctionalComponent c) {
            keyStack.push(c.toString());
            try {
                return renderComponent(c);
            } finally {
                keyStack.pop();
            }
        } else {
            throw new IllegalArgumentException("Unknown renderable type: " + r);
        }
    }
}