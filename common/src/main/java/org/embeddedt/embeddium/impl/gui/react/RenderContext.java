package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.Objects;

public class RenderContext {
    private ComponentInstance currentComponent;
    private Reconciler reconciler;

    public RenderContext(Reconciler reconciler) {
        this.reconciler = reconciler;
    }

    ComponentInstance setCurrentComponent(ComponentInstance instance) {
        var old = currentComponent;
        currentComponent = instance;
        if (currentComponent != null) {
            currentComponent.resetHooks();
        }
        return old;
    }

    public <T> State<T> useState(java.util.function.Supplier<T> initializer) {
        if (initializer == null) {
            initializer = () -> null;
        }
        return currentComponent.useState(this, initializer);
    }

    public <T> State<T> useState(T initialValue) {
        return useState(() -> initialValue);
    }

    public static class State<T> {
        private final ComponentInstance owner;
        private final int index;

        public State(ComponentInstance owner, int index) {
            this.owner = owner;
            this.index = index;
        }

        @SuppressWarnings("unchecked")
        public T get() { return (T) owner.getHookValue(index); }

        public void set(T value) { owner.setHookValue(index, value); }

        @Override
        public String toString() {
            return Objects.toString(get());
        }
    }

    public AbstractWidget render(FunctionalComponent childComponent) {
        return render(childComponent, childComponent.toString());
    }

    public AbstractWidget render(FunctionalComponent childComponent, String key) {
        reconciler.pushKey(key);
        try {
            return reconciler.renderComponent(childComponent);
        } finally {
            reconciler.popKey();
        }
    }
}

