package com.marvvinekk.hammers.area;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(modid = "hammers", value = Dist.CLIENT)
public final class HammerClientSetup {
	private HammerClientSetup() {
	}

	@SubscribeEvent
	public static void onRegister(RegisterEvent event) {
		event.register(ClientRegistries.ENTITY_RENDERER, HammerEntities.BOLT.getId(), () -> (EntityRendererProvider<HammerBoltEntity>) HammerBoltRenderer::new);
	}
}
