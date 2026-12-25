package com.marvvinekk.hammers.area;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Registry;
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
		Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath("hammers", "hammer_bolt"), (EntityRendererProvider<HammerBoltEntity>) HammerBoltRenderer::new);
		AreaPreview.init();
	}
}
