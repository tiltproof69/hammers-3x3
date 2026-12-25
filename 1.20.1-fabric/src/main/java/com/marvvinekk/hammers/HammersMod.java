package com.marvvinekk.hammers;

import net.fabricmc.api.ModInitializer;

import com.marvvinekk.hammers.init.HammersTabs;
import com.marvvinekk.hammers.init.HammersItems;
import com.marvvinekk.hammers.init.HammersEnchantments;
import com.marvvinekk.hammers.area.HammerEvents;
import com.marvvinekk.hammers.area.HammerBreaking;
import com.marvvinekk.hammers.area.HammerConfig;

public class HammersMod implements ModInitializer {
	public static final String MODID = "hammers";

	@Override
	public void onInitialize() {
		HammerConfig.load();
		HammersTabs.load();
		HammersItems.load();
		HammersEnchantments.register();
		HammerEvents.init();
		HammerBreaking.init();
	}
}
