package com.marvvinekk.hammers.area;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.EntityRayTraceResult;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.HandSide;
import net.minecraft.util.Hand;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.DamageSource;
import net.minecraft.stats.Stats;
import net.minecraft.particles.RedstoneParticleData;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.entity.projectile.ProjectileHelper;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.passive.horse.AbstractHorseEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.item.ArmorStandEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import javax.annotation.Nullable;

import java.util.List;
import java.util.ArrayList;

public final class Thunderstrike {
	public static final double RANGE = 24.0D;
	private static final RedstoneParticleData EMBER = new RedstoneParticleData(1.0F, 0.18F, 0.08F, 1.4F);
	private static List<Item> hammers;

	private Thunderstrike() {
	}

	public static boolean hasIt(ItemStack stack) {
		return HammerConfig.THUNDERSTRIKE.get() && HammerArea.isHammer(stack) && HammerArea.level(stack, "thunderstrike") > 0;
	}

	@Nullable
	public static LivingEntity target(PlayerEntity player) {
		Vector3d eye = HammerArea.eyes(player);
		Vector3d look = player.getLook(1.0F);
		Vector3d end = eye.add(look.scale(RANGE));
		BlockRayTraceResult blocks = player.world.rayTraceBlocks(new RayTraceContext(eye, end, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, player));
		if (blocks.getType() != RayTraceResult.Type.MISS)
			end = blocks.getHitVec();
		AxisAlignedBB search = player.getBoundingBox().expand(look.scale(RANGE)).grow(1.0D);

		EntityRayTraceResult hit = ProjectileHelper.rayTraceEntities(player.world, player, eye, end, search, e -> e instanceof LivingEntity && e.isAlive() && !e.isSpectator() && e.canBeCollidedWith() && !(e instanceof ArmorStandEntity)
				&& !(e instanceof TameableEntity && ((TameableEntity) e).isOwner(player)) && !friendly(player, e));
		return hit == null ? null : (LivingEntity) hit.getEntity();
	}

	private static boolean friendly(PlayerEntity player, Entity entity) {
		return entity.getLowestRidingEntity() == player.getLowestRidingEntity()
				|| entity instanceof AbstractHorseEntity && player.getUniqueID().equals(((AbstractHorseEntity) entity).getOwnerUniqueId())
				|| entity instanceof PlayerEntity && !player.canAttackPlayer((PlayerEntity) entity);
	}

	private static List<Item> hammers() {
		if (hammers == null) {
			List<Item> list = new ArrayList<>();
			for (Item item : ForgeRegistries.ITEMS)
				if (HammerArea.isHammer(new ItemStack(item)))
					list.add(item);
			hammers = list;
		}
		return hammers;
	}

	public static boolean tryStrike(ServerPlayerEntity player, ItemStack stack) {
		if (!hasIt(stack) || player.getCooldownTracker().hasCooldown(stack.getItem()))
			return false;
		LivingEntity target = target(player);
		if (target == null)
			return false;
		ServerWorld world = player.getServerWorld();
		boolean crimson = HammerArea.level(stack, "radiance") > 0;
		float damage = (crimson ? HammerConfig.CRIMSON_DAMAGE : HammerConfig.THUNDERSTRIKE_DAMAGE).get().floatValue();
		int cooldown = (crimson ? HammerConfig.CRIMSON_COOLDOWN : HammerConfig.THUNDERSTRIKE_COOLDOWN).get();
		int cost = (crimson ? HammerConfig.CRIMSON_COST : HammerConfig.THUNDERSTRIKE_COST).get();
		Vector3d from = handPosition(player);
		Vector3d to = target.getPositionVec().add(0.0D, target.getHeight() * 0.55D, 0.0D);
		HammerBoltEntity.spawn(world, from, to, crimson);
		impact(world, from, to, crimson);
		flash(world, new BlockPos(to));
		DamageSource source = new EntityDamageSource("lightningBolt", player);
		if (target.attackEntityFrom(source, damage)) {
			target.applyKnockback(crimson ? 1.0F : 0.5F, player.getPosX() - target.getPosX(), player.getPosZ() - target.getPosZ());
			if (crimson)
				target.setFire(5);
		}
		for (Item hammer : hammers())
			player.getCooldownTracker().setCooldown(hammer, cooldown);
		player.addStat(Stats.ITEM_USED.get(stack.getItem()));
		stack.damageItem(cost, player, p -> p.sendBreakAnimation(EquipmentSlotType.MAINHAND));
		player.swing(Hand.MAIN_HAND, true);
		if (!player.isCreative() && !grounded(player)) {
			player.attackEntityFrom(DamageSource.MAGIC, crimson ? 1.0F : 2.0F);
			world.spawnParticle(ParticleTypes.FIREWORK, player.getPosX(), player.getPosY() + 1.0D, player.getPosZ(), 12, 0.3D, 0.5D, 0.3D, 0.05D);
			world.playSound(null, player.getPosX(), player.getPosY(), player.getPosZ(), SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, SoundCategory.PLAYERS, 0.3F, 1.9F);
			player.sendStatusMessage(new TranslationTextComponent("hammers.thunderstrike.ungrounded"), true);
		}
		return true;
	}

	public static boolean grounded(PlayerEntity player) {
		for (EquipmentSlotType slot : new EquipmentSlotType[] { EquipmentSlotType.HEAD, EquipmentSlotType.CHEST, EquipmentSlotType.LEGS, EquipmentSlotType.FEET }) {
			ResourceLocation id = player.getItemStackFromSlot(slot).getItem().getRegistryName();
			if (id != null && "minecraft".equals(id.getNamespace()) && (id.getPath().startsWith("iron_") || id.getPath().startsWith("chainmail_")))
				return true;
		}
		return false;
	}

	private static Vector3d handPosition(PlayerEntity player) {
		Vector3d look = player.getLook(1.0F);
		Vector3d right = look.crossProduct(new Vector3d(0.0D, 1.0D, 0.0D));
		right = right.lengthSquared() < 1.0E-4D ? new Vector3d(1.0D, 0.0D, 0.0D) : right.normalize();
		double side = player.getPrimaryHand() == HandSide.RIGHT ? 0.38D : -0.38D;
		return HammerArea.eyes(player).add(look.scale(0.6D)).add(right.scale(side)).add(0.0D, -0.32D, 0.0D);
	}

	private static void flash(ServerWorld world, BlockPos pos) {
		if (world.getBlockState(pos).isAir())
			world.setBlockState(pos, HammerBlocks.HAMMER_LIGHT.get().getDefaultState(), Radiance.QUIET);
	}

	private static void impact(ServerWorld world, Vector3d from, Vector3d to, boolean crimson) {
		world.spawnParticle(ParticleTypes.FIREWORK, from.x, from.y, from.z, 8, 0.1D, 0.1D, 0.1D, 0.08D);
		world.spawnParticle(ParticleTypes.FIREWORK, to.x, to.y, to.z, crimson ? 30 : 20, 0.3D, 0.4D, 0.3D, 0.18D);
		world.spawnParticle(ParticleTypes.FLASH, to.x, to.y, to.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
		if (crimson) {
			world.spawnParticle(ParticleTypes.FLAME, to.x, to.y, to.z, 30, 0.35D, 0.45D, 0.35D, 0.06D);
			world.spawnParticle(ParticleTypes.LAVA, to.x, to.y, to.z, 8, 0.3D, 0.3D, 0.3D, 0.0D);
			world.spawnParticle(ParticleTypes.EXPLOSION, to.x, to.y, to.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
			for (int i = 0; i < 24; i++) {
				double a = Math.PI * 2.0D * i / 24.0D;
				world.spawnParticle(EMBER, to.x + Math.cos(a) * 1.2D, to.y - 0.4D, to.z + Math.sin(a) * 1.2D, 1, 0.0D, 0.0D, 0.0D, 0.0D);
			}
		}
		world.playSound(null, from.x, from.y, from.z, SoundEvents.BLOCK_CONDUIT_ATTACK_TARGET, SoundCategory.PLAYERS, crimson ? 0.9F : 0.8F, crimson ? 0.75F : 1.25F);
		world.playSound(null, to.x, to.y, to.z, SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, SoundCategory.PLAYERS, crimson ? 0.7F : 0.55F, crimson ? 1.0F : 1.6F);
		world.playSound(null, to.x, to.y, to.z, SoundEvents.BLOCK_REDSTONE_TORCH_BURNOUT, SoundCategory.PLAYERS, 0.45F, crimson ? 1.1F : 1.7F);
		if (crimson) {
			world.playSound(null, from.x, from.y, from.z, SoundEvents.ENTITY_BLAZE_SHOOT, SoundCategory.PLAYERS, 0.55F, 0.8F);
			world.playSound(null, to.x, to.y, to.z, SoundEvents.ITEM_FIRECHARGE_USE, SoundCategory.PLAYERS, 0.5F, 0.8F);
		}
	}
}
