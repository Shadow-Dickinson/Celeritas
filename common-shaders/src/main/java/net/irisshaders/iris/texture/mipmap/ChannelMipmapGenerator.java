package net.irisshaders.iris.texture.mipmap;

import static org.embeddedt.embeddium.compat.mc.ABGR32Service.ABGR32;

public class ChannelMipmapGenerator extends AbstractMipmapGenerator {
	protected final BlendFunction redFunc;
	protected final BlendFunction greenFunc;
	protected final BlendFunction blueFunc;
	protected final BlendFunction alphaFunc;

	public ChannelMipmapGenerator(BlendFunction redFunc, BlendFunction greenFunc, BlendFunction blueFunc, BlendFunction alphaFunc) {
		this.redFunc = redFunc;
		this.greenFunc = greenFunc;
		this.blueFunc = blueFunc;
		this.alphaFunc = alphaFunc;
	}

	@Override
	public int blend(int c0, int c1, int c2, int c3) {
		return ABGR32.color(
			alphaFunc.blend(
				ABGR32.alpha(c0),
				ABGR32.alpha(c1),
				ABGR32.alpha(c2),
				ABGR32.alpha(c3)
			),
			blueFunc.blend(
				ABGR32.blue(c0),
				ABGR32.blue(c1),
				ABGR32.blue(c2),
				ABGR32.blue(c3)
			),
			greenFunc.blend(
				ABGR32.green(c0),
				ABGR32.green(c1),
				ABGR32.green(c2),
				ABGR32.green(c3)
			),
			redFunc.blend(
				ABGR32.red(c0),
				ABGR32.red(c1),
				ABGR32.red(c2),
				ABGR32.red(c3)
			)
		);
	}

	public interface BlendFunction {
		int blend(int v0, int v1, int v2, int v3);
	}
}
