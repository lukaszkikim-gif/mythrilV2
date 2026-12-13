package com.mythril;

import java.util.List;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

/** Right-click a distant block to call down lightning. */
public class LightningStaffItem extends Item {
	private static final double RANGE = 48.0;
	private static final int COOLDOWN_TICKS = 40;

	public LightningStaffItem(Settings settings) {
		super(settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
		ItemStack stack = player.getStackInHand(hand);
		HitResult hit = player.raycast(RANGE, 0.0f, false);

		if (hit.getType() != HitResult.Type.BLOCK) {
			return TypedActionResult.fail(stack);
		}
		if (world.isClient()) {
			return TypedActionResult.success(stack, true);
		}

		BlockHitResult blockHit = (BlockHitResult) hit;
		LightningEntity bolt = EntityType.LIGHTNING_BOLT.create(world);
		if (bolt != null) {
			bolt.refreshPositionAfterTeleport(blockHit.getPos());
			if (player instanceof ServerPlayerEntity sp) bolt.setChanneler(sp);
			world.spawnEntity(bolt);
		}

		stack.damage(1, player, LivingEntity.getSlotForHand(hand));
		player.getItemCooldownManager().set(this, COOLDOWN_TICKS);
		return TypedActionResult.success(stack, false);
	}

	@Override
	public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
		tooltip.add(Text.translatable("tooltip.mythril.lightning_staff").formatted(Formatting.YELLOW));
	}
}
