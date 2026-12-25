package com.marvvinekk.hammers.init;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;

import com.marvvinekk.hammers.area.Family;

public class HammersTabs {
	public static ItemGroup TAB_HAMMERS;

	public static void load() {
		TAB_HAMMERS = new ItemGroup("hammers.hammers") {
			@Override
			@OnlyIn(Dist.CLIENT)
			public ItemStack createIcon() {
				return new ItemStack(HammersItems.ENHANCED_IRON_HAMMER.get());
			}

			@Override
			public ITextComponent getGroupName() {
				return new TranslationTextComponent(Family.together() ? "item_group.hammers.family" : "itemGroup.hammers.hammers");
			}

			@Override
			public boolean hasSearchBar() {
				return false;
			}
		}.setBackgroundImageName("item_search.png");
	}
}
