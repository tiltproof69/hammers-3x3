package com.marvvinekk.hammers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import java.util.function.Function;

import com.marvvinekk.hammers.item.*;
import com.marvvinekk.hammers.HammersMod;

public class HammersItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(HammersMod.MODID);
	public static final DeferredItem<Item> WOODEN_HAMMER;
	public static final DeferredItem<Item> STONE_HAMMER;
	public static final DeferredItem<Item> COPPER_HAMMER;
	public static final DeferredItem<Item> IRON_HAMMER;
	public static final DeferredItem<Item> DIAMOND_HAMMER;
	public static final DeferredItem<Item> GOLDEN_HAMMER;
	public static final DeferredItem<Item> NETHERITE_HAMMER;
	public static final DeferredItem<Item> ENHANCED_WOODEN_HAMMER;
	public static final DeferredItem<Item> ENHANCED_IRON_HAMMER;
	public static final DeferredItem<Item> ENHANCED_STONE_HAMMER;
	public static final DeferredItem<Item> ENHANCED_COPPER_HAMMER;
	public static final DeferredItem<Item> ENHANCED_GOLDEN_HAMMER;
	public static final DeferredItem<Item> ENHANCED_DIAMOND_HAMMER;
	public static final DeferredItem<Item> ENHANCED_NETHERITE_HAMMER;
	public static final DeferredItem<Item> ENHANCED_STICK;
	static {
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

	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}
