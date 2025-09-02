package org.embeddedt.embeddium.impl.gui.react;

@FunctionalInterface
public interface FunctionalComponent extends Reconcilable {
    Reconcilable render(RenderContext ctx, String key);
}
