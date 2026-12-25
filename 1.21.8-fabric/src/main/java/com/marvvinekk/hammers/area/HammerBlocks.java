package com.marvvinekk.hammers.area;

import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.function.Supplier;

public final class HammerBlocks {
	public static final ResourceKey<Block> HAMMER_LIGHT_KEY = ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("hammers", "hammer_light"));
	private static Block hammerLight;
	public static final Supplier<Block> HAMMER_LIGHT = () -> hammerLight;

	private HammerBlocks() {
	}

	static void register() {
		hammerLight = Registry.register(BuiltInRegistries.BLOCK, HAMMER_LIGHT_KEY, new HammerLightBlock());
	}
}
