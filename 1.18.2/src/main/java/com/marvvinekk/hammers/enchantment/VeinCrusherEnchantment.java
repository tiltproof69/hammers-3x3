package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import com.marvvinekk.hammers.area.Family;

public class VeinCrusherEnchantment extends Enchantment {
	public VeinCrusherEnchantment() {
		super(Enchantment.Rarity.RARE, EnchantmentCategory.BREAKABLE, EquipmentSlot.values());
	}

	@Override
	public int getMinCost(int level) {
		return 15 + (level - 1) * 10;
	}

	@Override
	public int getMaxCost(int level) {
		return getMinCost(level) + 50;
	}

	@Override
	protected boolean checkCompatibility(Enchantment enchantment) {
		return super.checkCompatibility(enchantment) && Family.compatible("vein_crusher", enchantment);
	}

	@Override
	public boolean canEnchant(ItemStack stack) {
		return stack.is(Family.enchantable("vein_crusher"));
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack stack) {
		return canEnchant(stack);
	}
}
