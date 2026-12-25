package com.marvvinekk.hammers;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fmllegacy.network.simple.SimpleChannel;
import net.minecraftforge.fmllegacy.network.NetworkRegistry;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;

import net.minecraft.resources.ResourceLocation;

import com.marvvinekk.hammers.init.HammersTabs;
import com.marvvinekk.hammers.init.HammersItems;
import com.marvvinekk.hammers.init.HammersEnchantments;
import com.marvvinekk.hammers.area.HammerArea;
import com.marvvinekk.hammers.area.HammerBlocks;
import com.marvvinekk.hammers.area.HammerConfig;
import com.marvvinekk.hammers.area.HammerEntities;

@Mod("hammers")
public class HammersMod {
	public static final String MODID = "hammers";

	public HammersMod() {
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, HammerConfig.SPEC, "hammers-common.toml");
		HammerArea.init();
		HammersTabs.load();
		IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
		HammersItems.REGISTRY.register(bus);
		HammersEnchantments.REGISTRY.register(bus);
		HammerBlocks.REGISTRY.register(bus);
		HammerEntities.REGISTRY.register(bus);
	}

	private static final String PROTOCOL_VERSION = "1";
	public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(new ResourceLocation(MODID, MODID), () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);
}
