package com.marvvinekk.hammers.area;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;

public final class HammerEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, "hammers");
	public static final DeferredHolder<EntityType<?>, EntityType<HammerBoltEntity>> BOLT = REGISTRY.register("hammer_bolt",
			() -> EntityType.Builder.<HammerBoltEntity>of(HammerBoltEntity::new, MobCategory.MISC).sized(0.2F, 0.2F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build("hammer_bolt"));

	private HammerEntities() {
	}
}
