package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.ArrayList;
import java.util.List;

public class ComponentInstance {
    final FunctionalComponent component;
    final List<Object> hookValues = new ArrayList<>();
    int hookIndex = 0;
    boolean dirty = true;
    AbstractWidget cachedWidget = null;

    public ComponentInstance(FunctionalComponent component) {
        this.component = component;
    }

    public void resetHooks() {
        hookIndex = 0;
    }

    public <T> RenderContext.State<T> useState(RenderContext ctx, java.util.function.Supplier<T> initializer) {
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
        dirty = true;
    }
}
