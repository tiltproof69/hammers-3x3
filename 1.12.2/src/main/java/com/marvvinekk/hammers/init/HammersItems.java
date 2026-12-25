package com.marvvinekk.hammers.init;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;

import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.hammers.item.HammerTier;
import com.marvvinekk.hammers.item.HammerItem;
import com.marvvinekk.hammers.item.EnhancedStickItem;
import com.marvvinekk.hammers.HammersMod;

@Mod.EventBusSubscriber(modid = HammersMod.MODID)
public final class HammersItems {
	public static final Map<HammerTier, Item> HAMMERS = new EnumMap<>(HammerTier.class);
	public static Item ENHANCED_STICK;

	private HammersItems() {
	}

	@SubscribeEvent
	public static void registerItems(RegistryEvent.Register<Item> event) {
		for (HammerTier tier : HammerTier.values()) {
			if (tier == HammerTier.ENHANCED_WOODEN) {
				ENHANCED_STICK = new EnhancedStickItem();
				event.getRegistry().register(ENHANCED_STICK);
			}
			Item hammer = new HammerItem(tier);
			HAMMERS.put(tier, hammer);
			event.getRegistry().register(hammer);
		}
	}

	@Mod.EventBusSubscriber(modid = HammersMod.MODID, value = Side.CLIENT)
	public static final class Models {
		@SubscribeEvent
		public static void registerModels(ModelRegistryEvent event) {
			model(ENHANCED_STICK);
			HAMMERS.values().forEach(Models::model);
		}

		private static void model(Item item) {
			ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
		}
	}
}
