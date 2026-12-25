package com.marvvinekk.hammers.area;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.RegistryObject;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.EntityClassification;

public final class HammerEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITIES, "hammers");
	public static final RegistryObject<EntityType<HammerBoltEntity>> BOLT = REGISTRY.register("hammer_bolt",
			() -> EntityType.Builder.<HammerBoltEntity>create(HammerBoltEntity::new, EntityClassification.MISC).size(0.2F, 0.2F).disableSerialization().immuneToFire().trackingRange(8).func_233608_b_(Integer.MAX_VALUE)
					.setShouldReceiveVelocityUpdates(false).setCustomClientFactory((spawn, world) -> new HammerBoltEntity(HammerEntities.BOLT.get(), world)).build("hammer_bolt"));

	private HammerEntities() {
	}
}
