package com.marvvinekk.hammers.area;

import net.minecraftforge.common.ForgeTagHandler;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;
import org.apache.maven.artifact.versioning.ArtifactVersion;

import net.minecraftforge.fml.ModList;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Item;
import net.minecraft.tags.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;
import java.util.Map;

public final class Family {
	private static final String[] ORDER = { "hammers", "double_axes", "spades", "spaxers" };
	private static final ArtifactVersion FIRST = new DefaultArtifactVersion("2.3");
	private static final Set<String> POWERS = Set.of("thunderstrike", "whirlwind", "quake");
	public static final Tag.Named<Item> AREA_TOOLS = ForgeTagHandler.createOptionalTag(ForgeRegistries.ITEMS, new ResourceLocation("marvvinekk", "area_tools"));
	private static final Map<String, Tag.Named<Item>> ENCHANTABLE = Map.of("vein_crusher", ForgeTagHandler.createOptionalTag(ForgeRegistries.ITEMS, new ResourceLocation("marvvinekk", "enchantable/vein_crusher")),
			"thunderstrike", ForgeTagHandler.createOptionalTag(ForgeRegistries.ITEMS, new ResourceLocation("marvvinekk", "enchantable/thunderstrike")));

	private Family() {
	}

	public static boolean isFamily(String namespace) {
		for (String mod : ORDER)
			if (mod.equals(namespace))
				return true;
		return false;
	}

	public static boolean isLight(BlockState state) {
		ResourceLocation id = ForgeRegistries.BLOCKS.getKey(state.getBlock());
		return isFamily(id.getNamespace()) && id.getPath().endsWith("_light");
	}

	public static boolean active(String modid) {
		return ModList.get().getModContainerById(modid).map(c -> c.getModInfo().getVersion().compareTo(FIRST) >= 0).orElse(false);
	}

	public static boolean together() {
		for (String mod : ORDER)
			if (!"hammers".equals(mod) && active(mod))
				return true;
		return false;
	}

	public static void init() {
	}

	public static Tag.Named<Item> enchantable(String name) {
		return ENCHANTABLE.get(name);
	}

	public static boolean compatible(String name, Enchantment other) {
		ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey(other);
		if (id == null || !isFamily(id.getNamespace()) || "hammers".equals(id.getNamespace()))
			return true;
		return !id.getPath().equals(name) && !(POWERS.contains(name) && POWERS.contains(id.getPath()));
	}
}
