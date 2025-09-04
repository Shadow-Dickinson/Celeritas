package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ComponentInstance {
    final Reconciler reconciler;
    final List<String> key;

    FunctionalComponent component;
    final List<Object> hookValues = new ArrayList<>();
    int hookIndex = 0;
    boolean dirty = true;
    AbstractWidget cachedWidget = null;

    // Track which contexts this component depends on
    final Set<Context<?>> contextDependencies = new HashSet<>();

    public ComponentInstance(Reconciler reconciler, List<String> key, FunctionalComponent component) {
        this.reconciler = reconciler;
        this.key = key;
        this.component = component;
    }

    public void resetHooks() {
        hookIndex = 0;
    }

    public void addContextDependency(Context<?> context) {
        contextDependencies.add(context);
    }

    public void clearContextDependencies() {
        contextDependencies.clear();
    }

    public <T> RenderContext.State<T> useState(java.util.function.Supplier<T> initializer) {
        int index = hookIndex++;
        while (hookValues.size() <= index) hookValues.add(null);
        if (hookValues.get(index) == null) {
            hookValues.set(index, initializer.get());
        }
        return new RenderContext.State<>(this, index);
    }

    Object getHookValue(int index) { return hookValues.get(index); }

    void setHookValue(int index, Object value) {
        hookValues.set(index, value);
        reconciler.markComponentDirty(this);
    }
}
