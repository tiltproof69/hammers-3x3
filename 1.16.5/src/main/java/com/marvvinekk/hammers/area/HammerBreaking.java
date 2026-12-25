package com.marvvinekk.hammers.area;

import net.minecraftforge.common.ForgeHooks;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.GameType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.network.play.server.SPlaySoundEventPacket;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.block.StructureBlock;
import net.minecraft.block.JigsawBlock;
import net.minecraft.block.CommandBlockBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Block;

import java.util.Set;
import java.util.Collections;


public final class HammerBreaking {
	public static void afterMine(World world, BlockPos origin, LivingEntity entity, ItemStack itemstack) {
		if (!(world instanceof ServerWorld) || !(entity instanceof ServerPlayerEntity) || itemstack.isEmpty())
			return;
		ServerWorld level = (ServerWorld) world;
		ServerPlayerEntity player = (ServerPlayerEntity) entity;
		BlockState originState = level.getBlockState(origin);
		Set<BlockPos> area = Collections.emptySet();
		if (!player.isSneaking() && HammerArea.canStartArea(level, origin, originState))
			area = HammerArea.area(level, player, origin, originState, HammerArea.targetedFace(player, level, origin, originState), itemstack);
		HammerDrops.afterBreak(level, player, itemstack, origin, area, level.getTileEntity(origin) != null);
		GameType gameType = player.interactionManager.getGameType();
		for (BlockPos pos : area) {
			BlockState state = level.getBlockState(pos);
			if (HammerArea.canSweep(level, player, pos, state) && level.isBlockModifiable(player, pos))
				breakAsPlayer(level, player, gameType, pos, state, itemstack);
		}
	}

	private static void breakAsPlayer(ServerWorld level, ServerPlayerEntity player, GameType gameType, BlockPos pos, BlockState state, ItemStack tool) {
		int exp = ForgeHooks.onBlockBreakEvent(level, gameType, player, pos);
		if (exp == -1)
			return;
		Block block = state.getBlock();
		boolean gameMaster = block instanceof CommandBlockBlock || block instanceof StructureBlock || block instanceof JigsawBlock;
		if ((gameMaster && !player.canUseCommandBlock()) || player.blockActionRestricted(level, pos, gameType))
			return;
		TileEntity tileEntity = level.getTileEntity(pos);
		boolean canHarvest = state.canHarvestBlock(level, pos, player);
		if (player.connection != null)
			player.connection.sendPacket(new SPlaySoundEventPacket(2001, pos, Block.getStateId(state), false));
		boolean removed = state.removedByPlayer(level, pos, player, canHarvest, level.getFluidState(pos));
		if (removed)
			block.onPlayerDestroy(level, pos, state);
		if (removed && canHarvest)
			block.harvestBlock(level, player, pos, state, tileEntity, tool.copy());
		if (removed && exp > 0)
			block.dropXpOnBlockBreak(level, pos, exp);
	}
}
