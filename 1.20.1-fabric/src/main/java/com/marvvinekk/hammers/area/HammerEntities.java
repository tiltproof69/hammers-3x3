package com.marvvinekk.hammers.area;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.function.Supplier;

public final class HammerEntities {
	private static EntityType<HammerBoltEntity> bolt;
	public static final Supplier<EntityType<HammerBoltEntity>> BOLT = () -> bolt;

	private HammerEntities() {
	}

	static void register() {
		bolt = Registry.register(BuiltInRegistries.ENTITY_TYPE, new ResourceLocation("hammers", "hammer_bolt"),
				EntityType.Builder.<HammerBoltEntity>of(HammerBoltEntity::new, MobCategory.MISC).sized(0.2F, 0.2F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build("hammer_bolt"));
	}
}
