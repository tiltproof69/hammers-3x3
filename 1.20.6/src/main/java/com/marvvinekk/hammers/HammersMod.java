package com.marvvinekk.hammers;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;

import com.marvvinekk.hammers.init.HammersTabs;
import com.marvvinekk.hammers.init.HammersItems;
import com.marvvinekk.hammers.init.HammersEnchantments;
import com.marvvinekk.hammers.area.HammerBlocks;
import com.marvvinekk.hammers.area.HammerConfig;
import com.marvvinekk.hammers.area.HammerEntities;

@Mod("hammers")
public class HammersMod {
	public static final String MODID = "hammers";

	public HammersMod(IEventBus modEventBus, ModContainer container) {
		container.registerConfig(ModConfig.Type.COMMON, HammerConfig.SPEC, "hammers-common.toml");
		HammersItems.REGISTRY.register(modEventBus);
		HammersTabs.REGISTRY.register(modEventBus);
		HammersEnchantments.REGISTRY.register(modEventBus);
		HammerBlocks.REGISTRY.register(modEventBus);
		HammerEntities.REGISTRY.register(modEventBus);
	}
}
