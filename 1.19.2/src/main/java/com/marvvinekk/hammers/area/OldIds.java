package com.marvvinekk.hammers.area;

import net.minecraftforge.registries.MissingMappingsEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;

import java.util.Set;

import com.marvvinekk.hammers.HammersMod;

@Mod.EventBusSubscriber(modid = HammersMod.MODID)
public final class OldIds {
	private static final Set<String> TOOLS = Set.of("toolsextension");
	private static final Set<String> STICKS = Set.of("toolsextension", "spades_extension", "double_axes_extension");

	private OldIds() {
	}

	@SubscribeEvent
	public static void onMissingItems(MissingMappingsEvent event) {
		for (MissingMappingsEvent.Mapping<Item> mapping : event.getAllMappings(ForgeRegistries.Keys.ITEMS)) {
			Item item = target(mapping.getKey());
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
