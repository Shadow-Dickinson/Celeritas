package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.*;
import java.util.function.Supplier;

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

    public Runnable useTriggerRender() {
        var instance = currentComponent;
        return () -> reconciler.markComponentDirty(instance);
    }

    private static class MemoizedValue<R> {
        private R currentValue;
        private final Object[] deps;

        public MemoizedValue(R value, Object[] deps) {
            this.currentValue = value;
            this.deps = deps.clone();
        }
    }

    public <T> T useMemo(Supplier<T> value, Object... deps) {
        var memoizedState = useState(() -> new MemoizedValue<>(value.get(), deps));
        var curFn = memoizedState.get();
        if (curFn.deps.length != deps.length) {
            throw new IllegalArgumentException("Length of dependency array has changed (was %s, is now %s)".formatted(curFn.deps.length, deps.length));
        }
        boolean needCompute = false;
        for (int i = 0; i < deps.length; i++) {
            if (!Objects.equals(deps[i], curFn.deps[i])) {
                needCompute = true;
                curFn.deps[i] = deps[i];
            }
        }
        if (needCompute) {
            curFn.currentValue = value.get();
        }
        return curFn.currentValue;
    }

    public <T> T useContext(Context<T> context) {
        if (currentComponent == null) {
            throw new IllegalStateException("useContext can only be called during component rendering");
        }

        // Register this component as dependent on this context
        currentComponent.addContextDependency(context);

        // Get the current value from the reconciler's context stack
        return reconciler.getContextValue(context);
    }

    // Internal method called by Context.Provider
    <T> Reconcilable withContextValue(Context<T> context, T value, Supplier<Reconcilable> renderChild) {
        return reconciler.withContextValue(context, value, renderChild);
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

