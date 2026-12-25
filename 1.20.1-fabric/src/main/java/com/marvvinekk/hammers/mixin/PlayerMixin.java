package com.marvvinekk.hammers.mixin;

import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.player.Player;

import com.marvvinekk.hammers.area.HammerBalance;

@Mixin(Player.class)
public abstract class PlayerMixin {
	@ModifyVariable(method = "getDestroySpeed", at = @At(value = "RETURN", shift = At.Shift.BEFORE), ordinal = 0)
	private float hammers$slowestBlock(float speed) {
		return HammerBalance.apply((Player) (Object) this, speed);
	}
}
