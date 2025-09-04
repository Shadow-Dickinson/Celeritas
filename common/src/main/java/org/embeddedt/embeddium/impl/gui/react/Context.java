package org.embeddedt.embeddium.impl.gui.react;

public final class Context<T> {
    public final T defaultValue;

    public Context(T defaultValue) {
        this.defaultValue = defaultValue;
    }

    public FunctionalComponent createProvider(T value, FunctionalComponent inner) {
        return new Provider<>(this, value, inner);
    }

    private record Provider<T>(Context<T> key, T value, FunctionalComponent inner) implements FunctionalComponent {
        @Override
        public Reconcilable render(RenderContext ctx) {
            // Get the reconciler to manage context stack
            return ctx.withContextValue(key, value, () -> inner.render(ctx));
        }
    }
}
