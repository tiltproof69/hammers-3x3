package com.marvvinekk.hammers;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fluids.FluidRegistry;

import net.minecraft.item.ItemStack;

import com.marvvinekk.hammers.init.HammersItems;

@Mod(modid = HammersMod.MODID, version = HammersMod.VERSION)
public class HammersMod {
	public static final String MODID = "hammers";
	public static final String VERSION = "2.3";

	static {
		FluidRegistry.enableUniversalBucket();
	}

	@Mod.EventHandler
	public void init(FMLInitializationEvent event) {
		OreDictionary.registerOre("es", new ItemStack(HammersItems.ENHANCED_STICK, 1, OreDictionary.WILDCARD_VALUE));
	}
}
