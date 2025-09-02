package org.taumc.celeritas.api.options.control;

import org.taumc.celeritas.api.options.structure.Option;
import org.embeddedt.embeddium.impl.gui.framework.DrawContext;
import org.embeddedt.embeddium.impl.gui.framework.InteractionContext;
import org.embeddedt.embeddium.impl.util.Dim2i;
import org.embeddedt.embeddium.impl.gui.theme.DefaultColors;

public class TickBoxControl implements Control<Boolean> {
    private final Option<Boolean> option;

    public TickBoxControl(Option<Boolean> option) {
        this.option = option;
    }

    @Override
    public ControlElement<Boolean> createElement() {
        return new TickBoxControlElement(this.option);
    }

    @Override
    public int getMaxWidth() {
        return 30;
    }

    @Override
    public Option<Boolean> getOption() {
        return this.option;
    }

    private static class TickBoxControlElement extends ControlElement<Boolean> {
        public TickBoxControlElement(Option<Boolean> option) {
            super(option);
        }

        private Dim2i getTickboxBounds() {
            var dim = this.getDimensions();
            return new Dim2i(dim.getLimitX() - 16, dim.getCenterY() - 5, 10, 10);
        }

        @Override
        public void render(DrawContext drawContext, int mouseX, int mouseY, float delta) {
            super.render(drawContext, mouseX, mouseY, delta);

            var button = this.getTickboxBounds();
            final int x = button.x();
            final int y = button.y();
            final int w = x + button.width();
            final int h = y + button.height();

            final boolean enabled = this.option.isAvailable();
            final boolean ticked = this.option.getValue();

            final int color;

            if (enabled) {
                color = ticked ? DefaultColors.ELEMENT_ACTIVATED : 0xFFFFFFFF;
            } else {
                color = 0xFFAAAAAA;
            }

            if (ticked) {
                drawContext.fill(x + 2, y + 2, w - 2, h - 2, color);
            }

            drawContext.drawBorder(x, y, w, h, color);
        }

        @Override
        public boolean mouseClicked(InteractionContext context, double mouseX, double mouseY, int button) {
            if (this.option.isAvailable() && button == 0 && this.getTickboxBounds().containsCursor(mouseX, mouseY)) {
                toggleControl();
                context.playClickSound();

                return true;
            }

            return false;
        }

        public void toggleControl() {
            this.option.setValue(!this.option.getValue());
        }
    }
}
