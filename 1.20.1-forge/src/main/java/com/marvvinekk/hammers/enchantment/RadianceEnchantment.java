package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import com.marvvinekk.hammers.area.Family;

public class RadianceEnchantment extends Enchantment {
	private static final EnchantmentCategory ENCHANTMENT_CATEGORY = EnchantmentCategory.create("hammers_radiance",
			item -> new ItemStack(item).is(Family.AREA_TOOLS));

	public RadianceEnchantment() {
		this(EquipmentSlot.values());
	}

	private RadianceEnchantment(EquipmentSlot... slots) {
		super(Enchantment.Rarity.UNCOMMON, ENCHANTMENT_CATEGORY, slots);
	}

	@Override
	public int getMinCost(int level) {
		return 5 + (level - 1) * 10;
	}

	@Override
	public int getMaxCost(int level) {
		return getMinCost(level) + 50;
	}

	@Override
	protected boolean checkCompatibility(Enchantment enchantment) {
		return super.checkCompatibility(enchantment) && Family.compatible("radiance", enchantment);
	}
}
