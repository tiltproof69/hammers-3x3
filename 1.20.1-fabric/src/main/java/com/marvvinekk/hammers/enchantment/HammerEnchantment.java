package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;

import com.marvvinekk.hammers.area.Family;

public class HammerEnchantment extends Enchantment {
	private final String name;
	private final int maxLevel;
	private final int baseCost;
	private final List<Enchantment> alsoIncompatible;

	public HammerEnchantment(String name, Enchantment.Rarity rarity, int maxLevel, int baseCost, Enchantment... alsoIncompatible) {
		super(rarity, EnchantmentCategory.DIGGER, EquipmentSlot.values());
		this.name = name;
		this.maxLevel = maxLevel;
		this.baseCost = baseCost;
		this.alsoIncompatible = List.of(alsoIncompatible);
	}

	@Override
	public int getMaxLevel() {
		return maxLevel;
	}

	@Override
	public int getMinCost(int level) {
		return baseCost + (level - 1) * 10;
	}

	@Override
	public int getMaxCost(int level) {
		return getMinCost(level) + 50;
	}

	@Override
	public boolean canEnchant(ItemStack itemstack) {
		return itemstack.is("thunderstrike".equals(name) || "vein_crusher".equals(name) ? Family.enchantable(name) : Family.AREA_TOOLS);
	}

	@Override
	protected boolean checkCompatibility(Enchantment enchantment) {
		return super.checkCompatibility(enchantment) && Family.compatible(name, enchantment) && !alsoIncompatible.contains(enchantment);
	}

	@Override
	public boolean isTreasureOnly() {
		return "thunderstrike".equals(name);
	}
}
