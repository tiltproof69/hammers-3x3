package com.marvvinekk.hammers.area;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;

import com.marvvinekk.hammers.HammersMod;

@Config(modid = HammersMod.MODID, name = "hammers-common")
public final class HammerConfig {
	@Config.Comment("The 3x3 area")
	public static final Area area = new Area();
	@Config.Comment("Vein Crusher")
	public static final VeinCrusher veinCrusher = new VeinCrusher();
	@Config.Comment("Thunderstrike")
	public static final Strike thunderstrike = new Strike();

	private HammerConfig() {
	}

	public static final class Area {
		@Config.Comment("Hammers mine a 3x3 (5x5 with Seismic Shift). Off = they work like normal pickaxes. The enchantments below keep their own switches.")
		public boolean enabled = true;
		@Config.Comment("Blocks the area never takes, by id (e.g. minecraft:glowstone). The block you hit still breaks.")
		public String[] blacklist = {};
	}

	public static final class VeinCrusher {
		@Config.Comment("Vein Crusher also takes the rest of an ore vein the swing hits.")
		public boolean enabled = true;
		@Config.Comment("Most extra ore blocks one swing can take.")
		@Config.RangeInt(min = 1, max = 512)
		public int maxBlocks = 32;
	}

	public static final class Strike {
		@Config.Comment("Thunderstrike throws lightning at the mob you right-click.")
		public boolean enabled = true;
		@Config.Comment("Damage to the mob.")
		@Config.RangeDouble(min = 0.0D, max = 200.0D)
		public double damage = 30.0D;
		@Config.Comment("Cooldown in ticks (20 = 1 second).")
		@Config.RangeInt(min = 0, max = 1200)
		public int cooldown = 60;
		@Config.Comment("Durability used per strike.")
		@Config.RangeInt(min = 0, max = 100)
		public int durability = 8;
		@Config.Comment("The same three for Crimson Thunder (Thunderstrike and Radiance on one hammer).")
		@Config.RangeDouble(min = 0.0D, max = 200.0D)
		public double crimsonDamage = 50.0D;
		@Config.Comment("Crimson Thunder cooldown in ticks.")
		@Config.RangeInt(min = 0, max = 1200)
		public int crimsonCooldown = 90;
		@Config.Comment("Durability used per Crimson Thunder.")
		@Config.RangeInt(min = 0, max = 100)
		public int crimsonDurability = 4;
	}

	@Mod.EventBusSubscriber(modid = HammersMod.MODID)
	public static final class Sync {
		private Sync() {
		}

		@SubscribeEvent
		public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
			if (HammersMod.MODID.equals(event.getModID()))
				ConfigManager.sync(HammersMod.MODID, Config.Type.INSTANCE);
		}
	}
}
