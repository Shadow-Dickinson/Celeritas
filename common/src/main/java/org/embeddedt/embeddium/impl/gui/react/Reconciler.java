package org.embeddedt.embeddium.impl.gui.react;

import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;

import java.util.*;
import java.util.function.Supplier;

public class Reconciler {
    private final Map<List<String>, ComponentInstance> componentInstances = new HashMap<>();
    private final RenderContext context;
    private final Deque<String> keyStack = new ArrayDeque<>();

    private record ContextEntry<T>(Context<T> key, T value) { }

    // Context stack - each level contains the context values available at that nesting level
    private final Deque<ContextEntry<?>> contextStack = new ArrayDeque<>();

    // Track which components depend on which contexts for efficient re-rendering
    private final Map<Context<?>, Set<ComponentInstance>> contextDependents = new HashMap<>();

    public Reconciler() {
        context = new RenderContext(this);
    }

    @SuppressWarnings("unchecked")
    public <T> T getContextValue(Context<T> context) {
        // Walk up the context stack to find the most recent provider
        for (var entry : contextStack) {
            if (entry.key().equals(context)) {
                return ((ContextEntry<T>)entry).value();
            }
        }
        // No provider found, return default value
        return context.defaultValue;
    }

    public <T> Reconcilable withContextValue(Context<T> context, T value, Supplier<Reconcilable> renderChild) {
        // Check if the context value has actually changed
        T currentValue = getContextValue(context);
        boolean valueChanged = !Objects.equals(currentValue, value);

        if (valueChanged) {
            // Mark all components that depend on this context as dirty
            invalidateContextDependents(context);
        }

        // Push new context level
        contextStack.push(new ContextEntry<>(context, value));

        try {
            return renderChild.get();
        } finally {
            contextStack.pop();
        }
    }

    void markComponentDirty(ComponentInstance i) {
        i.dirty = true;
        var parentKey = new ArrayList<>();
        while (parentKey.size() < (i.key.size()-1)) {
            parentKey.add(i.key.get(parentKey.size()));
            var parent = componentInstances.get(parentKey);
            if (parent != null) {
                parent.dirty = true;
            }
        }
    }

    private void invalidateContextDependents(Context<?> context) {
        var dependents = contextDependents.get(context);
        if (dependents != null) {
            dependents.forEach(this::markComponentDirty);
        }
    }

    private void registerContextDependencies(ComponentInstance instance) {
        for (Context<?> context : instance.contextDependencies) {
            contextDependents.computeIfAbsent(context, k -> new HashSet<>()).add(instance);
        }
    }

    private void removeContextDependencies(ComponentInstance instance) {
        for (Context<?> context : instance.contextDependencies) {
            Set<ComponentInstance> dependents = contextDependents.get(context);
            if (dependents != null) {
                dependents.remove(instance);
                if (dependents.isEmpty()) {
                    contextDependents.remove(context);
                }
            }
        }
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
                if (i != null) {
                    removeContextDependencies(i);
                }
                return new ComponentInstance(this, k, component);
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

        // Clear context dependencies before re-rendering
        removeContextDependencies(instance);
        instance.clearContextDependencies();

        var old = context.setCurrentComponent(instance);
        AbstractWidget widgetTree;
        try {
            Reconcilable rendered = component.render(context);
            widgetTree = resolveRenderable(rendered);
        } finally {
            context.setCurrentComponent(old);
        }

        registerContextDependencies(instance);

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