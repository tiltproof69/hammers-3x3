package com.marvvinekk.hammers.area;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(modid = "hammers", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class HammerClientSetup {
	private HammerClientSetup() {
	}

	@SubscribeEvent
	public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(HammerEntities.BOLT.get(), HammerBoltRenderer::new);
	}
}
