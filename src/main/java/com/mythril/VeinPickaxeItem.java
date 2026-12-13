package com.mythril;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Hold SHIFT while mining an ore to break the whole connected vein. */
public class VeinPickaxeItem extends PickaxeItem {
	private static final int MAX_BLOCKS = 64;

	public VeinPickaxeItem(ToolMaterial material, Settings settings) {
		super(material, settings);
	}

	@Override
	public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
		boolean result = super.postMine(stack, world, state, pos, miner);

		if (!world.isClient && miner.isSneaking() && state.isIn(ConventionalBlockTags.ORES)) {
			Block target = state.getBlock();
			for (BlockPos p : findVein(world, pos, target)) {
				if (stack.isEmpty()) break;
				world.breakBlock(p, true, miner);
				stack.damage(1, miner, EquipmentSlot.MAINHAND);
			}
		}
		return result;
	}

	private static List<BlockPos> findVein(World world, BlockPos origin, Block target) {
		List<BlockPos> found = new ArrayList<>();
		Set<BlockPos> seen = new HashSet<>();
		Queue<BlockPos> queue = new ArrayDeque<>();
		seen.add(origin);
		queue.add(origin);

		while (!queue.isEmpty() && found.size() < MAX_BLOCKS) {
			BlockPos cur = queue.poll();
			for (int dx = -1; dx <= 1; dx++) {
				for (int dy = -1; dy <= 1; dy++) {
					for (int dz = -1; dz <= 1; dz++) {
						BlockPos next = cur.add(dx, dy, dz);
						if (!seen.add(next)) continue;
						if (world.getBlockState(next).isOf(target)) {
							found.add(next);
							queue.add(next);
							if (found.size() >= MAX_BLOCKS) return found;
						}
					}
				}
			}
		}
		return found;
	}

	@Override
	public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip,
			net.minecraft.item.tooltip.TooltipType type) {
		tooltip.add(Text.translatable("tooltip.mythril.vein_pickaxe").formatted(Formatting.LIGHT_PURPLE));
	}
}
