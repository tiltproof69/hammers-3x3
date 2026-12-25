package com.marvvinekk.hammers.area;

import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.item.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;

import java.util.Set;

import com.google.common.collect.ImmutableSet;

import com.marvvinekk.hammers.HammersMod;

@Mod.EventBusSubscriber(modid = HammersMod.MODID)
public final class OldIds {
	private static final Set<String> TOOLS = ImmutableSet.of("toolsextension");
	private static final Set<String> STICKS = ImmutableSet.of("toolsextension", "spades_extension", "double_axes_extension");

	private OldIds() {
	}

	@SubscribeEvent
	public static void onMissingItems(RegistryEvent.MissingMappings<Item> event) {
		for (RegistryEvent.MissingMappings.Mapping<Item> mapping : event.getAllMappings()) {
			Item item = target(mapping.key);
			if (item != null)
				mapping.remap(item);
		}
	}

	private static Item target(ResourceLocation old) {
		String path = old.getPath();
		boolean mine = TOOLS.contains(old.getNamespace()) && path.endsWith("_hammer");
		boolean stick = STICKS.contains(old.getNamespace()) && path.equals("enhanced_stick");
		if (!mine && !stick)
			return null;
		Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(HammersMod.MODID, path));
		return item == null || item == Items.AIR ? null : item;
	}
}
