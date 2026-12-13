package com.mythril;

import java.util.List;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

/** Right-click to blink up to 14 blocks in the direction you're looking. Never lands inside blocks. */
public class BlinkRodItem extends Item {
	private static final double RANGE = 14.0;
	private static final int COOLDOWN_TICKS = 25;

	public BlinkRodItem(Settings settings) {
		super(settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
		ItemStack stack = player.getStackInHand(hand);
		if (world.isClient()) {
			return TypedActionResult.success(stack, true);
		}

		Vec3d start = player.getEyePos();
		Vec3d look = player.getRotationVec(1.0f);
		Vec3d end = start.add(look.multiply(RANGE));

		BlockHitResult hit = world.raycast(new RaycastContext(start, end,
				RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, player));
		double maxDist = hit.getType() == HitResult.Type.MISS ? RANGE : start.distanceTo(hit.getPos());
		float eyeHeight = player.getEyeHeight(player.getPose());

		// Walk back from the furthest point until the player's hitbox fits.
		for (double d = maxDist; d >= 1.0; d -= 0.25) {
			Vec3d feet = start.add(look.multiply(d)).subtract(0, eyeHeight, 0);
			Box box = player.getDimensions(player.getPose()).getBoxAt(feet);
			if (!world.isSpaceEmpty(player, box)) continue;

			ServerWorld sw = (ServerWorld) world;
			sw.spawnParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1, player.getZ(),
					30, 0.3, 0.6, 0.3, 0.2);
			world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDERMAN_TELEPORT,
					SoundCategory.PLAYERS, 1.0f, 1.2f);

			player.requestTeleport(feet.x, feet.y, feet.z);
			player.fallDistance = 0;

			sw.spawnParticles(ParticleTypes.REVERSE_PORTAL, feet.x, feet.y + 1, feet.z,
					30, 0.3, 0.6, 0.3, 0.1);
			world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ENDERMAN_TELEPORT,
					SoundCategory.PLAYERS, 1.0f, 0.8f);

			stack.damage(1, player, LivingEntity.getSlotForHand(hand));
			player.getItemCooldownManager().set(this, COOLDOWN_TICKS);
			return TypedActionResult.success(stack, false);
		}
		return TypedActionResult.fail(stack);
	}

	@Override
	public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
		tooltip.add(Text.translatable("tooltip.mythril.blink_rod").formatted(Formatting.AQUA));
	}
}
