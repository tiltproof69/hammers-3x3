package com.marvvinekk.hammers;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import com.marvvinekk.hammers.area.HammerClientSetup;

@Environment(EnvType.CLIENT)
public class HammersClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HammerClientSetup.init();
	}
}
