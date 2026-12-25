package com.marvvinekk.hammers.area;

public final class HammerConfig {
	private static final ConfigFile FILE = new ConfigFile("hammers-common.toml");
	public static final ConfigFile.Bool AREA = FILE.define("area", "enabled", true, "Hammers mine a 3x3 (5x5 with Seismic Shift). Off = they work like normal pickaxes. The enchantments below keep their own switches.");
	public static final ConfigFile.Bool VEIN_CRUSHER = FILE.define("veinCrusher", "enabled", true, "Vein Crusher also takes the rest of an ore vein the swing hits.");
	public static final ConfigFile.Int VEIN_LIMIT = FILE.defineInRange("veinCrusher", "maxBlocks", 32, 1, 512, "Most extra ore blocks one swing can take.");
	public static final ConfigFile.Bool THUNDERSTRIKE = FILE.define("thunderstrike", "enabled", true, "Thunderstrike throws lightning at the mob you right-click.");
	public static final ConfigFile.Dbl THUNDERSTRIKE_DAMAGE = FILE.defineInRange("thunderstrike", "damage", 30.0D, 0.0D, 200.0D, "Damage to the mob.");
	public static final ConfigFile.Int THUNDERSTRIKE_COOLDOWN = FILE.defineInRange("thunderstrike", "cooldown", 60, 0, 1200, "Cooldown in ticks (20 = 1 second).");
	public static final ConfigFile.Int THUNDERSTRIKE_COST = FILE.defineInRange("thunderstrike", "durability", 8, 0, 100, "Durability used per strike.");
	public static final ConfigFile.Dbl CRIMSON_DAMAGE = FILE.defineInRange("thunderstrike", "crimsonDamage", 50.0D, 0.0D, 200.0D, "The same three for Crimson Thunder (Thunderstrike and Radiance on one hammer).");
	public static final ConfigFile.Int CRIMSON_COOLDOWN = FILE.defineInRange("thunderstrike", "crimsonCooldown", 90, 0, 1200, "Crimson Thunder cooldown in ticks.");
	public static final ConfigFile.Int CRIMSON_COST = FILE.defineInRange("thunderstrike", "crimsonDurability", 4, 0, 100, "Durability used per Crimson Thunder.");

	private HammerConfig() {
	}

	public static void load() {
		FILE.load();
	}
}
