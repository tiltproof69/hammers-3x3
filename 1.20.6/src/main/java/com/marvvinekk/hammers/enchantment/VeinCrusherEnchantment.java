package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.tags.ItemTags;

import com.marvvinekk.hammers.area.Family;

public class VeinCrusherEnchantment extends Enchantment {
	public VeinCrusherEnchantment() {
		super(Enchantment.definition(ItemTags.MINING_ENCHANTABLE, 2, 1, Enchantment.dynamicCost(15, 10), Enchantment.dynamicCost(65, 10), 4, EquipmentSlot.values()

		));
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack itemstack) {
		return itemstack.is(Family.enchantable("vein_crusher"));
	}

	@Override
	public boolean canEnchant(ItemStack itemstack) {
		return canApplyAtEnchantingTable(itemstack);
	}

	@Override
	protected boolean checkCompatibility(Enchantment enchantment) {
		return super.checkCompatibility(enchantment) && Family.compatible("vein_crusher", enchantment);
	}
}
