package com.marvvinekk.hammers.area;

import net.minecraftforge.common.ForgeConfigSpec;

public final class HammerConfig {
	public static final ForgeConfigSpec SPEC;
	public static final ForgeConfigSpec.BooleanValue AREA;
	public static final ForgeConfigSpec.BooleanValue VEIN_CRUSHER;
	public static final ForgeConfigSpec.IntValue VEIN_LIMIT;
	public static final ForgeConfigSpec.BooleanValue THUNDERSTRIKE;
	public static final ForgeConfigSpec.DoubleValue THUNDERSTRIKE_DAMAGE;
	public static final ForgeConfigSpec.IntValue THUNDERSTRIKE_COOLDOWN;
	public static final ForgeConfigSpec.IntValue THUNDERSTRIKE_COST;
	public static final ForgeConfigSpec.DoubleValue CRIMSON_DAMAGE;
	public static final ForgeConfigSpec.IntValue CRIMSON_COOLDOWN;
	public static final ForgeConfigSpec.IntValue CRIMSON_COST;

	static {
		ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
		builder.push("area");
		AREA = builder.comment("Hammers mine a 3x3 (5x5 with Seismic Shift). Off = they work like normal pickaxes. The enchantments below keep their own switches.").define("enabled", true);
		builder.pop().push("veinCrusher");
		VEIN_CRUSHER = builder.comment("Vein Crusher also takes the rest of an ore vein the swing hits.").define("enabled", true);
		VEIN_LIMIT = builder.comment("Most extra ore blocks one swing can take.").defineInRange("maxBlocks", 32, 1, 512);
		builder.pop().push("thunderstrike");
		THUNDERSTRIKE = builder.comment("Thunderstrike throws lightning at the mob you right-click.").define("enabled", true);
		THUNDERSTRIKE_DAMAGE = builder.comment("Damage to the mob.").defineInRange("damage", 30.0D, 0.0D, 200.0D);
		THUNDERSTRIKE_COOLDOWN = builder.comment("Cooldown in ticks (20 = 1 second).").defineInRange("cooldown", 60, 0, 1200);
		THUNDERSTRIKE_COST = builder.comment("Durability used per strike.").defineInRange("durability", 8, 0, 100);
		CRIMSON_DAMAGE = builder.comment("The same three for Crimson Thunder (Thunderstrike and Radiance on one hammer).").defineInRange("crimsonDamage", 50.0D, 0.0D, 200.0D);
		CRIMSON_COOLDOWN = builder.comment("Crimson Thunder cooldown in ticks.").defineInRange("crimsonCooldown", 90, 0, 1200);
		CRIMSON_COST = builder.comment("Durability used per Crimson Thunder.").defineInRange("crimsonDurability", 4, 0, 100);
		builder.pop();
		SPEC = builder.build();
	}

	private HammerConfig() {
	}
}
