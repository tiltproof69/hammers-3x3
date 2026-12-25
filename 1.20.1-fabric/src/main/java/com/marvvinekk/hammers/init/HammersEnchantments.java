package com.marvvinekk.hammers.init;

import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import com.marvvinekk.hammers.enchantment.HammerEnchantment;
import com.marvvinekk.hammers.enchantment.SeismicShiftEnchantment;

public final class HammersEnchantments {
	public static final ResourceLocation SEISMIC_SHIFT_ID = new ResourceLocation("hammers", "seismic_shift");
	public static Enchantment SEISMIC_SHIFT;
	public static Enchantment TUNNELER;
	public static Enchantment MAGNETISM;
	public static Enchantment MOLTEN_CORE;
	public static Enchantment VEIN_CRUSHER;
	public static Enchantment THUNDERSTRIKE;
	public static Enchantment RADIANCE;

	private HammersEnchantments() {
	}

	public static void register() {
		if (SEISMIC_SHIFT != null)
			return;
		SEISMIC_SHIFT = Registry.register(BuiltInRegistries.ENCHANTMENT, SEISMIC_SHIFT_ID, new SeismicShiftEnchantment());
		TUNNELER = register("tunneler", new HammerEnchantment("tunneler", Enchantment.Rarity.UNCOMMON, 2, 5));
		MAGNETISM = register("magnetism", new HammerEnchantment("magnetism", Enchantment.Rarity.UNCOMMON, 1, 5));
		MOLTEN_CORE = register("molten_core", new HammerEnchantment("molten_core", Enchantment.Rarity.RARE, 1, 15, Enchantments.SILK_TOUCH));
		VEIN_CRUSHER = register("vein_crusher", new HammerEnchantment("vein_crusher", Enchantment.Rarity.RARE, 1, 15));
		THUNDERSTRIKE = register("thunderstrike", new HammerEnchantment("thunderstrike", Enchantment.Rarity.VERY_RARE, 1, 25));
		RADIANCE = register("radiance", new HammerEnchantment("radiance", Enchantment.Rarity.UNCOMMON, 1, 5));
	}

	private static Enchantment register(String name, Enchantment enchantment) {
		return Registry.register(BuiltInRegistries.ENCHANTMENT, new ResourceLocation("hammers", name), enchantment);
	}
}
