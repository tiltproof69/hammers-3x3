package com.marvvinekk.hammers.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

import com.marvvinekk.hammers.enchantment.SeismicShiftEnchantment;
import com.marvvinekk.hammers.enchantment.RadianceEnchantment;
import com.marvvinekk.hammers.enchantment.ThunderstrikeEnchantment;
import com.marvvinekk.hammers.enchantment.VeinCrusherEnchantment;
import com.marvvinekk.hammers.enchantment.MoltenCoreEnchantment;
import com.marvvinekk.hammers.enchantment.MagnetismEnchantment;
import com.marvvinekk.hammers.enchantment.TunnelerEnchantment;
import com.marvvinekk.hammers.HammersMod;

public class HammersEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, HammersMod.MODID);
	public static final RegistryObject<Enchantment> SEISMIC_SHIFT = REGISTRY.register("seismic_shift", () -> new SeismicShiftEnchantment());
	public static final RegistryObject<Enchantment> TUNNELER = REGISTRY.register("tunneler", () -> new TunnelerEnchantment());
	public static final RegistryObject<Enchantment> MAGNETISM = REGISTRY.register("magnetism", () -> new MagnetismEnchantment());
	public static final RegistryObject<Enchantment> MOLTEN_CORE = REGISTRY.register("molten_core", () -> new MoltenCoreEnchantment());
	public static final RegistryObject<Enchantment> VEIN_CRUSHER = REGISTRY.register("vein_crusher", () -> new VeinCrusherEnchantment());
	public static final RegistryObject<Enchantment> THUNDERSTRIKE = REGISTRY.register("thunderstrike", () -> new ThunderstrikeEnchantment());
	public static final RegistryObject<Enchantment> RADIANCE = REGISTRY.register("radiance", () -> new RadianceEnchantment());
}
