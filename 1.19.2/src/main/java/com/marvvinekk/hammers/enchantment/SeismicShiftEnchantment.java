package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import com.marvvinekk.hammers.area.Family;

public class SeismicShiftEnchantment extends Enchantment {
	public SeismicShiftEnchantment() {
		super(Enchantment.Rarity.UNCOMMON, EnchantmentCategory.BREAKABLE, EquipmentSlot.values());
	}

	@Override
	public int getMinCost(int level) {
		return 25 + (level - 1) * 10;
	}

	@Override
	public int getMaxCost(int level) {
		return getMinCost(level) + 50;
	}

	@Override
	protected boolean checkCompatibility(Enchantment enchantment) {
		return super.checkCompatibility(enchantment) && Family.compatible("seismic_shift", enchantment);
	}

	@Override
	public boolean isTreasureOnly() {
		return true;
	}

	@Override
	public boolean canEnchant(ItemStack stack) {
		return stack.is(Family.AREA_TOOLS);
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack stack) {
		return canEnchant(stack);
	}
}
