package com.marvvinekk.hammers.area;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

public final class HammerBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, "hammers");
	public static final RegistryObject<Block> HAMMER_LIGHT = REGISTRY.register("hammer_light", HammerLightBlock::new);

	private HammerBlocks() {
	}
}
