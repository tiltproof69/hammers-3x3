package com.marvvinekk.hammers.enchantment;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

import java.util.List;
import java.util.Arrays;

import com.marvvinekk.hammers.area.Family;

@Mod.EventBusSubscriber(modid = "hammers")
public class HammerEnchantment extends Enchantment {
	private final String name;
	private final int maxLevel;
	private final int baseCost;
	private final boolean treasure;
	private final List<Enchantment> alsoIncompatible;

	public HammerEnchantment(String name, Rarity rarity, int maxLevel, int baseCost, boolean treasure, Enchantment... alsoIncompatible) {
		super(rarity, EnumEnchantmentType.DIGGER, new EntityEquipmentSlot[]{EntityEquipmentSlot.MAINHAND});
		this.name = name;
		this.maxLevel = maxLevel;
		this.baseCost = baseCost;
		this.treasure = treasure;
		this.alsoIncompatible = Arrays.asList(alsoIncompatible);
		setName("hammers." + name);
		setRegistryName("hammers", name);
	}

	@SubscribeEvent
	public static void registerEnchantments(RegistryEvent.Register<Enchantment> event) {
		event.getRegistry().registerAll(new HammerEnchantment("tunneler", Rarity.UNCOMMON, 2, 5, false), new HammerEnchantment("magnetism", Rarity.UNCOMMON, 1, 5, false),
				new HammerEnchantment("molten_core", Rarity.RARE, 1, 15, false, Enchantments.SILK_TOUCH), new HammerEnchantment("vein_crusher", Rarity.RARE, 1, 15, false),
				new HammerEnchantment("thunderstrike", Rarity.VERY_RARE, 1, 25, true), new HammerEnchantment("radiance", Rarity.UNCOMMON, 1, 5, false));
	}

	@Override
	public int getMaxLevel() {
		return maxLevel;
	}

	@Override
	public int getMinEnchantability(int level) {
		return baseCost + (level - 1) * 10;
	}

	@Override
	public int getMaxEnchantability(int level) {
		return getMinEnchantability(level) + 50;
	}

	@Override
	public boolean canApply(ItemStack itemstack) {
		return Family.supports(name, itemstack);
	}

	@Override
	public boolean canApplyAtEnchantingTable(ItemStack itemstack) {
		return Family.supports(name, itemstack);
	}

	@Override
	protected boolean canApplyTogether(Enchantment enchantment) {
		return super.canApplyTogether(enchantment) && Family.compatible(name, enchantment) && !alsoIncompatible.contains(enchantment);
	}

	@Override
	public boolean isTreasureEnchantment() {
		return treasure;
	}
}
