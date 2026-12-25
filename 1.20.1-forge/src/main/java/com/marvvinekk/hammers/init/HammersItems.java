package com.marvvinekk.hammers.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import com.marvvinekk.hammers.item.*;
import com.marvvinekk.hammers.HammersMod;

public class HammersItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, HammersMod.MODID);
	public static final RegistryObject<Item> WOODEN_HAMMER;
	public static final RegistryObject<Item> STONE_HAMMER;
	public static final RegistryObject<Item> COPPER_HAMMER;
	public static final RegistryObject<Item> IRON_HAMMER;
	public static final RegistryObject<Item> DIAMOND_HAMMER;
	public static final RegistryObject<Item> GOLDEN_HAMMER;
	public static final RegistryObject<Item> NETHERITE_HAMMER;
	public static final RegistryObject<Item> ENHANCED_WOODEN_HAMMER;
	public static final RegistryObject<Item> ENHANCED_IRON_HAMMER;
	public static final RegistryObject<Item> ENHANCED_STONE_HAMMER;
	public static final RegistryObject<Item> ENHANCED_COPPER_HAMMER;
	public static final RegistryObject<Item> ENHANCED_GOLDEN_HAMMER;
	public static final RegistryObject<Item> ENHANCED_DIAMOND_HAMMER;
	public static final RegistryObject<Item> ENHANCED_NETHERITE_HAMMER;
	public static final RegistryObject<Item> ENHANCED_STICK;
	static {
		WOODEN_HAMMER = REGISTRY.register("wooden_hammer", WoodenHammerItem::new);
		STONE_HAMMER = REGISTRY.register("stone_hammer", StoneHammerItem::new);
		COPPER_HAMMER = REGISTRY.register("copper_hammer", CopperHammerItem::new);
		IRON_HAMMER = REGISTRY.register("iron_hammer", IronHammerItem::new);
		DIAMOND_HAMMER = REGISTRY.register("diamond_hammer", DiamondHammerItem::new);
		GOLDEN_HAMMER = REGISTRY.register("golden_hammer", GoldenHammerItem::new);
		NETHERITE_HAMMER = REGISTRY.register("netherite_hammer", NetheriteHammerItem::new);
		ENHANCED_WOODEN_HAMMER = REGISTRY.register("enhanced_wooden_hammer", EnhancedWoodenHammerItem::new);
		ENHANCED_IRON_HAMMER = REGISTRY.register("enhanced_iron_hammer", EnhancedIronHammerItem::new);
		ENHANCED_STONE_HAMMER = REGISTRY.register("enhanced_stone_hammer", EnhancedStoneHammerItem::new);
		ENHANCED_COPPER_HAMMER = REGISTRY.register("enhanced_copper_hammer", EnhancedCopperHammerItem::new);
		ENHANCED_GOLDEN_HAMMER = REGISTRY.register("enhanced_golden_hammer", EnhancedGoldenHammerItem::new);
		ENHANCED_DIAMOND_HAMMER = REGISTRY.register("enhanced_diamond_hammer", EnhancedDiamondHammerItem::new);
		ENHANCED_NETHERITE_HAMMER = REGISTRY.register("enhanced_netherite_hammer", EnhancedNetheriteHammerItem::new);
		ENHANCED_STICK = REGISTRY.register("enhanced_stick", EnhancedStickItem::new);
	}
}
