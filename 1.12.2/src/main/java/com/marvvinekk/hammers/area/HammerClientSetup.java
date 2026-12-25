package com.marvvinekk.hammers.area;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.client.event.ModelRegistryEvent;

@Mod.EventBusSubscriber(modid = "hammers", value = Side.CLIENT)
public final class HammerClientSetup {
	private HammerClientSetup() {
	}

	@SubscribeEvent
	public static void onModelRegistry(ModelRegistryEvent event) {
		RenderingRegistry.registerEntityRenderingHandler(HammerBoltEntity.class, HammerBoltRenderer::new);
	}
}
