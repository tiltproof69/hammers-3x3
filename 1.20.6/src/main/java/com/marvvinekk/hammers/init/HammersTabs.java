package com.marvvinekk.hammers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.hammers.HammersMod;
import com.marvvinekk.hammers.area.Family;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class HammersTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HammersMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HAMMERS = REGISTRY.register("hammers",
			() -> CreativeModeTab.builder().title(Component.translatable(Family.together() ? "item_group.hammers.family" : "item_group.hammers.hammers")).icon(() -> new ItemStack(HammersItems.ENHANCED_IRON_HAMMER.get())).displayItems((parameters, tabData) -> {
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
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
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
