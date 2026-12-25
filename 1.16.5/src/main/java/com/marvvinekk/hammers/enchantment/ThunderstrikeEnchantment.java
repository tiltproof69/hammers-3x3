package com.marvvinekk.hammers.enchantment;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.enchantment.EnchantmentType;
import net.minecraft.enchantment.Enchantment;

import com.marvvinekk.hammers.area.Family;

public class ThunderstrikeEnchantment extends Enchantment {
	public ThunderstrikeEnchantment() {
		super(Enchantment.Rarity.VERY_RARE, EnchantmentType.BREAKABLE, new EquipmentSlotType[]{EquipmentSlotType.HEAD, EquipmentSlotType.CHEST, EquipmentSlotType.LEGS, EquipmentSlotType.FEET, EquipmentSlotType.MAINHAND, EquipmentSlotType.OFFHAND});
	}

	@Override
	public int getMinEnchantability(int level) {
		return 25 + (level - 1) * 10;
	}

	@Override
	public int getMaxEnchantability(int level) {
		return getMinEnchantability(level) + 50;
	}

	@Override
	protected boolean canApplyTogether(Enchantment enchantment) {
		return super.canApplyTogether(enchantment) && Family.compatible("thunderstrike", enchantment);
	}

	@Override
	public boolean isTreasureEnchantment() {
		return true;
	}

	@Override
	public boolean canApply(ItemStack stack) {
		return stack.getItem().isIn(Family.enchantable("thunderstrike"));
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack stack) {
		return canApply(stack);
	}
}
