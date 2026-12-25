package com.marvvinekk.hammers.init;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import java.util.function.Function;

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
		WOODEN_HAMMER = register("wooden_hammer", WoodenHammerItem::new);
		STONE_HAMMER = register("stone_hammer", StoneHammerItem::new);
		COPPER_HAMMER = register("copper_hammer", CopperHammerItem::new);
		IRON_HAMMER = register("iron_hammer", IronHammerItem::new);
		GOLDEN_HAMMER = register("golden_hammer", GoldenHammerItem::new);
		DIAMOND_HAMMER = register("diamond_hammer", DiamondHammerItem::new);
		NETHERITE_HAMMER = register("netherite_hammer", NetheriteHammerItem::new);
		ENHANCED_STICK = register("enhanced_stick", EnhancedStickItem::new);
		ENHANCED_WOODEN_HAMMER = register("enhanced_wooden_hammer", EnhancedWoodenHammerItem::new);
		ENHANCED_STONE_HAMMER = register("enhanced_stone_hammer", EnhancedStoneHammerItem::new);
		ENHANCED_COPPER_HAMMER = register("enhanced_copper_hammer", EnhancedCopperHammerItem::new);
		ENHANCED_IRON_HAMMER = register("enhanced_iron_hammer", EnhancedIronHammerItem::new);
		ENHANCED_GOLDEN_HAMMER = register("enhanced_golden_hammer", EnhancedGoldenHammerItem::new);
		ENHANCED_DIAMOND_HAMMER = register("enhanced_diamond_hammer", EnhancedDiamondHammerItem::new);
		ENHANCED_NETHERITE_HAMMER = register("enhanced_netherite_hammer", EnhancedNetheriteHammerItem::new);
	}

	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(HammersMod.MODID, name)), (Function<Item.Properties, Item>) supplier);
	}
}
