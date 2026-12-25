package com.marvvinekk.hammers.area;

import net.minecraftforge.fml.common.versioning.ComparableVersion;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.state.IBlockState;

import java.util.Set;

import com.google.common.collect.ImmutableSet;

public final class Family {
	private static final String[] ORDER = { "hammers", "double_axes", "spades", "spaxers" };
	private static final String[] TOOLS = { "_hammer", "_double_axe", "_spade", "_spaxer" };
	private static final ComparableVersion FIRST = new ComparableVersion("2.3");
	private static final Set<String> POWERS = ImmutableSet.of("thunderstrike", "whirlwind", "quake");

	private Family() {
	}

	public static boolean isFamily(String namespace) {
		return index(namespace) >= 0;
	}

	public static boolean isLight(IBlockState state) {
		ResourceLocation id = state.getBlock().getRegistryName();
		return id != null && isFamily(id.getResourceDomain()) && id.getResourcePath().endsWith("_light");
	}

	public static boolean active(String modid) {
		ModContainer mod = Loader.instance().getIndexedModList().get(modid);
		return mod != null && new ComparableVersion(mod.getVersion()).compareTo(FIRST) >= 0;
	}

	public static boolean together() {
		for (String mod : ORDER)
			if (!"hammers".equals(mod) && active(mod))
				return true;
		return false;
	}

	public static boolean isTool(ItemStack stack, String mod) {
		if (stack == null || stack.isEmpty() || stack.getItem().getRegistryName() == null)
			return false;
		ResourceLocation id = stack.getItem().getRegistryName();
		int i = index(id.getResourceDomain());
		return i >= 0 && id.getResourceDomain().equals(mod) && id.getResourcePath().endsWith(TOOLS[i]);
	}

	public static boolean isAreaTool(ItemStack stack) {
		for (String mod : ORDER)
			if (isTool(stack, mod))
				return true;
		return false;
	}

	public static boolean supports(String enchantment, ItemStack stack) {
		if ("vein_crusher".equals(enchantment) || "thunderstrike".equals(enchantment))
			return isTool(stack, "hammers") || isTool(stack, "spaxers");
		return isAreaTool(stack);
	}

	public static boolean compatible(String name, Enchantment other) {
		ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey(other);
		if (id == null || !isFamily(id.getResourceDomain()) || "hammers".equals(id.getResourceDomain()))
			return true;
		return !id.getResourcePath().equals(name) && !(POWERS.contains(name) && POWERS.contains(id.getResourcePath()));
	}

	private static int index(String namespace) {
		for (int i = 0; i < ORDER.length; i++)
			if (ORDER[i].equals(namespace))
				return i;
		return -1;
	}
}
