package com.marvvinekk.hammers.area;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(modid = "hammers", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class HammerClientSetup {
	private HammerClientSetup() {
	}

	@SubscribeEvent
	public static void onClientSetup(FMLClientSetupEvent event) {
		RenderingRegistry.registerEntityRenderingHandler(HammerEntities.BOLT.get(), HammerBoltRenderer::new);
	}
}
