package com.marvvinekk.hammers.init;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;

import com.marvvinekk.hammers.item.WoodenHammerItem;
import com.marvvinekk.hammers.item.StoneHammerItem;
import com.marvvinekk.hammers.item.NetheriteHammerItem;
import com.marvvinekk.hammers.item.IronHammerItem;
import com.marvvinekk.hammers.item.EnhancedCopperHammerItem;
import com.marvvinekk.hammers.item.CopperHammerItem;
import com.marvvinekk.hammers.item.GoldenHammerItem;
import com.marvvinekk.hammers.item.EnhancedWoodenHammerItem;
import com.marvvinekk.hammers.item.EnhancedStoneHammerItem;
import com.marvvinekk.hammers.item.EnhancedStickItem;
import com.marvvinekk.hammers.item.EnhancedNetheriteHammerItem;
import com.marvvinekk.hammers.item.EnhancedIronHammerItem;
import com.marvvinekk.hammers.item.EnhancedGoldenHammerItem;
import com.marvvinekk.hammers.item.EnhancedDiamondHammerItem;
import com.marvvinekk.hammers.item.DiamondHammerItem;
import com.marvvinekk.hammers.HammersMod;

public class HammersItems {
	public static Item WOODEN_HAMMER;
	public static Item STONE_HAMMER;
	public static Item COPPER_HAMMER;
	public static Item IRON_HAMMER;
	public static Item GOLDEN_HAMMER;
	public static Item DIAMOND_HAMMER;
	public static Item NETHERITE_HAMMER;
	public static Item ENHANCED_STICK;
	public static Item ENHANCED_WOODEN_HAMMER;
	public static Item ENHANCED_STONE_HAMMER;
	public static Item ENHANCED_COPPER_HAMMER;
	public static Item ENHANCED_IRON_HAMMER;
	public static Item ENHANCED_GOLDEN_HAMMER;
	public static Item ENHANCED_DIAMOND_HAMMER;
	public static Item ENHANCED_NETHERITE_HAMMER;

	public static void load() {
		WOODEN_HAMMER = register("wooden_hammer", new WoodenHammerItem());
		STONE_HAMMER = register("stone_hammer", new StoneHammerItem());
		COPPER_HAMMER = register("copper_hammer", new CopperHammerItem());
		IRON_HAMMER = register("iron_hammer", new IronHammerItem());
		GOLDEN_HAMMER = register("golden_hammer", new GoldenHammerItem());
		DIAMOND_HAMMER = register("diamond_hammer", new DiamondHammerItem());
		NETHERITE_HAMMER = register("netherite_hammer", new NetheriteHammerItem());
		ENHANCED_STICK = register("enhanced_stick", new EnhancedStickItem());
		ENHANCED_WOODEN_HAMMER = register("enhanced_wooden_hammer", new EnhancedWoodenHammerItem());
		ENHANCED_STONE_HAMMER = register("enhanced_stone_hammer", new EnhancedStoneHammerItem());
		ENHANCED_COPPER_HAMMER = register("enhanced_copper_hammer", new EnhancedCopperHammerItem());
		ENHANCED_IRON_HAMMER = register("enhanced_iron_hammer", new EnhancedIronHammerItem());
		ENHANCED_GOLDEN_HAMMER = register("enhanced_golden_hammer", new EnhancedGoldenHammerItem());
		ENHANCED_DIAMOND_HAMMER = register("enhanced_diamond_hammer", new EnhancedDiamondHammerItem());
		ENHANCED_NETHERITE_HAMMER = register("enhanced_netherite_hammer", new EnhancedNetheriteHammerItem());
	}

	public static void clientLoad() {
	}

	private static Item register(String registryName, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(HammersMod.MODID, registryName), item);
	}

	private static void registerBlockingProperty(Item item) {
		ItemProperties.register(item, new ResourceLocation("blocking"), (ClampedItemPropertyFunction) ItemProperties.getProperty(Items.SHIELD, new ResourceLocation("blocking")));
	}
}
