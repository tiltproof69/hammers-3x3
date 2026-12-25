package com.marvvinekk.hammers.area;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.function.Supplier;

public final class HammerEntities {
	public static final ResourceKey<EntityType<?>> BOLT_KEY = ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("hammers", "hammer_bolt"));
	private static EntityType<HammerBoltEntity> bolt;
	public static final Supplier<EntityType<HammerBoltEntity>> BOLT = () -> bolt;

	private HammerEntities() {
	}

	static void register() {
		bolt = Registry.register(BuiltInRegistries.ENTITY_TYPE, BOLT_KEY,
				EntityType.Builder.<HammerBoltEntity>of(HammerBoltEntity::new, MobCategory.MISC).sized(0.2F, 0.2F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build(BOLT_KEY));
	}
}
