package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import com.marvvinekk.hammers.area.Family;

public class MoltenCoreEnchantment extends Enchantment {
	private static final EnchantmentCategory ENCHANTMENT_CATEGORY = EnchantmentCategory.create("hammers_molten_core",
			item -> new ItemStack(item).is(Family.AREA_TOOLS));

	public MoltenCoreEnchantment() {
		this(EquipmentSlot.values());
	}

	private MoltenCoreEnchantment(EquipmentSlot... slots) {
		super(Enchantment.Rarity.RARE, ENCHANTMENT_CATEGORY, slots);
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
		return super.checkCompatibility(enchantment) && Family.compatible("molten_core", enchantment) && enchantment != Enchantments.SILK_TOUCH;
	}
}
