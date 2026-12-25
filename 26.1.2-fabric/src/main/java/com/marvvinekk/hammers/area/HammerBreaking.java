package com.marvvinekk.hammers.area;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.GameMasterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.Set;


public final class HammerBreaking {
	private record Breaker(BlockPos pos, BlockState state, Direction face, boolean hadBlockEntity) {
	}

	private static final ThreadLocal<Breaker> CURRENT = new ThreadLocal<>();

	private static final ThreadLocal<Boolean> INSIDE = ThreadLocal.withInitial(() -> Boolean.FALSE);
	private static boolean initialised;

	public static synchronized void init() {
		if (initialised)
			return;
		initialised = true;
		PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
			if (!world.isClientSide() && !INSIDE.get() && player instanceof ServerPlayer serverPlayer) {
				if (HammerArea.isHammer(serverPlayer.getMainHandItem()))
					CURRENT.set(new Breaker(pos.immutable(), state, HammerArea.targetedFace(serverPlayer, world, pos, state), blockEntity != null));
				else
					CURRENT.remove();
			}
			return true;
		});
	}

	public static void afterMine(Level world, BlockPos origin, Entity entity, ItemStack itemstack) {
		Breaker breaker = CURRENT.get();
		CURRENT.remove();
		if (!(world instanceof ServerLevel level) || !(entity instanceof ServerPlayer player) || itemstack.isEmpty())
			return;
		if (breaker == null || !breaker.pos().equals(origin))
			return;
		Set<BlockPos> area = Set.of();
		if (!player.isShiftKeyDown() && HammerArea.canStartArea(level, origin, breaker.state()))
			area = HammerArea.area(level, player, origin, breaker.state(), breaker.face(), itemstack);
		HammerDrops.afterBreak(level, player, itemstack, origin, area, breaker.hadBlockEntity());
		GameType gameType = player.gameMode.getGameModeForPlayer();
		for (BlockPos pos : area) {
			BlockState state = level.getBlockState(pos);
			if (HammerArea.canSweep(level, player, pos, state) && level.mayInteract(player, pos))
				breakAsPlayer(level, player, gameType, pos, state, itemstack);
		}
	}

	private static void breakAsPlayer(ServerLevel level, ServerPlayer player, GameType gameType, BlockPos pos, BlockState state, ItemStack tool) {
		if (!tool.canDestroyBlock(state, level, pos, player))
			return;
		Block block = state.getBlock();
		if ((block instanceof GameMasterBlock && !player.canUseGameMasterBlocks()) || player.blockActionRestricted(level, pos, gameType))
			return;
		BlockEntity blockEntity = level.getBlockEntity(pos);
		INSIDE.set(Boolean.TRUE);
		try {
			if (!PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak(level, player, pos, state, blockEntity)) {
				PlayerBlockBreakEvents.CANCELED.invoker().onBlockBreakCanceled(level, player, pos, state, blockEntity);
				return;
			}
		} finally {
			INSIDE.set(Boolean.FALSE);
		}

		if (player.connection != null)
			player.connection.send(new ClientboundLevelEventPacket(2001, pos, Block.getId(state), false));
		BlockState broken = block.playerWillDestroy(level, pos, state, player);
		boolean removed = level.removeBlock(pos, false);
		if (removed) {
			PlayerBlockBreakEvents.AFTER.invoker().afterBlockBreak(level, player, pos, broken, blockEntity);
			block.destroy(level, pos, broken);
		}
		if (removed && player.hasCorrectToolForDrops(broken))
			block.playerDestroy(level, player, pos, broken, blockEntity, tool.copy());
	}
}
