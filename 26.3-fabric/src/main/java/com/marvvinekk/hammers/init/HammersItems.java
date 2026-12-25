package com.marvvinekk.hammers.init;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import java.util.function.Function;

import com.marvvinekk.hammers.item.*;
import com.marvvinekk.hammers.HammersMod;

public class HammersItems {
	public static Item WOODEN_HAMMER;
	public static Item STONE_HAMMER;
	public static Item COPPER_HAMMER;
	public static Item IRON_HAMMER;
	public static Item DIAMOND_HAMMER;
	public static Item GOLDEN_HAMMER;
	public static Item NETHERITE_HAMMER;
	public static Item ENHANCED_WOODEN_HAMMER;
	public static Item ENHANCED_IRON_HAMMER;
	public static Item ENHANCED_STONE_HAMMER;
	public static Item ENHANCED_COPPER_HAMMER;
	public static Item ENHANCED_GOLDEN_HAMMER;
	public static Item ENHANCED_DIAMOND_HAMMER;
	public static Item ENHANCED_NETHERITE_HAMMER;
	public static Item ENHANCED_STICK;

	public static void load() {
		WOODEN_HAMMER = register("wooden_hammer", WoodenHammerItem::new);
		STONE_HAMMER = register("stone_hammer", StoneHammerItem::new);
		COPPER_HAMMER = register("copper_hammer", CopperHammerItem::new);
		IRON_HAMMER = register("iron_hammer", IronHammerItem::new);
		DIAMOND_HAMMER = register("diamond_hammer", DiamondHammerItem::new);
		GOLDEN_HAMMER = register("golden_hammer", GoldenHammerItem::new);
		NETHERITE_HAMMER = register("netherite_hammer", NetheriteHammerItem::new);
		ENHANCED_WOODEN_HAMMER = register("enhanced_wooden_hammer", EnhancedWoodenHammerItem::new);
		ENHANCED_IRON_HAMMER = register("enhanced_iron_hammer", EnhancedIronHammerItem::new);
		ENHANCED_STONE_HAMMER = register("enhanced_stone_hammer", EnhancedStoneHammerItem::new);
		ENHANCED_COPPER_HAMMER = register("enhanced_copper_hammer", EnhancedCopperHammerItem::new);
		ENHANCED_GOLDEN_HAMMER = register("enhanced_golden_hammer", EnhancedGoldenHammerItem::new);
		ENHANCED_DIAMOND_HAMMER = register("enhanced_diamond_hammer", EnhancedDiamondHammerItem::new);
		ENHANCED_NETHERITE_HAMMER = register("enhanced_netherite_hammer", EnhancedNetheriteHammerItem::new);
		ENHANCED_STICK = register("enhanced_stick", EnhancedStickItem::new);
	}

	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) Items.registerItem(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(HammersMod.MODID, name)), (Function<Item.Properties, Item>) supplier);
	}
}
