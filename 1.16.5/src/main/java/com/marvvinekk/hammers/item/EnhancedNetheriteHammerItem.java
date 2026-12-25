package com.marvvinekk.hammers.item;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.World;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.block.BlockState;

import java.util.List;

import com.marvvinekk.hammers.area.HammerBreaking;
import com.marvvinekk.hammers.init.HammersTabs;

public class EnhancedNetheriteHammerItem extends PickaxeItem {
	public EnhancedNetheriteHammerItem() {
		super(new IItemTier() {
			public int getMaxUses() {
				return 2640;
			}

			public float getEfficiency() {
				return 9.5f;
			}

			public float getAttackDamage() {
				return 6f;
			}

			public int getHarvestLevel() {
				return 4;
			}

			public int getEnchantability() {
				return 17;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.fromStacks(new ItemStack(Items.NETHERITE_INGOT));
			}
		}, 1, -3.3f, new Item.Properties().group(HammersTabs.TAB_HAMMERS).isImmuneToFire());
	}

	@Override
	public boolean onBlockDestroyed(ItemStack itemstack, World world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
		boolean retval = super.onBlockDestroyed(itemstack, world, blockstate, pos, entity);
		HammerBreaking.afterMine(world, pos, entity, itemstack);
		return retval;
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void addInformation(ItemStack itemstack, World world, List<ITextComponent> list, ITooltipFlag flag) {
		super.addInformation(itemstack, world, list, flag);
		list.add(new TranslationTextComponent("item.hammers.enhanced_netherite_hammer.description_0"));
		list.add(new TranslationTextComponent("item.hammers.enhanced_netherite_hammer.description_1"));
	}
}
