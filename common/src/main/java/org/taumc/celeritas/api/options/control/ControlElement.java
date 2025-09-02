package org.taumc.celeritas.api.options.control;

import org.embeddedt.embeddium.impl.util.Size2i;
import org.taumc.celeritas.api.options.structure.Option;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.gui.framework.TextComponent;
import org.embeddedt.embeddium.impl.gui.framework.TextFormattingStyle;
import org.embeddedt.embeddium.impl.gui.widgets.AbstractWidget;
import org.embeddedt.embeddium.impl.gui.widgets.FlatButtonWidget;

import org.jetbrains.annotations.NotNull;

public class ControlElement<T> extends AbstractWidget implements OptionControlElement<T> {
    protected final Option<T> option;

    private @NotNull FlatButtonWidget.Style style = FlatButtonWidget.Style.defaults();

    public ControlElement(Option<T> option) {
        this.option = option;
    }

    @Override
    public Size2i measure(DrawContext drawContext, Size2i available) {
        return new Size2i((6 * 2) + drawContext.getStringWidth(this.option.getName()), drawContext.lineHeight() + (4 * 2));
    }

    @Override
    public void render(DrawContext drawContext, int mouseX, int mouseY, float delta) {
        String name = drawContext.extractString(this.option.getName());
        TextComponent label;

        boolean hovered = this.isMouseOver(mouseX, mouseY);
        
        var dim = this.getDimensions();

        if (hovered && drawContext.getStringWidth(name) > (dim.width() - this.option.getControl().getMaxWidth())) {
            name = name.substring(0, Math.min(name.length(), 10)) + "...";
        }

        if (this.option.isAvailable()) {
            if (this.option.hasChanged()) {
                label = TextComponent.literal(name + " *").withStyle(TextFormattingStyle.ITALIC);
            } else {
                label = TextComponent.literal(name).withStyle(TextFormattingStyle.WHITE);
            }
        } else {
            label = TextComponent.literal(name).withStyle(TextFormattingStyle.GRAY, TextFormattingStyle.STRIKETHROUGH);
        }

        drawContext.fill(dim.x(), dim.y(), dim.getLimitX(), dim.getLimitY(), hovered ? style.bgHovered : style.bgDefault);
        drawContext.drawString(label, dim.x() + 6, dim.getCenterY() - 4, style.textDefault);
    }

    public Option<T> getOption() {
        return this.option;
    }
}
