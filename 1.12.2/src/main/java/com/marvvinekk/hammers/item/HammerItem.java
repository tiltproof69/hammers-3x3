package com.marvvinekk.hammers.item;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;

import com.marvvinekk.hammers.init.HammersTabs;
import com.marvvinekk.hammers.area.HammerBreaking;
import com.marvvinekk.hammers.HammersMod;

public class HammerItem extends ItemPickaxe {
	public HammerItem(HammerTier tier) {
		super(tier.tier());
		this.attackSpeed = tier.attackSpeed();
		setUnlocalizedName(tier.id());
		setRegistryName(HammersMod.MODID, tier.id());
		setCreativeTab(HammersTabs.TAB);
	}

	@Override
	public boolean onBlockDestroyed(ItemStack stack, World world, IBlockState state, BlockPos pos, EntityLivingBase entity) {
		boolean result = super.onBlockDestroyed(stack, world, state, pos, entity);
		HammerBreaking.afterMine(world, pos, entity, stack);
		return result;
	}
}
