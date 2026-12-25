package com.marvvinekk.hammers.area;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;

import net.minecraft.world.level.block.Block;

public final class HammerBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, "hammers");
	public static final DeferredHolder<Block, Block> HAMMER_LIGHT = REGISTRY.register("hammer_light", HammerLightBlock::new);

	private HammerBlocks() {
	}
}
