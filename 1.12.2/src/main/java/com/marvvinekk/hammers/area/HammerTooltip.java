package com.marvvinekk.hammers.area;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;

import java.util.List;

@Mod.EventBusSubscriber(modid = "hammers", value = Side.CLIENT)
public final class HammerTooltip {
	private HammerTooltip() {
	}

	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		ItemStack stack = event.getItemStack();
		if (!HammerArea.isHammer(stack))
			return;
		if (stack.hasTagCompound() && (stack.getTagCompound().getInteger("HideFlags") & 32) != 0)
			return;
		String key = "item.hammers." + stack.getItem().getRegistryName().getResourcePath() + ".description_";
		List<String> tooltip = event.getToolTip();
		int at = Math.min(1, tooltip.size());
		tooltip.add(at, I18n.format(key + "0"));
		tooltip.add(at + 1, I18n.format(key + "1"));
	}
}
