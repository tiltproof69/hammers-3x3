package com.marvvinekk.hammers.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.CreativeModeTabEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

import com.marvvinekk.hammers.area.Family;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class HammersTabs {
	@SubscribeEvent
	public static void buildTabContentsModded(CreativeModeTabEvent.Register event) {
		event.registerCreativeModeTab(new ResourceLocation("hammers", "hammers"),
				builder -> builder.title(Component.translatable(Family.together() ? "item_group.hammers.family" : "item_group.hammers.hammers")).icon(() -> new ItemStack(HammersItems.ENHANCED_IRON_HAMMER.get())).displayItems((parameters, tabData) -> {
					tabData.accept(HammersItems.WOODEN_HAMMER.get());
					tabData.accept(HammersItems.STONE_HAMMER.get());
					tabData.accept(HammersItems.COPPER_HAMMER.get());
					tabData.accept(HammersItems.GOLDEN_HAMMER.get());
					tabData.accept(HammersItems.IRON_HAMMER.get());
					tabData.accept(HammersItems.DIAMOND_HAMMER.get());
					tabData.accept(HammersItems.NETHERITE_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_STICK.get());
					tabData.accept(HammersItems.ENHANCED_WOODEN_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_STONE_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_COPPER_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_GOLDEN_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_IRON_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_DIAMOND_HAMMER.get());
					tabData.accept(HammersItems.ENHANCED_NETHERITE_HAMMER.get());
				}));
	}

	@SubscribeEvent
	public static void buildTabContentsVanilla(CreativeModeTabEvent.BuildContents tabData) {
		if (tabData.getTab() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(HammersItems.WOODEN_HAMMER.get());
			tabData.accept(HammersItems.STONE_HAMMER.get());
			tabData.accept(HammersItems.COPPER_HAMMER.get());
			tabData.accept(HammersItems.GOLDEN_HAMMER.get());
			tabData.accept(HammersItems.IRON_HAMMER.get());
			tabData.accept(HammersItems.DIAMOND_HAMMER.get());
			tabData.accept(HammersItems.NETHERITE_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_WOODEN_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_STONE_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_COPPER_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_GOLDEN_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_IRON_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_DIAMOND_HAMMER.get());
			tabData.accept(HammersItems.ENHANCED_NETHERITE_HAMMER.get());
		}
	}
}
