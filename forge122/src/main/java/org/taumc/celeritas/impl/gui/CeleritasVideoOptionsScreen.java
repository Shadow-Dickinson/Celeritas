package org.taumc.celeritas.impl.gui;

import net.minecraft.client.gui.GuiScreen;
import org.embeddedt.embeddium.impl.gui.options.OptionsScreenComponent;
import org.embeddedt.embeddium.impl.gui.react.UIHost;
import org.embeddedt.embeddium.impl.util.Size2i;
import org.lwjgl.input.Mouse;

import java.io.IOException;
import java.util.List;

public class CeleritasVideoOptionsScreen extends GuiScreen {
    private final GuiScreen prevScreen;
    private final UIHost controller;

    private int lastMouseX, lastMouseY;

    public CeleritasVideoOptionsScreen(GuiScreen prevScreen) {
        super();
        this.prevScreen = prevScreen;
        this.controller = new UIHost(new OptionsScreenComponent(List.of(
                SodiumGameOptionPages.general(),
                SodiumGameOptionPages.quality(),
                SodiumGameOptionPages.advanced()
        ), flags -> {

        }));
        resetDrag();
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        this.controller.mouseClicked(VintageInteractionContext.INSTANCE, mouseX, mouseY, mouseButton);
        lastMouseX = mouseX;
        lastMouseY = mouseY;
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        this.controller.mouseReleased(VintageInteractionContext.INSTANCE, mouseX, mouseY, mouseButton);
        resetDrag();
    }

    private void resetDrag() {
        lastMouseX = -1;
        lastMouseY = -1;
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);

        if (lastMouseY != -1 && lastMouseX != -1) {
            int dx = mouseX - lastMouseX;
            int dy = mouseY - lastMouseY;

            this.controller.mouseDragged(VintageInteractionContext.INSTANCE, mouseX, mouseY, clickedMouseButton, dx, dy);
        }

        lastMouseX = mouseX;
        lastMouseY = mouseY;
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int dWheel = Mouse.getEventDWheel();
        if (dWheel != 0) {
            int mouseX = Mouse.getEventX() * this.width / this.mc.displayWidth;
            int mouseY = this.height - Mouse.getEventY() * this.height / this.mc.displayHeight - 1;
            double scrollDelta = dWheel > 0 ? 1 : -1;
            this.controller.mouseScrolled(VintageInteractionContext.INSTANCE, mouseX, mouseY, 0, scrollDelta);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.controller.render(new VintageDrawContext(), mouseX, mouseY, partialTicks);
    }

    @Override
    public void initGui() {
        this.controller.setWindowSize(new Size2i(this.width, this.height));
    }
}