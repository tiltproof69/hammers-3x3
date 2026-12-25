package com.marvvinekk.hammers.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import java.util.function.Consumer;

import com.marvvinekk.hammers.area.HammerBreaking;

public class EnhancedNetheriteHammerItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2640, 9.5f, 0, 17, TagKey.create(Registries.ITEM, ResourceLocation.parse("hammers:enhanced_netherite_hammer_repair_items")));

	public EnhancedNetheriteHammerItem(Item.Properties properties) {
		super(properties.fireResistant().pickaxe(TOOL_MATERIAL, 7f, -3.3f));
	}

	@Override
	public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
		boolean retval = super.mineBlock(itemstack, world, blockstate, pos, entity);
		HammerBreaking.afterMine(world, pos, entity, itemstack);
		return retval;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> componentConsumer, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, tooltipDisplay, componentConsumer, flag);
		componentConsumer.accept(Component.translatable("item.hammers.enhanced_netherite_hammer.description_0"));
		componentConsumer.accept(Component.translatable("item.hammers.enhanced_netherite_hammer.description_1"));
	}
}
