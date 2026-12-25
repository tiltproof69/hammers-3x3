package com.marvvinekk.hammers.area;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;

public final class HammerEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "hammers");
	public static final RegistryObject<EntityType<HammerBoltEntity>> BOLT = REGISTRY.register("hammer_bolt",
			() -> EntityType.Builder.<HammerBoltEntity>of(HammerBoltEntity::new, MobCategory.MISC).sized(0.2F, 0.2F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build("hammer_bolt"));

	private HammerEntities() {
	}
}
