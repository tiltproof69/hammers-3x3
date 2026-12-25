package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.tags.ItemTags;

import com.marvvinekk.hammers.area.Family;

public class ThunderstrikeEnchantment extends Enchantment {
	public ThunderstrikeEnchantment() {
		super(Enchantment.definition(ItemTags.MINING_ENCHANTABLE, 1, 1, Enchantment.dynamicCost(25, 10), Enchantment.dynamicCost(75, 10), 8, EquipmentSlot.values()

		));
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack itemstack) {
		return itemstack.is(Family.enchantable("thunderstrike"));
	}

	@Override
	public boolean canEnchant(ItemStack itemstack) {
		return canApplyAtEnchantingTable(itemstack);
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
