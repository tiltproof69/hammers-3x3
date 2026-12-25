package com.marvvinekk.hammers.init;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

import com.marvvinekk.hammers.item.HammerTier;
import com.marvvinekk.hammers.area.Family;

public final class HammersTabs {
	public static final CreativeTabs TAB = new CreativeTabs("tabhammers") {
		@Override
		@SideOnly(Side.CLIENT)
		public ItemStack getTabIconItem() {
			return new ItemStack(HammersItems.HAMMERS.get(HammerTier.ENHANCED_IRON));
		}

		@Override
		@SideOnly(Side.CLIENT)
		public String getTranslatedTabLabel() {
			return Family.together() ? "item_group.hammers.family" : super.getTranslatedTabLabel();
		}
	};

	private HammersTabs() {
	}
}
