package com.marvvinekk.hammers.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

import com.marvvinekk.hammers.HammersMod;
import com.marvvinekk.hammers.area.Family;

public class HammersTabs {
	public static ResourceKey<CreativeModeTab> TAB_HAMMERS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(HammersMod.MODID, "hammers"));

	public static void load() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_HAMMERS,
				FabricItemGroup.builder().title(Component.translatable(Family.together() ? "item_group.hammers.family" : "item_group.hammers.hammers")).icon(() -> new ItemStack(HammersItems.ENHANCED_IRON_HAMMER)).displayItems((parameters, tabData) -> {
					tabData.accept(HammersItems.WOODEN_HAMMER);
					tabData.accept(HammersItems.STONE_HAMMER);
					tabData.accept(HammersItems.COPPER_HAMMER);
					tabData.accept(HammersItems.GOLDEN_HAMMER);
					tabData.accept(HammersItems.IRON_HAMMER);
					tabData.accept(HammersItems.DIAMOND_HAMMER);
					tabData.accept(HammersItems.NETHERITE_HAMMER);
					tabData.accept(HammersItems.ENHANCED_STICK);
					tabData.accept(HammersItems.ENHANCED_WOODEN_HAMMER);
					tabData.accept(HammersItems.ENHANCED_STONE_HAMMER);
					tabData.accept(HammersItems.ENHANCED_COPPER_HAMMER);
					tabData.accept(HammersItems.ENHANCED_GOLDEN_HAMMER);
					tabData.accept(HammersItems.ENHANCED_IRON_HAMMER);
					tabData.accept(HammersItems.ENHANCED_DIAMOND_HAMMER);
					tabData.accept(HammersItems.ENHANCED_NETHERITE_HAMMER);
				}).build());
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tabData -> {
			tabData.accept(HammersItems.WOODEN_HAMMER);
			tabData.accept(HammersItems.STONE_HAMMER);
			tabData.accept(HammersItems.COPPER_HAMMER);
			tabData.accept(HammersItems.GOLDEN_HAMMER);
			tabData.accept(HammersItems.IRON_HAMMER);
			tabData.accept(HammersItems.DIAMOND_HAMMER);
			tabData.accept(HammersItems.NETHERITE_HAMMER);
			tabData.accept(HammersItems.ENHANCED_WOODEN_HAMMER);
			tabData.accept(HammersItems.ENHANCED_STONE_HAMMER);
			tabData.accept(HammersItems.ENHANCED_COPPER_HAMMER);
			tabData.accept(HammersItems.ENHANCED_GOLDEN_HAMMER);
			tabData.accept(HammersItems.ENHANCED_IRON_HAMMER);
			tabData.accept(HammersItems.ENHANCED_DIAMOND_HAMMER);
			tabData.accept(HammersItems.ENHANCED_NETHERITE_HAMMER);
		});
	}
}
