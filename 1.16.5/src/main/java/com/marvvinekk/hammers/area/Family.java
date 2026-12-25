package com.marvvinekk.hammers.area;

import net.minecraftforge.common.ForgeTagHandler;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;
import org.apache.maven.artifact.versioning.ArtifactVersion;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.common.Tags;

import net.minecraft.block.BlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.enchantment.Enchantment;

import java.util.Set;

import com.google.common.collect.ImmutableSet;

public final class Family {
	private static final String[] ORDER = { "hammers", "double_axes", "spades", "spaxers" };
	private static final ArtifactVersion FIRST = new DefaultArtifactVersion("2.3");
	private static final Set<String> POWERS = ImmutableSet.of("thunderstrike", "whirlwind", "quake");
	public static final Tags.IOptionalNamedTag<Item> AREA_TOOLS = ForgeTagHandler.createOptionalTag(ForgeRegistries.ITEMS, new ResourceLocation("marvvinekk", "area_tools"));
	private static final Tags.IOptionalNamedTag<Item> THUNDERSTRIKE = ForgeTagHandler.createOptionalTag(ForgeRegistries.ITEMS, new ResourceLocation("marvvinekk", "enchantable/thunderstrike"));
	private static final Tags.IOptionalNamedTag<Item> VEIN_CRUSHER = ForgeTagHandler.createOptionalTag(ForgeRegistries.ITEMS, new ResourceLocation("marvvinekk", "enchantable/vein_crusher"));

	private Family() {
	}

	public static void init() {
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

	public static Tags.IOptionalNamedTag<Item> enchantable(String name) {
		return "thunderstrike".equals(name) ? THUNDERSTRIKE : VEIN_CRUSHER;
	}

	public static boolean compatible(String name, Enchantment other) {
		ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey(other);
		if (id == null || !isFamily(id.getNamespace()) || "hammers".equals(id.getNamespace()))
			return true;
		return !id.getPath().equals(name) && !(POWERS.contains(name) && POWERS.contains(id.getPath()));
	}
}
