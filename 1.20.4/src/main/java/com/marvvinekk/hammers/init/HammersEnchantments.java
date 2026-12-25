package com.marvvinekk.hammers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.hammers.enchantment.SeismicShiftEnchantment;
import com.marvvinekk.hammers.enchantment.RadianceEnchantment;
import com.marvvinekk.hammers.enchantment.ThunderstrikeEnchantment;
import com.marvvinekk.hammers.enchantment.VeinCrusherEnchantment;
import com.marvvinekk.hammers.enchantment.MoltenCoreEnchantment;
import com.marvvinekk.hammers.enchantment.MagnetismEnchantment;
import com.marvvinekk.hammers.enchantment.TunnelerEnchantment;
import com.marvvinekk.hammers.HammersMod;

public class HammersEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(Registries.ENCHANTMENT, HammersMod.MODID);
	public static final DeferredHolder<Enchantment, Enchantment> SEISMIC_SHIFT = REGISTRY.register("seismic_shift", () -> new SeismicShiftEnchantment());
	public static final DeferredHolder<Enchantment, Enchantment> TUNNELER = REGISTRY.register("tunneler", () -> new TunnelerEnchantment());
	public static final DeferredHolder<Enchantment, Enchantment> MAGNETISM = REGISTRY.register("magnetism", () -> new MagnetismEnchantment());
	public static final DeferredHolder<Enchantment, Enchantment> MOLTEN_CORE = REGISTRY.register("molten_core", () -> new MoltenCoreEnchantment());
	public static final DeferredHolder<Enchantment, Enchantment> VEIN_CRUSHER = REGISTRY.register("vein_crusher", () -> new VeinCrusherEnchantment());
	public static final DeferredHolder<Enchantment, Enchantment> THUNDERSTRIKE = REGISTRY.register("thunderstrike", () -> new ThunderstrikeEnchantment());
	public static final DeferredHolder<Enchantment, Enchantment> RADIANCE = REGISTRY.register("radiance", () -> new RadianceEnchantment());
}
