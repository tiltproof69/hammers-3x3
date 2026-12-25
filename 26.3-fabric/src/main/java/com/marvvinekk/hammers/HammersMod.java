package com.marvvinekk.hammers;

import net.fabricmc.api.ModInitializer;

import com.marvvinekk.hammers.init.HammersTabs;
import com.marvvinekk.hammers.init.HammersItems;
import com.marvvinekk.hammers.area.HammerConfig;
import com.marvvinekk.hammers.area.HammerEvents;

public class HammersMod implements ModInitializer {
	public static final String MODID = "hammers";

	@Override
	public void onInitialize() {
		HammerConfig.load();
		HammersTabs.load();
		HammersItems.load();
		HammerEvents.init();
	}
}
