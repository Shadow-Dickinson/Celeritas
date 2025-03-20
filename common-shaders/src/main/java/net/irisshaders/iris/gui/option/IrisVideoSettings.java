package net.irisshaders.iris.gui.option;

import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.pathways.colorspace.ColorSpace;


public class IrisVideoSettings {
	public static int shadowDistance = 32;
	public static ColorSpace colorSpace = ColorSpace.SRGB;

	public static int getOverriddenShadowDistance(int base) {
		return IrisApi.getInstance().getOverriddenShadowDistance(base);
	}

	public static boolean isShadowDistanceSliderEnabled() {
		return IrisApi.getInstance().isShadowDistanceSliderEnabled();
	}
}
