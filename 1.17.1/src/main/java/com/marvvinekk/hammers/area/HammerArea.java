package com.marvvinekk.hammers.area;

import net.minecraftforge.common.ForgeTagHandler;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.common.Tags;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.Tag;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.Set;
import java.util.Map;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Deque;
import java.util.ArrayList;
import java.util.ArrayDeque;

public final class HammerArea {
	public static final Tag.Named<Block> BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation("hammers", "blacklist"));

	public static final Tag.Named<Block> FAMILY_BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation("marvvinekk", "area_blacklist"));
	public static void init() {
		Family.init();
	}

	private HammerArea() {
	}

	public static boolean isHammer(ItemStack stack) {
		if (stack.isEmpty())
			return false;
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(stack.getItem());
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
		return state.is(BlockTags.MINEABLE_WITH_PICKAXE);
	}

	public static boolean isOre(BlockState state) {
		if (state.is(Tags.Blocks.ORES))
			return true;
		String path = ForgeRegistries.BLOCKS.getKey(state.getBlock()).getPath();
		return path.startsWith("deepslate_") && path.endsWith("_ore");
	}

	private static boolean sameOre(BlockState state, Block kind) {
		if (state.is(kind))
			return true;
		if (!isOre(state))
			return false;
		ResourceLocation a = ForgeRegistries.BLOCKS.getKey(state.getBlock()), b = ForgeRegistries.BLOCKS.getKey(kind);
		return a.getNamespace().equals(b.getNamespace()) && (a.getPath().equals("deepslate_" + b.getPath()) || b.getPath().equals("deepslate_" + a.getPath()));
	}

	public static boolean canStartArea(BlockGetter level, BlockPos pos, BlockState state) {
		return isPickaxeBlock(state) && state.getDestroySpeed(level, pos) > 0F;
	}

	public static boolean isAreaMineable(BlockGetter level, BlockPos pos, BlockState state) {
		return isPickaxeBlock(state) && state.getDestroySpeed(level, pos) > 0F && !isProtected(state) && level.getBlockEntity(pos) == null;
	}

	public static boolean canSweep(BlockGetter level, Player player, BlockPos pos, BlockState state) {
		return isAreaMineable(level, pos, state) && player.hasCorrectToolForDrops(state);
	}

	public static boolean isProtected(BlockState state) {
		if (state.is(BLACKLIST) || state.is(FAMILY_BLACKLIST))
			return true;
		ResourceLocation id = ForgeRegistries.BLOCKS.getKey(state.getBlock());
		if (id == null)
			return false;
		String key = id.toString();
		return key.contains("waystone") || key.contains("waypoint");
	}

	public static Vec3 eyes(Entity entity) {
		Vec3 eye = entity.getEyePosition(1.0F);
		Entity mount = entity.getVehicle();
		if (mount == null || entity.getY() != mount.getY())
			return eye;
		return eye.add(0.0D, mount.getPassengersRidingOffset() + entity.getMyRidingOffset(), 0.0D);
	}

	public static Direction targetedFace(Entity entity, BlockGetter level, BlockPos pos, BlockState state) {
		Direction clicked = DigSide.of(entity, pos);
		if (clicked != null)
			return clicked;
		Vec3 eye = eyes(entity);
		Vec3 end = eye.add(entity.getViewVector(1.0F).scale(16.0D));
		VoxelShape shape = state.getShape(level, pos, CollisionContext.of(entity));
		BlockHitResult hit = shape.isEmpty() ? null : shape.clip(eye, end, pos);
		if (hit == null)
			hit = Shapes.block().clip(eye, end, pos);
		if (hit != null)
			return hit.getDirection();
		Vec3 d = eye.subtract(Vec3.atCenterOf(pos));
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
				positions.add(switch (face.getAxis()) {
					case Y -> origin.offset(a, 0, b);
					case Z -> origin.offset(a, b, 0);
					case X -> origin.offset(0, a, b);
				});
			}
		}
		return positions;
	}

	public static List<BlockPos> box(BlockPos origin, Direction face, ItemStack tool) {
		List<BlockPos> positions = new ArrayList<>();
		int radius = radius(tool);
		int depth = depth(tool);
		for (int d = 0; d < depth; d++)
			for (BlockPos pos : plane(origin.relative(face.getOpposite(), d), face, radius))
				if (!pos.equals(origin))
					positions.add(pos);
		return positions;
	}

	public static Set<BlockPos> area(BlockGetter level, Player player, BlockPos origin, BlockState originState, Direction face, ItemStack tool) {
		Set<BlockPos> result = new LinkedHashSet<>();
		if (HammerConfig.AREA.get())
			for (BlockPos pos : box(origin, face, tool))
				if (canSweep(level, player, pos, level.getBlockState(pos)))
					result.add(pos);
		if (HammerConfig.VEIN_CRUSHER.get() && level(tool, "vein_crusher") > 0)
			vein(level, player, origin, originState, result);
		return result;
	}

	private static final ThreadLocal<Boolean> BALANCING = ThreadLocal.withInitial(() -> false);

	public static float balancedSpeed(Player player, BlockGetter level, BlockPos pos, BlockState state, float speed) {
		if (BALANCING.get() || player.isShiftKeyDown() || player.isCreative() || player.isSpectator())
			return speed;
		ItemStack tool = player.getMainHandItem();
		if (!isHammer(tool) || !canStartArea(level, pos, state))
			return speed;
		BALANCING.set(true);
		try {
			float own = state.getDestroyProgress(player, level, pos);
			if (own <= 0.0F)
				return speed;
			float slowest = own;
			for (BlockPos p : area(level, player, pos, state, targetedFace(player, level, pos, state), tool))
				slowest = Math.min(slowest, level.getBlockState(p).getDestroyProgress(player, level, p));
			return slowest < own ? speed * slowest / own : speed;
		} finally {
			BALANCING.set(false);
		}
	}

	private static void vein(BlockGetter level, Player player, BlockPos origin, BlockState originState, Set<BlockPos> result) {
		Set<BlockPos> seen = new HashSet<>(result);
		seen.add(origin);
		Deque<BlockPos> queue = new ArrayDeque<>();
		Deque<Block> kinds = new ArrayDeque<>();
		if (isOre(originState)) {
			queue.add(origin);
			kinds.add(originState.getBlock());
		}
		for (BlockPos pos : result) {
			BlockState state = level.getBlockState(pos);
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
			for (BlockPos next : BlockPos.betweenClosed(from.offset(-1, -1, -1), from.offset(1, 1, 1))) {
				if (added >= limit)
					break;
				BlockState state = level.getBlockState(next);
				if (!sameOre(state, kind) || !seen.add(next.immutable()))
					continue;
				if (canSweep(level, player, next, state)) {
					result.add(next.immutable());
					queue.add(next.immutable());
					kinds.add(kind);
					added++;
				}
			}
		}
	}
}
