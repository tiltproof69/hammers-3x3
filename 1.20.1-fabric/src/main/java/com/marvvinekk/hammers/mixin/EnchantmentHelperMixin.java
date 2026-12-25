package com.marvvinekk.hammers.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import java.util.List;

import com.marvvinekk.hammers.enchantment.SeismicShiftEnchantment;
import com.marvvinekk.hammers.enchantment.HammerEnchantment;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperMixin {
	@Inject(method = "getAvailableEnchantmentResults", at = @At("RETURN"))
	private static void hammers$supportedToolsOnly(int power, ItemStack stack, boolean treasure, CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
		if (!stack.is(Items.BOOK))
			cir.getReturnValue().removeIf(e -> (e.enchantment instanceof HammerEnchantment || e.enchantment instanceof SeismicShiftEnchantment) && !e.enchantment.canEnchant(stack));
	}
}
