package org.embeddedt.embeddium.impl;

import com.mitchej123.glsm.MinecraftVersionShimService;
import net.minecraft.client.Minecraft;
import org.embeddedt.embeddium.impl.loader.common.EarlyLoaderServices;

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
    public long getCurrentTick() {
        if (Minecraft.getInstance().level == null) {
            return 0L;
        } else {
            return Minecraft.getInstance().level.getGameTime();
        }
    }

    @Override
    public int getMipmapLevels() {
        return Minecraft.getInstance().options.mipmapLevels().get();
    }

    @Override
    public boolean isModLoaded(String modId) {
        return EarlyLoaderServices.INSTANCE.isModLoaded(modId);
    }
}
