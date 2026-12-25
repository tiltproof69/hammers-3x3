package com.marvvinekk.hammers.area;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.common.ForgeHooks;

import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

import java.util.Set;
import java.util.Map;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Deque;
import java.util.ArrayList;
import java.util.ArrayDeque;

public final class HammerArea {

	private HammerArea() {
	}

	public static boolean isHammer(ItemStack stack) {
		if (stack == null || stack.isEmpty())
			return false;
		ResourceLocation id = stack.getItem().getRegistryName();
		return id != null && "hammers".equals(id.getResourceDomain()) && id.getResourcePath().endsWith("_hammer");
	}

	public static int level(ItemStack stack, String enchantment) {
		if (stack == null || stack.isEmpty())
			return 0;
		int best = 0;
		for (Map.Entry<Enchantment, Integer> entry : EnchantmentHelper.getEnchantments(stack).entrySet()) {
			ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey(entry.getKey());
			if (id != null && enchantment.equals(id.getResourcePath()) && Family.isFamily(id.getResourceDomain()))
				best = Math.max(best, entry.getValue());
		}
		return best;
	}

	public static int radius(ItemStack stack) {
		return level(stack, "seismic_shift") > 0 ? 2 : 1;
	}

	public static int depth(ItemStack stack) {
		return 1 + Math.min(2, level(stack, "tunneler"));
	}

	public static boolean isPickaxeBlock(IBlockState state) {
		Block block = state.getBlock();

		if ("pickaxe".equals(block.getHarvestTool(state)))
			return true;
		Material material = state.getMaterial();
		return block.getHarvestTool(state) == null && (material == Material.ROCK || material == Material.IRON || material == Material.ANVIL);
	}

	public static boolean isOre(IBlockState state) {
		Block block = state.getBlock();
		if (block == Blocks.LIT_REDSTONE_ORE)
			return true;
		Item item = Item.getItemFromBlock(block);
		if (item == Items.AIR)
			return false;
		for (int id : OreDictionary.getOreIDs(new ItemStack(item, 1, block.getMetaFromState(state))))
			if (OreDictionary.getOreName(id).startsWith("ore"))
				return true;
		return false;
	}

	public static boolean canStartArea(World world, BlockPos pos, IBlockState state) {
		return isPickaxeBlock(state) && state.getBlockHardness(world, pos) > 0F;
	}

	public static boolean isAreaMineable(World world, BlockPos pos, IBlockState state) {
		return isPickaxeBlock(state) && state.getBlockHardness(world, pos) > 0F && !isProtected(state) && !state.getBlock().hasTileEntity(state);
	}

	public static boolean canSweep(World world, EntityPlayer player, BlockPos pos, IBlockState state) {
		return isAreaMineable(world, pos, state) && ForgeHooks.canHarvestBlock(state.getBlock(), player, world, pos);
	}

	public static boolean isProtected(IBlockState state) {
		ResourceLocation id = state.getBlock().getRegistryName();
		if (id == null)
			return false;
		String key = id.toString();
		for (String blocked : HammerConfig.area.blacklist)
			if (key.equals(blocked.trim()))
				return true;
		return key.contains("waystone") || key.contains("waypoint");
	}

	public static Vec3d eyes(Entity entity) {
		Vec3d eye = entity.getPositionEyes(1.0F);
		Entity mount = entity.getRidingEntity();
		if (mount == null || entity.posY != mount.posY)
			return eye;
		return eye.addVector(0.0D, mount.getMountedYOffset() + entity.getYOffset(), 0.0D);
	}

	public static EnumFacing targetedFace(Entity entity, World world, BlockPos pos, IBlockState state) {
		EnumFacing clicked = DigSide.of(entity, pos);
		if (clicked != null)
			return clicked;
		Vec3d eye = eyes(entity);
		Vec3d end = eye.add(entity.getLook(1.0F).scale(16.0D));
		RayTraceResult hit = state.collisionRayTrace(world, pos, eye, end);
		if (hit == null)
			hit = Block.FULL_BLOCK_AABB.offset(pos).calculateIntercept(eye, end);
		if (hit != null && hit.sideHit != null)
			return hit.sideHit;
		double dx = eye.x - (pos.getX() + 0.5D), dy = eye.y - (pos.getY() + 0.5D), dz = eye.z - (pos.getZ() + 0.5D);
		double ax = Math.abs(dx), ay = Math.abs(dy), az = Math.abs(dz);
		if (ay >= ax && ay >= az)
			return dy > 0 ? EnumFacing.UP : EnumFacing.DOWN;
		if (ax >= az)
			return dx > 0 ? EnumFacing.EAST : EnumFacing.WEST;
		return dz > 0 ? EnumFacing.SOUTH : EnumFacing.NORTH;
	}

	public static List<BlockPos> plane(BlockPos origin, EnumFacing face, int radius) {
		List<BlockPos> positions = new ArrayList<>();
		for (int a = -radius; a <= radius; a++) {
			for (int b = -radius; b <= radius; b++) {
				switch (face.getAxis()) {
					case Y :
						positions.add(origin.add(a, 0, b));
						break;
					case Z :
						positions.add(origin.add(a, b, 0));
						break;
					default :
						positions.add(origin.add(0, a, b));
						break;
				}
			}
		}
		return positions;
	}

	public static List<BlockPos> box(BlockPos origin, EnumFacing face, ItemStack tool) {
		List<BlockPos> positions = new ArrayList<>();
		int radius = radius(tool);
		int depth = depth(tool);
		for (int d = 0; d < depth; d++)
			for (BlockPos pos : plane(origin.offset(face.getOpposite(), d), face, radius))
				if (!pos.equals(origin))
					positions.add(pos);
		return positions;
	}

	public static Set<BlockPos> area(World world, EntityPlayer player, BlockPos origin, IBlockState originState, EnumFacing face, ItemStack tool) {
		Set<BlockPos> result = new LinkedHashSet<>();
		if (HammerConfig.area.enabled)
			for (BlockPos pos : box(origin, face, tool))
				if (canSweep(world, player, pos, world.getBlockState(pos)))
					result.add(pos);
		if (HammerConfig.veinCrusher.enabled && level(tool, "vein_crusher") > 0)
			vein(world, player, origin, originState, result);
		return result;
	}

	private static final ThreadLocal<Boolean> BALANCING = ThreadLocal.withInitial(() -> false);

	public static float balancedSpeed(EntityPlayer player, World world, BlockPos pos, IBlockState state, float speed) {
		if (BALANCING.get() || player.isSneaking() || player.isCreative() || player.isSpectator())
			return speed;
		ItemStack tool = player.getHeldItemMainhand();
		if (!isHammer(tool) || !canStartArea(world, pos, state))
			return speed;
		BALANCING.set(true);
		try {
			float own = state.getPlayerRelativeBlockHardness(player, world, pos);
			if (own <= 0.0F)
				return speed;
			float slowest = own;
			for (BlockPos p : area(world, player, pos, state, targetedFace(player, world, pos, state), tool))
				slowest = Math.min(slowest, world.getBlockState(p).getPlayerRelativeBlockHardness(player, world, p));
			return slowest < own ? speed * slowest / own : speed;
		} finally {
			BALANCING.set(false);
		}
	}

	private static void vein(World world, EntityPlayer player, BlockPos origin, IBlockState originState, Set<BlockPos> result) {
		Set<BlockPos> seen = new HashSet<>(result);
		seen.add(origin);
		Deque<BlockPos> queue = new ArrayDeque<>();
		Deque<Block> kinds = new ArrayDeque<>();
		if (isOre(originState)) {
			queue.add(origin);
			kinds.add(originState.getBlock());
		}
		for (BlockPos pos : result) {
			IBlockState state = world.getBlockState(pos);
			if (isOre(state)) {
				queue.add(pos);
				kinds.add(state.getBlock());
			}
		}
		int limit = HammerConfig.veinCrusher.maxBlocks;
		int added = 0;
		while (!queue.isEmpty() && added < limit) {
			BlockPos from = queue.poll();
			Block kind = kinds.poll();
			for (BlockPos next : BlockPos.getAllInBox(from.add(-1, -1, -1), from.add(1, 1, 1))) {
				if (added >= limit)
					break;
				IBlockState state = world.getBlockState(next);
				if (!sameOre(state.getBlock(), kind) || !seen.add(next.toImmutable()))
					continue;
				if (canSweep(world, player, next, state)) {
					result.add(next.toImmutable());
					queue.add(next.toImmutable());
					kinds.add(kind);
					added++;
				}
			}
		}
	}

	private static boolean sameOre(Block block, Block kind) {
		if (block == kind)
			return true;
		boolean redstone = block == Blocks.REDSTONE_ORE || block == Blocks.LIT_REDSTONE_ORE;
		return redstone && (kind == Blocks.REDSTONE_ORE || kind == Blocks.LIT_REDSTONE_ORE);
	}
}
