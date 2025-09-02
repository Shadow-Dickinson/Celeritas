package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

public class RenderContext {
    private ComponentInstance currentComponent;
    private Reconciler reconciler;

    public RenderContext(Reconciler reconciler) {
        this.reconciler = reconciler;
    }

    void setCurrentComponent(ComponentInstance instance) {
        currentComponent = instance;
        currentComponent.resetHooks();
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
    }

    public AbstractWidget render(FunctionalComponent childComponent, String key) {
        return reconciler.renderComponent(childComponent, key);
    }
}

