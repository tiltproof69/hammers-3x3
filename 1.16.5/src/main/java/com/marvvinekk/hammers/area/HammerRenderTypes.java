package com.marvvinekk.hammers.area;

import org.lwjgl.opengl.GL11;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.RenderType;

@OnlyIn(Dist.CLIENT)
final class HammerRenderTypes extends RenderType {
	static final RenderType FILL = makeType("hammers_blueprint_fill", DefaultVertexFormats.POSITION_COLOR, GL11.GL_QUADS, 256, false, true,
			RenderType.State.getBuilder().transparency(TRANSLUCENT_TRANSPARENCY).cull(CULL_DISABLED).writeMask(COLOR_WRITE).build(false));

	private HammerRenderTypes(String name, VertexFormat format, int mode, int size, boolean crumbling, boolean sort, Runnable setup, Runnable clear) {
		super(name, format, mode, size, crumbling, sort, setup, clear);
	}
}
