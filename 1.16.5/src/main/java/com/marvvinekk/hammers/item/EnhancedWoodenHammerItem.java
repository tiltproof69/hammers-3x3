package com.marvvinekk.hammers.item;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.World;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.block.BlockState;

import java.util.List;

import com.marvvinekk.hammers.area.HammerBreaking;
import com.marvvinekk.hammers.init.HammersTabs;

public class EnhancedWoodenHammerItem extends PickaxeItem {
	public EnhancedWoodenHammerItem() {
		super(new IItemTier() {
			public int getMaxUses() {
				return 77;
			}

			public float getEfficiency() {
				return 2.5f;
			}

			public float getAttackDamage() {
				return 2f;
			}

			public int getHarvestLevel() {
				return 0;
			}

			public int getEnchantability() {
				return 17;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.fromTag(ItemTags.getCollection().getTagByID(new ResourceLocation("minecraft:planks")));
			}
		}, 1, -3.3f, new Item.Properties().group(HammersTabs.TAB_HAMMERS));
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
		list.add(new TranslationTextComponent("item.hammers.enhanced_wooden_hammer.description_0"));
		list.add(new TranslationTextComponent("item.hammers.enhanced_wooden_hammer.description_1"));
	}
}
