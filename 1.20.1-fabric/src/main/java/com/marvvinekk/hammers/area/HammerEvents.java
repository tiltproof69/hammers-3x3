package com.marvvinekk.hammers.area;

import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerPlayer;

public final class HammerEvents {
	private static boolean initialised;

	private HammerEvents() {
	}

	public static synchronized void init() {
		if (initialised)
			return;
		initialised = true;
		HammerBlocks.register();
		HammerEntities.register();
		UseItemCallback.EVENT.register((player, level, hand) -> {
			ItemStack stack = player.getItemInHand(hand);
			if (hand == InteractionHand.MAIN_HAND && player instanceof ServerPlayer serverPlayer && Thunderstrike.tryStrike(serverPlayer, stack))
				return InteractionResultHolder.success(stack);
			return InteractionResultHolder.pass(stack);
		});
		ServerTickEvents.START_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers())
				HammerBalance.update(player);
		});
		AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
			DigSide.clicked(player, pos, direction);
			HammerBalance.update(player, pos);
			return InteractionResult.PASS;
		});
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers())
				Radiance.tick(player);
		});
	}
}
