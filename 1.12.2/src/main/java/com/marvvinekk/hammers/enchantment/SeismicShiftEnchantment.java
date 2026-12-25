package com.marvvinekk.hammers.enchantment;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

import com.marvvinekk.hammers.area.Family;

@Mod.EventBusSubscriber(modid = "hammers")
public class SeismicShiftEnchantment extends Enchantment {
	public static Enchantment INSTANCE;

	public SeismicShiftEnchantment() {
		super(Rarity.UNCOMMON, EnumEnchantmentType.DIGGER, new EntityEquipmentSlot[]{EntityEquipmentSlot.MAINHAND});
		setName("hammers.seismic_shift");
		setRegistryName("hammers", "seismic_shift");
	}

	@SubscribeEvent
	public static void registerEnchantments(RegistryEvent.Register<Enchantment> event) {
		if (INSTANCE == null)
			INSTANCE = new SeismicShiftEnchantment();
		event.getRegistry().register(INSTANCE);
	}

	@Override
	public int getMaxLevel() {
		return 1;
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
	public boolean canApply(ItemStack itemstack) {
		return Family.isAreaTool(itemstack);
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack itemstack) {
		return Family.isAreaTool(itemstack);
	}

	@Override
	protected boolean canApplyTogether(Enchantment enchantment) {
		return super.canApplyTogether(enchantment) && Family.compatible("seismic_shift", enchantment);
	}

	@Override
	public boolean isTreasureEnchantment() {
		return true;
	}
}
