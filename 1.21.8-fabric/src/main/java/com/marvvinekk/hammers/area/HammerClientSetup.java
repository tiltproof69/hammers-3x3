package com.marvvinekk.hammers.area;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

@Environment(EnvType.CLIENT)
public final class HammerClientSetup {
	private static boolean initialised;

	private HammerClientSetup() {
	}

	public static synchronized void init() {
		if (initialised)
			return;
		initialised = true;
		EntityRendererRegistry.register(HammerEntities.BOLT.get(), HammerBoltRenderer::new);
		AreaPreviewClient.init();
	}
}
