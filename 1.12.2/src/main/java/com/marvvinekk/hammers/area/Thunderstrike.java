package com.marvvinekk.hammers.area;

import net.minecraftforge.fml.common.registry.ForgeRegistries;

import net.minecraft.world.WorldServer;
import net.minecraft.world.World;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.DamageSource;
import net.minecraft.stats.StatList;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

import javax.annotation.Nullable;

import java.util.List;
import java.util.ArrayList;

public final class Thunderstrike {
	public static final double RANGE = 24.0D;
	private static List<Item> hammers;

	private Thunderstrike() {
	}

	public static boolean hasIt(ItemStack stack) {
		return HammerConfig.thunderstrike.enabled && HammerArea.isHammer(stack) && HammerArea.level(stack, "thunderstrike") > 0;
	}

	@Nullable
	public static EntityLivingBase target(EntityPlayer player) {
		World world = player.world;
		Vec3d eye = HammerArea.eyes(player);
		Vec3d look = player.getLook(1.0F);
		Vec3d end = eye.add(look.scale(RANGE));
		RayTraceResult blocks = world.rayTraceBlocks(eye, end, false, true, false);
		if (blocks != null && blocks.hitVec != null)
			end = blocks.hitVec;
		AxisAlignedBB search = player.getEntityBoundingBox().expand(look.x * RANGE, look.y * RANGE, look.z * RANGE).grow(1.0D);
		EntityLivingBase best = null;
		double bestDistance = eye.squareDistanceTo(end);
		for (Entity e : world.getEntitiesInAABBexcluding(player, search, e -> e instanceof EntityLivingBase && e.isEntityAlive() && e.canBeCollidedWith() && !(e instanceof EntityArmorStand)
				&& !(e instanceof EntityTameable && ((EntityTameable) e).isOwner(player)) && !(e instanceof EntityPlayer && ((EntityPlayer) e).isSpectator()) && !friendly(player, e))) {
			AxisAlignedBB box = e.getEntityBoundingBox().grow(e.getCollisionBorderSize());
			RayTraceResult hit = box.calculateIntercept(eye, end);
			double distance;
			if (box.contains(eye))
				distance = 0.0D;
			else if (hit != null)
				distance = eye.squareDistanceTo(hit.hitVec);
			else
				continue;
			if (distance < bestDistance) {
				best = (EntityLivingBase) e;
				bestDistance = distance;
			}
		}
		return best;
	}

	private static boolean friendly(EntityPlayer player, Entity entity) {
		return entity.getLowestRidingEntity() == player.getLowestRidingEntity() || entity instanceof IEntityOwnable && player.getUniqueID().equals(((IEntityOwnable) entity).getOwnerId())
				|| entity instanceof AbstractHorse && player.getUniqueID().equals(((AbstractHorse) entity).getOwnerUniqueId())
				|| entity instanceof EntityPlayer && !player.canAttackPlayer((EntityPlayer) entity);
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

	public static boolean tryStrike(EntityPlayerMP player, ItemStack stack) {
		if (!hasIt(stack) || player.getCooldownTracker().hasCooldown(stack.getItem()))
			return false;
		EntityLivingBase target = target(player);
		if (target == null)
			return false;
		WorldServer world = player.getServerWorld();
		boolean crimson = HammerArea.level(stack, "radiance") > 0;
		HammerConfig.Strike config = HammerConfig.thunderstrike;
		float damage = (float) (crimson ? config.crimsonDamage : config.damage);
		int cooldown = crimson ? config.crimsonCooldown : config.cooldown;
		int cost = crimson ? config.crimsonDurability : config.durability;
		Vec3d from = handPosition(player);
		Vec3d to = new Vec3d(target.posX, target.posY + target.height * 0.55D, target.posZ);
		HammerBoltEntity.spawn(world, from, to, crimson);
		impact(world, from, to, crimson);
		flash(world, new BlockPos(to));
		DamageSource source = new EntityDamageSource("lightningBolt", player);
		if (target.attackEntityFrom(source, damage)) {
			target.knockBack(player, crimson ? 1.0F : 0.5F, player.posX - target.posX, player.posZ - target.posZ);
			if (crimson)
				target.setFire(5);
		}
		for (Item hammer : hammers())
			player.getCooldownTracker().setCooldown(hammer, cooldown);
		player.addStat(StatList.getObjectUseStats(stack.getItem()));
		stack.damageItem(cost, player);
		player.swingArm(EnumHand.MAIN_HAND);
		if (!player.isCreative() && !grounded(player)) {
			player.attackEntityFrom(DamageSource.MAGIC, crimson ? 1.0F : 2.0F);
			world.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, player.posX, player.posY + 1.0D, player.posZ, 12, 0.3D, 0.5D, 0.3D, 0.05D);
			world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_LIGHTNING_IMPACT, SoundCategory.PLAYERS, 0.3F, 1.9F);
			player.sendStatusMessage(new TextComponentTranslation("hammers.thunderstrike.ungrounded"), true);
		}
		return true;
	}

	public static boolean grounded(EntityPlayer player) {
		for (EntityEquipmentSlot slot : new EntityEquipmentSlot[]{EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET}) {
			ResourceLocation id = player.getItemStackFromSlot(slot).getItem().getRegistryName();
			if (id != null && "minecraft".equals(id.getResourceDomain()) && (id.getResourcePath().startsWith("iron_") || id.getResourcePath().startsWith("chainmail_")))
				return true;
		}
		return false;
	}

	private static Vec3d handPosition(EntityPlayer player) {
		Vec3d look = player.getLook(1.0F);
		Vec3d right = look.crossProduct(new Vec3d(0.0D, 1.0D, 0.0D));
		right = right.lengthSquared() < 1.0E-4D ? new Vec3d(1.0D, 0.0D, 0.0D) : right.normalize();
		double side = player.getPrimaryHand() == EnumHandSide.RIGHT ? 0.38D : -0.38D;
		return HammerArea.eyes(player).add(look.scale(0.6D)).add(right.scale(side)).addVector(0.0D, -0.32D, 0.0D);
	}

	private static void flash(WorldServer world, BlockPos pos) {
		if (world.isAirBlock(pos) && world.getBlockState(pos).getBlock() != HammerEvents.HAMMER_LIGHT)
			world.setBlockState(pos, HammerEvents.HAMMER_LIGHT.getDefaultState(), Radiance.QUIET);
	}

	private static void impact(WorldServer world, Vec3d from, Vec3d to, boolean crimson) {
		world.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, from.x, from.y, from.z, 8, 0.1D, 0.1D, 0.1D, 0.08D);
		world.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, to.x, to.y, to.z, crimson ? 30 : 20, 0.3D, 0.4D, 0.3D, 0.18D);
		if (crimson) {
			world.spawnParticle(EnumParticleTypes.FLAME, to.x, to.y, to.z, 30, 0.35D, 0.45D, 0.35D, 0.06D);
			world.spawnParticle(EnumParticleTypes.LAVA, to.x, to.y, to.z, 8, 0.3D, 0.3D, 0.3D, 0.0D);
			world.spawnParticle(EnumParticleTypes.EXPLOSION_LARGE, to.x, to.y, to.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
			for (int i = 0; i < 24; i++) {
				double a = Math.PI * 2.0D * i / 24.0D;
				world.spawnParticle(EnumParticleTypes.REDSTONE, to.x + Math.cos(a) * 1.2D, to.y - 0.4D, to.z + Math.sin(a) * 1.2D, 0, 1.0D, 0.18D, 0.08D, 1.0D);
			}
		}
		world.playSound(null, from.x, from.y, from.z, SoundEvents.ENTITY_FIREWORK_TWINKLE, SoundCategory.PLAYERS, crimson ? 0.9F : 0.8F, crimson ? 0.75F : 1.25F);
		world.playSound(null, to.x, to.y, to.z, SoundEvents.ENTITY_LIGHTNING_IMPACT, SoundCategory.PLAYERS, crimson ? 0.7F : 0.55F, crimson ? 1.0F : 1.6F);
		world.playSound(null, to.x, to.y, to.z, SoundEvents.BLOCK_REDSTONE_TORCH_BURNOUT, SoundCategory.PLAYERS, 0.45F, crimson ? 1.1F : 1.7F);
		if (crimson) {
			world.playSound(null, from.x, from.y, from.z, SoundEvents.ENTITY_BLAZE_SHOOT, SoundCategory.PLAYERS, 0.55F, 0.8F);
			world.playSound(null, to.x, to.y, to.z, SoundEvents.ITEM_FIRECHARGE_USE, SoundCategory.PLAYERS, 0.5F, 0.8F);
		}
	}
}
