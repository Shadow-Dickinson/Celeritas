package org.embeddedt.embeddium.impl;

import com.mitchej123.glsm.MinecraftVersionShimService;
import net.minecraft.client.Minecraft;

public class MinecraftModernVersionShim implements MinecraftVersionShimService {
    @Override
    public boolean getSmartCull() {
        return Minecraft.getInstance().smartCull;
    }

    @Override
    public void setSmartCull(boolean smartCull) {
        Minecraft.getInstance().smartCull = smartCull;
    }

    @Override
    public long getCurrentTiick() {
        if (Minecraft.getInstance().level == null) {
            return 0L;
        } else {
            return Minecraft.getInstance().level.getGameTime();
        }
    }
}
