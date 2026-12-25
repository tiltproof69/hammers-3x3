package com.marvvinekk.hammers.area;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.fabricmc.loader.api.VersionParsingException;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.FabricLoader;

public final class Family {
	private static final String[] ORDER = { "hammers", "double_axes", "spades", "spaxers" };
	private static final Version FIRST = parse("2.3");

	private Family() {
	}

	public static boolean isFamily(String namespace) {
		for (String mod : ORDER)
			if (mod.equals(namespace))
				return true;
		return false;
	}

	public static boolean isLight(BlockState state) {
		ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
		return isFamily(id.getNamespace()) && id.getPath().endsWith("_light");
	}

	public static boolean active(String modid) {
		return FabricLoader.getInstance().getModContainer(modid).map(c -> c.getMetadata().getVersion().compareTo(FIRST) >= 0).orElse(false);
	}

	public static boolean together() {
		for (String mod : ORDER)
			if (!"hammers".equals(mod) && active(mod))
				return true;
		return false;
	}

	private static Version parse(String version) {
		try {
			return Version.parse(version);
		} catch (VersionParsingException e) {
			throw new IllegalStateException(e);
		}
	}
}
