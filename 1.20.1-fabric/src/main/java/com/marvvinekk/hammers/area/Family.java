package com.marvvinekk.hammers.area;

import net.fabricmc.loader.api.VersionParsingException;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.Set;

public final class Family {
	private static final String[] ORDER = { "hammers", "double_axes", "spades", "spaxers" };
	private static final Version FIRST = parse("2.3");
	private static final Set<String> POWERS = Set.of("thunderstrike", "whirlwind", "quake");
	public static final TagKey<Item> AREA_TOOLS = TagKey.create(Registries.ITEM, new ResourceLocation("marvvinekk", "area_tools"));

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

	public static TagKey<Item> enchantable(String name) {
		return TagKey.create(Registries.ITEM, new ResourceLocation("marvvinekk", "enchantable/" + name));
	}

	public static boolean compatible(String name, Enchantment other) {
		ResourceLocation id = BuiltInRegistries.ENCHANTMENT.getKey(other);
		if (id == null || !isFamily(id.getNamespace()) || "hammers".equals(id.getNamespace()))
			return true;
		return !id.getPath().equals(name) && !(POWERS.contains(name) && POWERS.contains(id.getPath()));
	}

	private static Version parse(String version) {
		try {
			return Version.parse(version);
		} catch (VersionParsingException e) {
			throw new IllegalStateException(e);
		}
	}
}
