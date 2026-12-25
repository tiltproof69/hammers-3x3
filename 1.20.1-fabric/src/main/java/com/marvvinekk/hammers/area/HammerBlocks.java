package com.marvvinekk.hammers.area;

import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.function.Supplier;

public final class HammerBlocks {
	private static Block hammerLight;
	public static final Supplier<Block> HAMMER_LIGHT = () -> hammerLight;

	private HammerBlocks() {
	}

	static void register() {
		hammerLight = Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation("hammers", "hammer_light"), new HammerLightBlock());
	}
}
