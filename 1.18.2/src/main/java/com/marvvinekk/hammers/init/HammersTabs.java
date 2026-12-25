package com.marvvinekk.hammers.init;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;

import com.marvvinekk.hammers.area.Family;

public class HammersTabs {
	public static CreativeModeTab TAB_HAMMERS;

	public static void load() {
		TAB_HAMMERS = new CreativeModeTab("hammers.hammers") {
			@Override
			@OnlyIn(Dist.CLIENT)
			public ItemStack makeIcon() {
				return new ItemStack(HammersItems.ENHANCED_IRON_HAMMER.get());
			}

			@Override
			public net.minecraft.network.chat.Component getDisplayName() {
				return new net.minecraft.network.chat.TranslatableComponent(Family.together() ? "item_group.hammers.family" : "itemGroup.hammers.hammers");
			}

			@Override
			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		}.setBackgroundSuffix("item_search.png");
	}
}
