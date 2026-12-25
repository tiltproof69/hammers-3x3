package com.marvvinekk.hammers.enchantment;

import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.tags.ItemTags;

import com.marvvinekk.hammers.area.Family;

public class MoltenCoreEnchantment extends Enchantment {
	public MoltenCoreEnchantment() {
		super(Enchantment.definition(ItemTags.MINING_ENCHANTABLE, 2, 1, Enchantment.dynamicCost(15, 10), Enchantment.dynamicCost(65, 10), 4, EquipmentSlot.values()

		));
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack itemstack) {
		return itemstack.is(Family.AREA_TOOLS);
	}

	@Override
	public boolean canEnchant(ItemStack itemstack) {
		return canApplyAtEnchantingTable(itemstack);
	}

	@Override
	protected boolean checkCompatibility(Enchantment enchantment) {
		return super.checkCompatibility(enchantment) && Family.compatible("molten_core", enchantment) && enchantment != Enchantments.SILK_TOUCH;
	}
}
