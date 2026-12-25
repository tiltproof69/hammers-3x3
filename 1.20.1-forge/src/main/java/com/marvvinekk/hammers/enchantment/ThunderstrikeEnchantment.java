package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import com.marvvinekk.hammers.area.Family;

public class ThunderstrikeEnchantment extends Enchantment {
	private static final EnchantmentCategory ENCHANTMENT_CATEGORY = EnchantmentCategory.create("hammers_thunderstrike",
			item -> new ItemStack(item).is(Family.enchantable("thunderstrike")));

	public ThunderstrikeEnchantment() {
		this(EquipmentSlot.values());
	}

	private ThunderstrikeEnchantment(EquipmentSlot... slots) {
		super(Enchantment.Rarity.VERY_RARE, ENCHANTMENT_CATEGORY, slots);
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
		return super.checkCompatibility(enchantment) && Family.compatible("thunderstrike", enchantment);
	}

	@Override
	public boolean isTreasureOnly() {
		return true;
	}
}
