package com.marvvinekk.hammers.item;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.common.util.EnumHelper;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;

public enum HammerTier {
	WOODEN("wooden", false, 65, 1.5F, 1.0F, 15, 0),
	STONE("stone", false, 144, 3.0F, 2.0F, 5, 1),
	GOLDEN("golden", false, 35, 9.0F, 1.0F, 22, 1),
	IRON("iron", false, 275, 4.5F, 3.0F, 14, 2),
	DIAMOND("diamond", false, 1717, 6.0F, 4.0F, 10, 3),
	ENHANCED_WOODEN("wooden", true, 77, 2.5F, 2.0F, 17, 0),
	ENHANCED_STONE("stone", true, 170, 4.5F, 3.0F, 7, 1),
	ENHANCED_GOLDEN("golden", true, 42, 12.5F, 2.0F, 24, 1),
	ENHANCED_IRON("iron", true, 325, 6.5F, 4.0F, 16, 2),
	ENHANCED_DIAMOND("diamond", true, 2029, 8.5F, 5.0F, 12, 3);

	private final String material;
	private final boolean enhanced;
	private final Item.ToolMaterial tier;

	HammerTier(String material, boolean enhanced, int uses, float speed, float attackDamage, int enchantability, int harvestLevel) {
		this.material = material;
		this.enhanced = enhanced;
		this.tier = EnumHelper.addToolMaterial(name() + "_HAMMER", harvestLevel, uses, speed, attackDamage, enchantability);
	}

	public String id() {
		return (enhanced ? "enhanced_" : "") + material + "_hammer";
	}

	public float attackSpeed() {
		return enhanced ? -3.3F : -3.0F;
	}

	public Item.ToolMaterial tier() {
		if (tier.getRepairItemStack().isEmpty())
			tier.setRepairItem(repair());
		return tier;
	}

	private ItemStack repair() {
		switch (material) {
			case "wooden" :
				return new ItemStack(Blocks.PLANKS, 1, OreDictionary.WILDCARD_VALUE);
			case "stone" :
				return new ItemStack(Blocks.COBBLESTONE);
			case "golden" :
				return new ItemStack(Items.GOLD_INGOT);
			case "iron" :
				return new ItemStack(Items.IRON_INGOT);
			default :
				return new ItemStack(Items.DIAMOND);
		}
	}
}
