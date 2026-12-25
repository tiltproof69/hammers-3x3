package com.marvvinekk.hammers.area;

import net.minecraftforge.common.ForgeTagHandler;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.common.Tags;

import net.minecraft.world.IBlockReader;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.shapes.VoxelShapes;
import net.minecraft.util.math.shapes.VoxelShape;
import net.minecraft.util.math.shapes.ISelectionContext;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Direction;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockState;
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
	public static final Tags.IOptionalNamedTag<Block> BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation("hammers", "blacklist"));
	public static final Tags.IOptionalNamedTag<Block> FAMILY_BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation("marvvinekk", "area_blacklist"));

	public static void init() {
		Family.init();
	}

	private HammerArea() {
	}

	public static boolean isHammer(ItemStack stack) {
		if (stack.isEmpty())
			return false;
		ResourceLocation id = stack.getItem().getRegistryName();
		return id != null && "hammers".equals(id.getNamespace()) && id.getPath().endsWith("_hammer");
	}

	public static int level(ItemStack stack, String enchantment) {
		if (stack.isEmpty())
			return 0;
		int best = 0;
		for (Map.Entry<Enchantment, Integer> entry : EnchantmentHelper.getEnchantments(stack).entrySet()) {
			ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey(entry.getKey());
			if (id != null && enchantment.equals(id.getPath()) && Family.isFamily(id.getNamespace()))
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

	public static boolean isPickaxeBlock(BlockState state) {
		if (state.getHarvestTool() == ToolType.PICKAXE)
			return true;
		Material material = state.getMaterial();
		return state.getHarvestTool() == null && (material == Material.ROCK || material == Material.IRON || material == Material.ANVIL);
	}

	public static boolean isOre(BlockState state) {
		return state.isIn(Tags.Blocks.ORES);
	}

	public static boolean canStartArea(IBlockReader world, BlockPos pos, BlockState state) {
		return isPickaxeBlock(state) && state.getBlockHardness(world, pos) > 0F;
	}

	public static boolean isAreaMineable(IBlockReader world, BlockPos pos, BlockState state) {
		return isPickaxeBlock(state) && state.getBlockHardness(world, pos) > 0F && !isProtected(state) && world.getTileEntity(pos) == null;
	}

	public static boolean canSweep(IBlockReader world, PlayerEntity player, BlockPos pos, BlockState state) {
		return isAreaMineable(world, pos, state) && state.canHarvestBlock(world, pos, player);
	}

	public static boolean isProtected(BlockState state) {
		if (state.isIn(BLACKLIST) || state.isIn(FAMILY_BLACKLIST))
			return true;
		ResourceLocation id = state.getBlock().getRegistryName();
		if (id == null)
			return false;
		String key = id.toString();
		return key.contains("waystone") || key.contains("waypoint");
	}

	public static Vector3d eyes(Entity entity) {
		Vector3d eye = entity.getEyePosition(1.0F);
		Entity mount = entity.getRidingEntity();
		if (mount == null || entity.getPosY() != mount.getPosY())
			return eye;
		return eye.add(0.0D, mount.getMountedYOffset() + entity.getYOffset(), 0.0D);
	}

	public static Direction targetedFace(Entity entity, IBlockReader world, BlockPos pos, BlockState state) {
		Direction clicked = DigSide.of(entity, pos);
		if (clicked != null)
			return clicked;
		Vector3d eye = eyes(entity);
		Vector3d end = eye.add(entity.getLook(1.0F).scale(16.0D));
		VoxelShape shape = state.getShape(world, pos, ISelectionContext.forEntity(entity));
		BlockRayTraceResult hit = shape.isEmpty() ? null : shape.rayTrace(eye, end, pos);
		if (hit == null)
			hit = VoxelShapes.fullCube().rayTrace(eye, end, pos);
		if (hit != null)
			return hit.getFace();
		Vector3d d = eye.subtract(Vector3d.copyCentered(pos));
		double ax = Math.abs(d.x), ay = Math.abs(d.y), az = Math.abs(d.z);
		if (ay >= ax && ay >= az)
			return d.y > 0 ? Direction.UP : Direction.DOWN;
		if (ax >= az)
			return d.x > 0 ? Direction.EAST : Direction.WEST;
		return d.z > 0 ? Direction.SOUTH : Direction.NORTH;
	}

	public static List<BlockPos> plane(BlockPos origin, Direction face, int radius) {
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

	public static List<BlockPos> box(BlockPos origin, Direction face, ItemStack tool) {
		List<BlockPos> positions = new ArrayList<>();
		int radius = radius(tool);
		int depth = depth(tool);
		for (int d = 0; d < depth; d++)
			for (BlockPos pos : plane(origin.offset(face.getOpposite(), d), face, radius))
				if (!pos.equals(origin))
					positions.add(pos);
		return positions;
	}

	public static Set<BlockPos> area(IBlockReader world, PlayerEntity player, BlockPos origin, BlockState originState, Direction face, ItemStack tool) {
		Set<BlockPos> result = new LinkedHashSet<>();
		if (HammerConfig.AREA.get())
			for (BlockPos pos : box(origin, face, tool))
				if (canSweep(world, player, pos, world.getBlockState(pos)))
					result.add(pos);
		if (HammerConfig.VEIN_CRUSHER.get() && level(tool, "vein_crusher") > 0)
			vein(world, player, origin, originState, result);
		return result;
	}

	private static final ThreadLocal<Boolean> BALANCING = ThreadLocal.withInitial(() -> false);

	public static float balancedSpeed(PlayerEntity player, IBlockReader world, BlockPos pos, BlockState state, float speed) {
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

	private static void vein(IBlockReader world, PlayerEntity player, BlockPos origin, BlockState originState, Set<BlockPos> result) {
		Set<BlockPos> seen = new HashSet<>(result);
		seen.add(origin);
		Deque<BlockPos> queue = new ArrayDeque<>();
		Deque<Block> kinds = new ArrayDeque<>();
		if (isOre(originState)) {
			queue.add(origin);
			kinds.add(originState.getBlock());
		}
		for (BlockPos pos : result) {
			BlockState state = world.getBlockState(pos);
			if (isOre(state)) {
				queue.add(pos);
				kinds.add(state.getBlock());
			}
		}
		int limit = HammerConfig.VEIN_LIMIT.get();
		int added = 0;
		while (!queue.isEmpty() && added < limit) {
			BlockPos from = queue.poll();
			Block kind = kinds.poll();
			for (BlockPos next : BlockPos.getAllInBoxMutable(from.add(-1, -1, -1), from.add(1, 1, 1))) {
				if (added >= limit)
					break;
				BlockState state = world.getBlockState(next);
				if (!state.isIn(kind) || !seen.add(next.toImmutable()))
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
}
