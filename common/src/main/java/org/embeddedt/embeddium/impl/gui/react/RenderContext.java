package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.*;

public class RenderContext {
    private ComponentInstance currentComponent;
    private final Reconciler reconciler;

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
        return currentComponent.useState(initializer);
    }

    public <T> State<T> useState(T initialValue) {
        return useState(() -> initialValue);
    }

    private static class MemoizedValue<R> {
        private R currentValue;
        private final Object[] deps;

        public MemoizedValue(R value, Object[] deps) {
            this.currentValue = value;
            this.deps = deps.clone();
        }
    }

    public <T> T useMemo(T value, Object... deps) {
        var memoizedState = useState(() -> new MemoizedValue<>(value, deps));
        var curFn = memoizedState.get();
        if (curFn.deps.length != deps.length) {
            throw new IllegalArgumentException("Length of dependency array has changed (was %s, is now %s)".formatted(curFn.deps.length, deps.length));
        }
        // If the new value is the same reference, the logic below won't actually change anything and is redundant.
        if (curFn.currentValue == value) {
            return value;
        }
        for (int i = 0; i < deps.length; i++) {
            if (!Objects.equals(deps[i], curFn.deps[i])) {
                curFn.currentValue = value;
                curFn.deps[i] = deps[i];
            }
        }
        return curFn.currentValue;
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

