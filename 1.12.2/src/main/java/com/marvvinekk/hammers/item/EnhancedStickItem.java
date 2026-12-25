package com.marvvinekk.hammers.item;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.block.state.IBlockState;

import java.util.List;

import com.marvvinekk.hammers.init.HammersTabs;
import com.marvvinekk.hammers.HammersMod;

import com.google.common.collect.Multimap;

public class EnhancedStickItem extends Item {
	public EnhancedStickItem() {
		setMaxDamage(100);
		setMaxStackSize(1);
		setUnlocalizedName("enhanced_stick");
		setRegistryName(HammersMod.MODID, "enhanced_stick");
		setCreativeTab(HammersTabs.TAB);
	}

	@Override
	public float getDestroySpeed(ItemStack stack, IBlockState state) {
		return 1.6F;
	}

	@Override
	public Multimap<String, AttributeModifier> getItemAttributeModifiers(EntityEquipmentSlot slot) {
		Multimap<String, AttributeModifier> modifiers = super.getItemAttributeModifiers(slot);
		if (slot == EntityEquipmentSlot.MAINHAND) {
			modifiers.put(SharedMonsterAttributes.ATTACK_DAMAGE.getName(), new AttributeModifier(ATTACK_DAMAGE_MODIFIER, "Item modifier", 2.2D, 0));
			modifiers.put(SharedMonsterAttributes.ATTACK_SPEED.getName(), new AttributeModifier(ATTACK_SPEED_MODIFIER, "Item modifier", -2.4D, 0));
		}
		return modifiers;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack itemstack, World world, List<String> list, ITooltipFlag flag) {
		super.addInformation(itemstack, world, list, flag);
		list.add("\u00A78Enhancement ingredient.");
	}

	@Override
	public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
		stack.damageItem(1 + MathHelper.getInt(attacker.getRNG(), 1, 3), attacker);
		return true;
	}
}
